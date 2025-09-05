package com.example.Practice.service;

import com.example.Practice.model.User;
import com.example.Practice.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RestTemplate restTemplate = new RestTemplate();


    public List<User> fetchUsersFromApi() {
        String url = "https://jsonplaceholder.typicode.com/posts";
        ResponseEntity<User[]> response =
                restTemplate.getForEntity(url, User[].class);

        return Arrays.asList(response.getBody());
    }


    public List<Map<String,String>> fetchPostFromApi() {
        String url = "https://jsonplaceholder.typicode.com/posts";

       RestClient restClient= RestClient.builder().build();

       ResponseEntity<List<Map<String,String>>> response= restClient.get()
               .uri("https://jsonplaceholder.typicode.com/posts")
               .retrieve()
               .toEntity( new ParameterizedTypeReference<List<Map<String,String>>>() {});

        return response.getBody();
    }

    public void saveUsers(List<User> users) {
        userRepository.saveAll(users);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public class Post{
        String id, userId, title, body;
    }
}
