package ai.ravi.rtiktok.model;

public record VideoMetadataResponse(Long id,
                                    String title,
                                    String description,
                                    String url,
                                    String fileName,
                                    String contentType,
                                    Long fileSize,
                                    long uploadedBy,
                                    long uploadedAt) {
}
