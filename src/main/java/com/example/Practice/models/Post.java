package com.example.Practice.models;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Post{
    @JsonProperty("id")
    String one;
    @JsonProperty("title")
    String two;
    @JsonProperty("userId")
    String three;
    @JsonProperty("body")
    String four;
}
