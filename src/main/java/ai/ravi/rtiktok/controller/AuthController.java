package ai.ravi.rtiktok.controller;

import ai.ravi.rtiktok.model.AuthResponse;
import ai.ravi.rtiktok.model.UserRequest;
import ai.ravi.rtiktok.service.UserService;
import ai.ravi.rtiktok.util.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/api/v1/oauth")
public class AuthController {


    private final UserDetailsService userDetailsService;

    private final AuthenticationManager authenticationManager;

    private final JwtUtil jwtUtil;
    private final UserService userService;

    public AuthController(
            final UserDetailsService userDetailsService,
            final AuthenticationManager authenticationManager,
            final JwtUtil jwtUtil, UserService userService) {

        this.userDetailsService = userDetailsService;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }

    @PostMapping("/login")
    public AuthResponse loginUser(final @RequestBody UserRequest request) {

        final var authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.emailId(), request.password()));
        if (!authenticate.isAuthenticated()) {
            throw new RuntimeException("Not Authenticated.");
        }

        final var userDetails = userDetailsService.loadUserByUsername(request.emailId());
        final var token = jwtUtil.generateToken(userDetails);
        return new AuthResponse(userDetails.getUsername(), token);
    }

    @PostMapping("/register")
    public AuthResponse registerUser(final @RequestBody UserRequest request) {

        userService.addUser(request);
        final var userDetails = userDetailsService.loadUserByUsername(request.emailId());
        final var token = jwtUtil.generateToken(userDetails);
        return new AuthResponse(userDetails.getUsername(), token);
    }

}
