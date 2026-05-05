package com.example.Test.Controller;

import com.example.Test.DTO.NewsRequest;
import com.example.Test.Entity.News;
import com.example.Test.Service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/news")
public class NewsController {
    @Autowired
    private NewsService newsService;

    @PostMapping("/save")
    public News saveNews(@RequestBody NewsRequest request){
        return newsService.saveNews(request);

    }
}
