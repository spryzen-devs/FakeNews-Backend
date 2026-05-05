package com.example.Test.Service;

import com.example.Test.DTO.AnalysisRequest;
import com.example.Test.Entity.Analysis;
import com.example.Test.Entity.News;
import com.example.Test.Repository.AnalysisRepository;
import com.example.Test.Repository.NewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AnalysisService {
    @Autowired
    private AnalysisRepository analysisRepository;

    @Autowired
    private RuleService ruleService;
    @Autowired
    private NewsRepository newsRepository;
    public Analysis saveAnalysis(AnalysisRequest request){
        News news = newsRepository.getById(request.getNewsId());
        Analysis analysis = new Analysis();
        analysis.setNews(news);
        int s1 = ruleService.rule1(news.getContent());
        int s2 = ruleService.rule2(news.getContent());
        int s3 = ruleService.rule3(news.getContent());
        int s4 = ruleService.rule4(news.getContent());
        int s5 = ruleService.rule5(news.getContent());
        int s6 = ruleService.rule6(news.getContent());
        int s7 = ruleService.rule7(news.getContent());
        analysis.setFinalScore((s1+s2+s3+s4+s5+s6+s7));
        if(analysis.getFinalScore() < 245){
            analysis.setLabel("negative");
        }else {
            analysis.setLabel("positive");
        }
        return analysisRepository.save(analysis);
    }
}
