# 🚀 Production Deployment Guide

This guide explains how to deploy the ResumeIQ platform to production using **Render** (Backend) and **Vercel** (Frontend).

## 1. Backend Deployment (Render)

1. **Create a New Web Service** on [Render](https://render.com/).
2. **Connect your Repository**.
3. **Environment Settings**:
   - **Runtime**: `Docker`
   - **Plan**: `Starter` (or higher)
4. **Environment Variables**:
   Add all variables from `env.example`.
   - Ensure `APP_URL` is set to your Vercel URL (e.g., `https://resume-iq.vercel.app`).
   - Ensure `SPRING_DATA_MONGODB_URI` is correct.
5. **Disk (Optional)**:
   If you want to persist uploaded resumes across restarts, add a **Disk** in Render:
   - **Mount Path**: `/app/uploads`
   - **Size**: 1GB+

## 2. Frontend Deployment (Vercel)

1. **Create a New Project** on [Vercel](https://vercel.com/).
2. **Connect your Repository**.
3. **Build Settings**:
   - **Framework Preset**: `Vite`
   - **Root Directory**: `frontend`
   - **Build Command**: `npm run build`
   - **Output Directory**: `dist`
4. **Environment Variables**:
   - `VITE_API_BASE_URL`: Set this to your Render backend URL + `/api/v1` (e.g., `https://resume-iq-backend.onrender.com/api/v1`).
5. **Deploy!**

## 3. Database (MongoDB Atlas)

1. Go to [MongoDB Atlas](https://www.mongodb.com/cloud/atlas).
2. Go to **Network Access**.
3. Click **Add IP Address**.
4. Choose **Allow Access From Anywhere** (0.0.0.0/0) since Render IPs can change.

## 4. Troubleshooting

- **CORS Issues**: Ensure `APP_URL` in the backend matches the frontend URL exactly (including `https://`).
- **404 on Refresh**: The `nginx.conf` and Vercel's default routing handle this, but if you see issues on Vercel, you might need a `vercel.json` with rewrites.

---

### Vercel Routing Fix (if needed)
Create `frontend/vercel.json`:
```json
{
  "rewrites": [
    { "source": "/api/v1/:path*", "destination": "https://your-backend.render.com/api/v1/:path*" },
    { "source": "/(.*)", "destination": "/index.html" }
  ]
}
```
