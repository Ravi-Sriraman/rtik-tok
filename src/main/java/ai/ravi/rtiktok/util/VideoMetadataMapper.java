package ai.ravi.rtiktok.util;

import ai.ravi.rtiktok.entity.VideoMetadata;
import ai.ravi.rtiktok.model.VideoMetadataRequest;
import ai.ravi.rtiktok.model.VideoMetadataResponse;

public class VideoMetadataMapper {

    public VideoMetadataMapper() {
        throw new IllegalArgumentException("Utility classes cannot be instantiated..");
    }

    public static VideoMetadata videoMetadataRequestToEntity(final VideoMetadataRequest request) {
        final VideoMetadata videoMetadata = new VideoMetadata();
        videoMetadata.setDescription(request.description());
        videoMetadata.setTitle(request.title());
        videoMetadata.setId(request.id());
        videoMetadata.setUrl(request.url());
        // TODO add uploaded by and uploaded at.
        return videoMetadata;
    }

    public static VideoMetadataResponse videoMetadataEntityToResponse(final VideoMetadata videoMetadata) {
        return new VideoMetadataResponse(
                videoMetadata.getId(),
                videoMetadata.getTitle(),
                videoMetadata.getDescription(),
                videoMetadata.getUrl(),
                videoMetadata.getFileName(),
                videoMetadata.getContentType(),
                videoMetadata.getFileSize(),
                videoMetadata.getUploadedBy() != null ? videoMetadata.getUploadedBy() : 0L,
                videoMetadata.getUploadedAt() != null ? videoMetadata.getUploadedAt() : 0L
        );
    }
}
