package ai.ravi.rtiktok.model;

public record VideoMetadataRequest(Long id,
                                   String title,
                                   String description,
                                   String url) {
}
