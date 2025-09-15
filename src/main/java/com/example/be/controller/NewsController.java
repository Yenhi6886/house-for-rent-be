package com.example.be.controller;

import com.example.be.dto.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/news")
public class NewsController {

    @GetMapping("/feed")
    public ApiResponse<String> getNewsFeed() {
        return ApiResponse.success("Chào mừng bạn đến với News Feed!", "News feed content here");
    }
}
