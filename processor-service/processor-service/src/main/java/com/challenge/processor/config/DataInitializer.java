package com.challenge.processor.config;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.challenge.processor.entity.UserEntity;
import com.challenge.processor.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initUsers(UserRepository repository) {

        return args -> {

            if (repository.findByUsername("admin").isEmpty()) {

                BCryptPasswordEncoder encoder =
                        new BCryptPasswordEncoder();

                UserEntity user = UserEntity.builder()
                        .username("admin")
                        .password(
                                encoder.encode("admin123")
                        )
                        .build();

                repository.save(user);
            }
        };
    }
}