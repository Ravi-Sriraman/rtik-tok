# RTikTok - TikTok-like Web Application

A full-stack web application similar to TikTok, built with Spring Boot backend and React frontend.

## Features

- 📱 TikTok-like vertical video feed
- 🎥 Video upload functionality
- 🎯 Video streaming with automatic playback
- 📊 Video metadata management
- 🎨 Modern, responsive UI with styled-components
- 🔒 CORS enabled for frontend-backend communication

## Tech Stack

### Backend
- **Spring Boot 3.5.6** - Java framework
- **Spring Data JPA** - Database operations
- **PostgreSQL** - Database
- **Spring Security** - Authentication & authorization
- **Multipart file handling** - Video uploads

### Frontend
- **React 18** with TypeScript - Frontend framework
- **Styled Components** - CSS-in-JS styling
- **Axios** - HTTP client
- **Responsive design** - Mobile-first approach

## Prerequisites

- Java 17+
- Node.js 16+
- PostgreSQL database
- Gradle (included via wrapper)

## Setup Instructions

### 1. Database Setup

Create a PostgreSQL database:
```sql
CREATE DATABASE rtiktok;
```

### 2. Backend Setup

1. Configure database connection in `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/rtiktok
    username: postgres
    password: your_password
```

2. Build and run the Spring Boot application:
```bash
./gradlew bootRun
```

The backend will start on `http://localhost:8080`

### 3. Frontend Setup

1. Navigate to the frontend directory:
```bash
cd rtik-tok-frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start the development server:
```bash
npm start
```

The frontend will start on `http://localhost:3000`

## API Endpoints

### Video Management
- `POST /api/v1/videos/upload` - Upload a new video
- `GET /api/v1/videos/all` - Get all videos
- `GET /api/v1/videos/stream/{videoId}` - Stream video by ID
- `GET /api/v1/videos/{videoId}/metadata` - Get video metadata

### Video Metadata CRUD
- `POST /api/v1/video-metadata` - Create video metadata
- `GET /api/v1/video-metadata/{id}` - Get video metadata by ID
- `PUT /api/v1/video-metadata` - Update video metadata
- `DELETE /api/v1/video-metadata/{id}` - Delete video metadata

## Usage

1. **Start both backend and frontend servers**
2. **Open** `http://localhost:3000` in your browser
3. **Upload videos** using the "Upload" button in the header
4. **Browse videos** by scrolling vertically (like TikTok)
5. **Control playback** by clicking on videos

## Project Structure

```
rtik-tok/
├── src/main/java/ai/ravi/rtiktok/
│   ├── controller/          # REST controllers
│   ├── entity/             # JPA entities
│   ├── model/              # DTOs and request/response models
│   ├── repository/         # JPA repositories
│   ├── service/            # Business logic
│   └── util/               # Utility classes
├── src/main/resources/
│   └── application.yml     # Configuration
├── rtik-tok-frontend/
│   └── src/
│       ├── components/     # React components
│       └── services/       # API services
└── uploads/               # Video storage directory
```

## Key Components

### Backend
- **VideoController** - Handles video upload and streaming
- **VideoMetadataController** - CRUD operations for metadata
- **VideoService** - Business logic for video operations
- **VideoMetadata** - JPA entity for video information

### Frontend
- **VideoFeed** - Main component displaying video feed
- **VideoPlayer** - Video playback with controls
- **VideoUpload** - Upload form modal
- **VideoInfo** - Displays video title and description
- **VideoActions** - Like, comment, share buttons

## Testing

### Upload Test Video
1. Use any MP4, MOV, or WebM video file
2. Click "Upload" button in the app header
3. Fill in title and description
4. Select your video file
5. Click "Upload"

### View Videos
- Videos will appear in the main feed
- Scroll vertically to browse videos
- Click to play/pause
- Videos auto-play when in view

## Configuration

### File Upload Limits
Configure in `application.yml`:
```yaml
spring:
  servlet:
    multipart:
      max-file-size: 100MB
      max-request-size: 100MB
```

### Storage Directory
```yaml
app:
  file:
    upload-dir: ./uploads
```

## Development Notes

- Videos are stored locally in the `uploads/` directory
- CORS is enabled for `http://localhost:3000`
- Database schema is auto-generated via JPA
- Frontend uses TypeScript for type safety
- Responsive design works on mobile and desktop

## Future Enhancements

- User authentication and profiles
- Video likes and comments
- Video recommendations
- Social features (following, feeds)
- Video compression and optimization
- Cloud storage integration
- Real-time notifications