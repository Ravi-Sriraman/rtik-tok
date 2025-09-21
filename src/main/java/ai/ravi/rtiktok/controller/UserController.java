package ai.ravi.rtiktok.controller;

import ai.ravi.rtiktok.model.UserRequest;
import ai.ravi.rtiktok.model.UserResponse;
import ai.ravi.rtiktok.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{emailId}")
    public ResponseEntity<UserResponse> findByEmail(@PathVariable("emailId") final String emailId) {
        final var response = userService.findByEmail(emailId);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(final UserRequest request) {
        final var response = userService.addUser(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<UserResponse> updateUser(final UserRequest request) {
        final var response = userService.updateUser(request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{emailId}")
    public ResponseEntity<?> deleteUser( @PathVariable("emailId") final String emailId) {
        userService.deleteByEmail(emailId);
        return ResponseEntity.noContent().build();
    }
}
