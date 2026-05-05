package com.example.Test.DTO;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class NewsRequest {
    private String type;
    private String content;

    private Long userId;
}
