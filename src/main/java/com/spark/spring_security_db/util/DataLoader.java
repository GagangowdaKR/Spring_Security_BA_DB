package com.spark.spring_security_db.util;

import com.spark.spring_security_db.entity.UserEntity;
import com.spark.spring_security_db.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            UserEntity admin = new UserEntity();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin-pass"));
            admin.setRole("ADMIN");

            UserEntity user = new UserEntity();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user-pass"));
            user.setRole("USER");

            userRepository.save(admin);
            userRepository.save(user);

            System.out.println("✅ Sample users added to DB");

        }
    }
}

