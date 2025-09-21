package ai.ravi.rtiktok.util;

import ai.ravi.rtiktok.entity.User;
import ai.ravi.rtiktok.model.UserRequest;
import ai.ravi.rtiktok.model.UserResponse;
import org.springframework.security.crypto.password.PasswordEncoder;

public class UserMapper {
    private UserMapper() {
        throw new IllegalArgumentException("Utility class should not be initialized.");
    }

    public static User userRequestToUser(final UserRequest request) {
        final User user = new User();
        user.setEmailId(request.emailId());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        return user;
    }

    public static User userRequestToUserWithEncodedPassword(final UserRequest request, final PasswordEncoder passwordEncoder) {
        final User user = userRequestToUser(request);
        user.setPassword(passwordEncoder.encode(request.password()));
        return user;
    }

    public static UserResponse userToResponse(final User user) {
        return new UserResponse(user.getEmailId(), user.getFirstName(), user.getLastName());
    }
}
