package com.example.Practice.controller;

import com.example.Practice.model.User;
import com.example.Practice.models.Post;
import com.example.Practice.service.UserService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/fetch")
    public String fetchAndSaveUsers() {
        List<User> users = userService.fetchUsersFromApi();
        userService.saveUsers(users);
        return users.size() + " users saved to DB!";
    }

    // Get from DB
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/post")
    public void savePost(@RequestBody String body) {
        UserService.Post post = userService.new Post();

        Object object = body;

        ObjectMapper objectMapper = new ObjectMapper();


        try {
            Post p = objectMapper.readValue(body, Post.class);
//            objectMapper.readValue(body, new TypeReference<Map<String,String>>() {
//            }).get("title");
            System.out.println(p);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }


        System.out.println(body);

    }
}

