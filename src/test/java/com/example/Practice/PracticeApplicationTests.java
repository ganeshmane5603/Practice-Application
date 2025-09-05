package com.example.Practice;

import com.example.Practice.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@SpringBootTest
class PracticeApplicationTests {


    @Autowired
    UserService userService;
	@Test
	void contextLoads() {


        List<Map<String,String>> posts=userService.fetchPostFromApi();


        RestClient restClient= RestClient.builder().build();
        long startTime=System.currentTimeMillis();
        posts.parallelStream().forEach(row->{

            var res= restClient.post()
                .uri("https://jsonplaceholder.typicode.com/posts")
                 .body(row)
                .retrieve()
                .toEntity( new ParameterizedTypeReference<Map<String,String>>() {});
            System.out.println(res.getBody());

        });

        long endTime=System.currentTimeMillis(),total;

        total=endTime-startTime;

        System.out.println(TimeUnit.MILLISECONDS.toSeconds(total));
	}

}
