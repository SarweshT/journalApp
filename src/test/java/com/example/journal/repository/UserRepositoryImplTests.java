package com.example.journal.repository;

import com.example.journal.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@Slf4j
public class UserRepositoryImplTests {

    @Autowired
    private UserRepositoryImpl userRepository;

    @Test
    public void testSaveNewUser(){
        Assertions.assertNotNull(userRepository.getUserForSA());
        log.info("There is me with valid email & sentiment true");
//        List<User> userForSA = userRepository.getUserForSA();
//        userForSA.forEach(user -> {
//            // Perform operations on each user
//            System.out.println(user.getUserName());
//            log.info("There is me with valid email & sentiment true");
//            // Example operation
//        });
    }
}
