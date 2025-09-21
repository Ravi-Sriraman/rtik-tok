package ai.ravi.rtiktok.service;

import ai.ravi.rtiktok.exception.NotFoundException;
import ai.ravi.rtiktok.model.UserRequest;
import ai.ravi.rtiktok.model.UserResponse;
import ai.ravi.rtiktok.repository.UserRepository;
import ai.ravi.rtiktok.util.UserMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import static ai.ravi.rtiktok.util.UserMapper.userRequestToUser;
import static ai.ravi.rtiktok.util.UserMapper.userRequestToUserWithEncodedPassword;
import static ai.ravi.rtiktok.util.UserMapper.userRequestToUser;
import static ai.ravi.rtiktok.util.UserMapper.userToResponse;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(final UserRepository userRepository,
                       final PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse addUser(final UserRequest request) {
        if (userRepository.existsUserByEmailId(request.emailId())) {
            throw new RuntimeException("User already exists");
        }
        final var user = userRequestToUserWithEncodedPassword(request, passwordEncoder);
        final var response = userRepository.save(user);
        return userToResponse(response);
    }

    public UserResponse findById(final long id) {
        return userRepository.findById(id)
                .map(UserMapper::userToResponse)
                .orElseThrow(() -> new NotFoundException("User not found for the id: " + id));
    }

    public UserResponse findByEmail(final String emailId) {
        return userRepository.findUserByEmailId(emailId)
                .map(UserMapper::userToResponse)
                .orElseThrow(() -> new NotFoundException("User not found for the email: " + emailId));
    }

    public void deleteByEmail(final String emailId) {
        if (userRepository.existsUserByEmailId(emailId)) {
            userRepository.deleteUserByEmailId(emailId);
            return;
        }
        throw new NotFoundException("User not found for the email id: " + emailId);
    }

    public UserResponse updateUser(final UserRequest request) {
        //TODO handle not found exception
        final var user = userRequestToUser(request);
        final var updatedUser = userRepository.save(user);
        return userToResponse(updatedUser);
    }
}
