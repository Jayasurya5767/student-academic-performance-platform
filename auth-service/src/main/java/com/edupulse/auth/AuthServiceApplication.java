
package com.edupulse.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class AuthServiceApplication {

    public static void main(String[] args) {

        SpringApplication.run(AuthServiceApplication.class, args);

        // Generate BCrypt password hash
        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder();

        String hashedPassword =
                encoder.encode("admin123");

        System.out.println("ADMIN PASSWORD HASH:");
        System.out.println(hashedPassword);
    }
}
