package com.example.Test.Service;

import com.example.Test.DTO.NewsRequest;
import com.example.Test.Entity.News;
import com.example.Test.Repository.NewsRepository;
import com.example.Test.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;

@Service
public class NewsService {
    @Autowired
    private NewsRepository newsRepository;
    @Autowired
    private UserRepository userRepository;
    public News saveNews(NewsRequest request){
        News news = new News();
        news.setContent(request.getContent());
        news.setType(request.getType());
        news.setUser(userRepository.getById(request.getUserId()));
        news.setDatetime(LocalDateTime.now());
        return newsRepository.save(news);
    }
}
