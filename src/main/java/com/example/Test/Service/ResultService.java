package com.example.Test.Service;

import com.example.Test.DTO.ResultRequest;
import com.example.Test.Entity.Analysis;
import com.example.Test.Entity.Result;
import com.example.Test.History.ContentHistory;
import com.example.Test.Repository.AnalysisRepository;
import com.example.Test.Repository.ResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ResultService {
    @Autowired
    private ResultRepository resultRepository;
    @Autowired
    private AnalysisRepository analysisRepository;
    @Autowired
    private ContentHistory contentHistory;
    public Result saveResult(ResultRequest request){
        Analysis analysis = analysisRepository.getById(request.getAnalysisId());
        if(analysis == null){
            return null;
        }
        Result res = new Result();
        String st = analysis.getLabel();
        String content = analysis.getNews().getContent();
        contentHistory.getMap().put(content,st);
        if(st.equals("positive")){
            res.setExp("The news is real news");
        }else {
            res.setExp("The news is fake news");
        }
        res.setAnalysis(analysis);
        return resultRepository.save(res);
    }
}
