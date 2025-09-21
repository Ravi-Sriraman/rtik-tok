package ai.ravi.rtiktok;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {


    @Test
    void generatePassword() {
        final var passwordGenerator = new BCryptPasswordEncoder();
        System.out.println(passwordGenerator.encode("password"));
    }
}
