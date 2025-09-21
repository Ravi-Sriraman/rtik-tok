package ai.ravi.rtiktok.service;

import static ai.ravi.rtiktok.util.VideoMetadataMapper.videoMetadataEntityToResponse;
import static ai.ravi.rtiktok.util.VideoMetadataMapper.videoMetadataRequestToEntity;

import ai.ravi.rtiktok.entity.VideoMetadata;
import ai.ravi.rtiktok.exception.NotFoundException;
import ai.ravi.rtiktok.model.VideoMetadataRequest;
import ai.ravi.rtiktok.model.VideoMetadataResponse;
import ai.ravi.rtiktok.repository.VideoMetadataRepository;
import ai.ravi.rtiktok.util.VideoMetadataMapper;
import org.springframework.stereotype.Service;

@Service
public class VideoMetadataService {

    private final VideoMetadataRepository videoMetadataRepository;

    public VideoMetadataService(final VideoMetadataRepository videoMetadataRepository) {
        this.videoMetadataRepository = videoMetadataRepository;
    }

    public VideoMetadataResponse findById(final Long id) {
        return videoMetadataRepository.findById(id)
                .map(VideoMetadataMapper::videoMetadataEntityToResponse)
                .orElseThrow(() -> new NotFoundException("Video datan"));
    }

    public VideoMetadataResponse addNewVideo(final VideoMetadataRequest request) {
        final var videoMetadata = videoMetadataRequestToEntity(request);
        final var videoMetadataEntity = videoMetadataRepository.save(videoMetadata);
        return VideoMetadataMapper.videoMetadataEntityToResponse(videoMetadataEntity);
    }

    public VideoMetadataResponse updateVideoMetadata(final VideoMetadataRequest request) {
        //TODO handle update
        final var videoMetadata = videoMetadataRequestToEntity(request);
        final var response = videoMetadataRepository.save(videoMetadata);
        return videoMetadataEntityToResponse(response);
    }

    public void deleteVideoMetadata(final Long id) {
        if (videoMetadataRepository.existsVideoMetadataById(id)) {
            videoMetadataRepository.deleteById(id);
            return;
        }

        throw new IllegalArgumentException("Video is not found for the given id: " + id);
    }
}
