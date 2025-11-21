package com.example.library;

import com.example.library.entity.User;
import com.example.library.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class LibraryServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryServerApplication.class, args);
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public CommandLineRunner runner(UserService userService, BCryptPasswordEncoder encoder) {
        return args -> {
            if (userService.getByUsername("admin") == null) {
                User u = new User();
                u.setUsername("admin");
                u.setName("系统管理员");
                u.setRole("ADMIN");
                u.setPassword(encoder.encode("password"));
                userService.save(u);
                System.out.println("已创建默认管理员：admin / password");
            }
        };
    }
}
