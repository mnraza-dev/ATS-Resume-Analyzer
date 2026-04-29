import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.regex.Pattern;

public class FixEntities {

    public static void main(String[] args) throws IOException {
        File entityDir = new File("backend/src/main/java/com/resumeiq/entity");
        if (entityDir.exists() && entityDir.isDirectory()) {
            for (File f : entityDir.listFiles()) {
                if (f.getName().endsWith(".java")) {
                    fixEntity(f);
                }
            }
        }
        System.out.println("Entities fixed.");
    }

    private static void fixEntity(File file) throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(file.getAbsolutePath())));
        
        // Remove leftover index/table closing and intermediate commas
        content = content.replaceAll("(?m)^\\s*\\}\\)\\s*$", "");
        content = content.replaceAll("(?m)^\\s*,\\s*$", "");
        content = content.replaceAll("@Table\\(.*?\\)", "");
        content = content.replaceAll("@Column(\\(.*?\\))?", "");
        content = content.replaceAll("@Enumerated\\(.*?\\)", "");
        content = content.replaceAll("@Index\\(.*?\\)", "");
        
        // Remove empty lines and redundant symbols between annotations and class
        content = content.replaceAll("(?m)^\\s*@Document\\s*\\n\\s*[,\\s]*", "@Document\n");
        
        Files.write(Paths.get(file.getAbsolutePath()), content.getBytes());
    }
}
