package com.example.Test.Controller;

import com.example.Test.DTO.ResultRequest;
import com.example.Test.Entity.Result;
import com.example.Test.Service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/result")
public class ResultController {
    @Autowired
    private ResultService resultService;

    @PostMapping("/save")
    public Result saveResult(@RequestBody ResultRequest request){
        return resultService.saveResult(request);
    }
}
