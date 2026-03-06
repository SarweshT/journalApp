package com.example.journal.service;

import com.example.journal.repository.UserRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito.*;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.example.journal.entity.User;
import org.springframework.security.core.userdetails.UserDetails;
import com.example.journal.service.UserDetailsServiceImpl;
import java.util.ArrayList;

import static org.mockito.Mockito.when;

public class UserDetailsServiceImpl {

    @InjectMocks
    private UserDetailsServiceImpl u;

    @Mock
    private UserRepository userRepository;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void loadUserByUserNameTest(){
//        when(userRepository.findByUserName(ArgumentMatchers.anyString())).thenReturn(User.builder().userName("ram").password("inrinrick").roles(new ArrayList<>()).build());
//        UserDetails user = u.loadUserByUsername("ram");
//        Assertions.assertNotNull(user);
    }
}
