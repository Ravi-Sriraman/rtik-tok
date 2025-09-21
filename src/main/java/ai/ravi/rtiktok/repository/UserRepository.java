package ai.ravi.rtiktok.repository;

import ai.ravi.rtiktok.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findUserByEmailId(final String emailId);

    boolean existsUserByEmailId(String emailId);

    void deleteUserByEmailId(String emailId);
}
