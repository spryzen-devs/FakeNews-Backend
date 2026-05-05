package com.example.Test.Service;

import com.example.Test.Entity.Rules;
import com.example.Test.History.ContentHistory;
import com.example.Test.Repository.RuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class RuleService {
    @Autowired
    private RuleRepository ruleRepository;
    @Autowired
    private ContentHistory contentHistory;
    public Rules saveRule(Rules rule){
        return ruleRepository.save(rule);
    }

    public int rule1(String content){
        int len = content.length();
        if(len > 100){
            return 0;
        }
        return 35;
    }

    public int rule2(String content){
        String[] words = content.split(" ");
        for(int i=0;i<words.length;i++){
            if(words[i].equalsIgnoreCase("shocking")){
                return 0;
            }
        }
        return 35;
    }

    public int rule3(String content){
        String[] words = content.split(" ");
        if(words.length > 10){
            return 0;
        }
        return 35;
    }

    public int rule4(String content){
        Map<String,String> map = contentHistory.getMap();
        if(map.containsKey(content)){
            return 0;
        }
        return 35;
    }

    public int rule5(String content){
        String[] words = content.split(" ");
        for(int i=0;i<words.length;i++){
            if(words[i].equalsIgnoreCase("breaking")){
                return 0;
            }
        }
        return 35;
    }

    public int rule6(String content){
        String[] words = content.split(" ");
        for(int i=0;i<words.length;i++){
            if(words[i].equalsIgnoreCase("scam")){
                return 0;
            }
        }
        return 35;
    }

    public int rule7(String content){
        String[] words = content.split(" ");
        for(int i=0;i<words.length;i++){
            if(words[i].equalsIgnoreCase("real")){
                return 0;
            }
        }
        return 35;
    }
}
