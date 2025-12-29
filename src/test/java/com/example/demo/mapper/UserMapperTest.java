package com.example.demo.mapper;

import com.example.demo.dto.request.UserCreateRequest;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.Arrays;
import java.util.HashSet;

public class UserMapperTest {

    private final UserMapper userMapper = Mappers.getMapper(UserMapper.class);

    @Test
    void toEntityTest() {
        UserCreateRequest request = new UserCreateRequest();
        request.setEmail("test@example.com");
        request.setPassword("password123");

        User user = userMapper.toEntity(request);

        Assertions.assertNotNull(user);
        Assertions.assertEquals(request.getEmail(), user.getEmail());
        Assertions.assertEquals(request.getPassword(), user.getPassword());
    }

    @Test
    void toResponseTest() {
        User user = new User();
        user.setId(1L);
        user.setEmail("admin@example.com");

        Role role1 = new Role();
        role1.setId(1L);
        role1.setName("ADMIN");

        Role role2 = new Role();
        role2.setId(2L);
        role2.setName("USER");

        // Используем HashSet вместо Set.of для избежания ошибки duplicate element
        user.setRoles(new HashSet<>(Arrays.asList(role1, role2)));

        UserResponse response = userMapper.toResponse(user);

        Assertions.assertNotNull(response);
        Assertions.assertEquals(user.getId(), response.getId());
        Assertions.assertEquals(user.getEmail(), response.getEmail());
        Assertions.assertEquals(2, response.getRoles().size());
        Assertions.assertTrue(response.getRoles().contains("ADMIN"));
        Assertions.assertTrue(response.getRoles().contains("USER"));
    }
}
