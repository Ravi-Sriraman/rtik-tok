package ai.ravi.rtiktok.repository;

import ai.ravi.rtiktok.entity.VideoMetadata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VideoMetadataRepository extends JpaRepository<VideoMetadata, Long> {

    Optional<VideoMetadata> findVideoMetadataById(Long id);

    boolean existsVideoMetadataById(Long id);
}
