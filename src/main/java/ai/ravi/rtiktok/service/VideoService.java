package ai.ravi.rtiktok.service;

import ai.ravi.rtiktok.entity.VideoMetadata;
import ai.ravi.rtiktok.model.VideoMetadataResponse;
import ai.ravi.rtiktok.repository.VideoMetadataRepository;
import ai.ravi.rtiktok.util.VideoMetadataMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class VideoService {

    private final VideoMetadataRepository videoMetadataRepository;
    private final Path fileStorageLocation;

    public VideoService(VideoMetadataRepository videoMetadataRepository,
                       @Value("${app.file.upload-dir:./uploads}") String uploadDir) {
        this.videoMetadataRepository = videoMetadataRepository;
        this.fileStorageLocation = Paths.get(uploadDir).toAbsolutePath().normalize();

        try {
            Files.createDirectories(this.fileStorageLocation);
        } catch (Exception ex) {
            throw new RuntimeException("Could not create the directory where the uploaded files will be stored.", ex);
        }
    }

    public VideoMetadataResponse uploadVideo(MultipartFile file, String title, String description) throws IOException {
        String fileName = storeFile(file);

        VideoMetadata videoMetadata = new VideoMetadata();
        videoMetadata.setTitle(title);
        videoMetadata.setDescription(description);
        videoMetadata.setFileName(fileName);
        videoMetadata.setContentType(file.getContentType());
        videoMetadata.setFileSize(file.getSize());
        videoMetadata.setUploadedAt(System.currentTimeMillis());
        videoMetadata.setUploadedBy(1L); // TODO: Get from security context

        VideoMetadata savedVideo = videoMetadataRepository.save(videoMetadata);

        // Update the URL with the actual video ID
        savedVideo.setUrl("/api/v1/videos/stream/" + savedVideo.getId());
        savedVideo = videoMetadataRepository.save(savedVideo);

        return VideoMetadataMapper.videoMetadataEntityToResponse(savedVideo);
    }

    private String storeFile(MultipartFile file) throws IOException {
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();

        Path targetLocation = this.fileStorageLocation.resolve(fileName);
        Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

        return fileName;
    }

    public Resource getVideoResource(Long videoId) throws Exception {
        VideoMetadata videoMetadata = videoMetadataRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found with id: " + videoId));

        Path filePath = this.fileStorageLocation.resolve(videoMetadata.getFileName()).normalize();
        Resource resource = new UrlResource(filePath.toUri());

        if (resource.exists()) {
            return resource;
        } else {
            throw new RuntimeException("File not found: " + videoMetadata.getFileName());
        }
    }

    public VideoMetadataResponse getVideoMetadata(Long videoId) {
        VideoMetadata videoMetadata = videoMetadataRepository.findById(videoId)
                .orElseThrow(() -> new RuntimeException("Video not found with id: " + videoId));
        return VideoMetadataMapper.videoMetadataEntityToResponse(videoMetadata);
    }

    public List<VideoMetadataResponse> getAllVideos() {
        return videoMetadataRepository.findAll()
                .stream()
                .map(VideoMetadataMapper::videoMetadataEntityToResponse)
                .collect(Collectors.toList());
    }
}