package com.example.Test.History;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ContentHistory {
    Map<String,String> map = new HashMap<>();
    public Map<String,String> getMap(){
        return map;
    }
}
