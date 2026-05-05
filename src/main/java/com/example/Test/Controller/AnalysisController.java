package com.example.Test.Controller;

import com.example.Test.DTO.AnalysisRequest;
import com.example.Test.Entity.Analysis;
import com.example.Test.Service.AnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analysis")
public class AnalysisController {
    @Autowired
    private AnalysisService analysisService;

    @PostMapping("/save")
    public Analysis SaveAnalysis(@RequestBody AnalysisRequest request){
        return analysisService.saveAnalysis(request);
    }
}
