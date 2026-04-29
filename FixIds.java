import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FixIds {

    public static void main(String[] args) throws IOException {
        File srcDir = new File("backend/src/main/java/com/resumeiq");
        processDirectory(srcDir);
        System.out.println("IDs fixed.");
    }

    private static void processDirectory(File dir) throws IOException {
        for (File f : dir.listFiles()) {
            if (f.isDirectory()) {
                processDirectory(f);
            } else if (f.getName().endsWith(".java")) {
                fixIds(f);
            }
        }
    }

    private static void fixIds(File file) throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(file.getAbsolutePath())));
        
        // Replace Long *Id with String *Id in method parameters and variables
        content = content.replaceAll("Long (\\w+Id)", "String $1");
        content = content.replaceAll("Long id", "String id");
        
        // Replace private Long id with private String id in fields
        content = content.replaceAll("private Long id;", "private String id;");
        content = content.replaceAll("private Long (\\w+Id);", "private String $1;");
        
        // Replace JpaRepository with MongoRepository was already done, but just in case
        content = content.replaceAll("MongoRepository<([a-zA-Z]+), Long>", "MongoRepository<$1, String>");
        
        // Special case for ResourceNotFoundException constructor
        content = content.replaceAll("public ResourceNotFoundException\\(String resource, String id\\)", 
                                     "public ResourceNotFoundException(String resource, Object id)");

        Files.write(Paths.get(file.getAbsolutePath()), content.getBytes());
    }
}
