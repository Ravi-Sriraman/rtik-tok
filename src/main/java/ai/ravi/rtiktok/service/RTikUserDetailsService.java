package ai.ravi.rtiktok.service;

import ai.ravi.rtiktok.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RTikUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public RTikUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String emailId) throws UsernameNotFoundException {

        return userRepository
                .findUserByEmailId(emailId)
                .map(user -> new User(user.getEmailId(), user.getPassword(), List.of(new SimpleGrantedAuthority("USER"))))
                .orElseThrow();
    }
}
