package ai.ravi.rtiktok.controller;

import ai.ravi.rtiktok.model.VideoMetadataRequest;
import ai.ravi.rtiktok.model.VideoMetadataResponse;
import ai.ravi.rtiktok.service.VideoMetadataService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/video-metadata")
public class VideoMetadataController {

    private final VideoMetadataService videoMetadataService;

    public VideoMetadataController(VideoMetadataService videoMetadataService) {
        this.videoMetadataService = videoMetadataService;
    }

    @PostMapping
    public ResponseEntity<VideoMetadataResponse> addVideo(final VideoMetadataRequest request) {
        final var response = videoMetadataService.addNewVideo(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public VideoMetadataResponse findById(final @PathVariable("id") Long id) {
        return videoMetadataService.findById(id);
    }

    @PutMapping
    public ResponseEntity<VideoMetadataResponse> updateVideoMetadata(final VideoMetadataRequest request) {
        final var response = videoMetadataService.updateVideoMetadata(request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVideoMetadata(@PathVariable("id") Long id) {
        videoMetadataService.deleteVideoMetadata(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
