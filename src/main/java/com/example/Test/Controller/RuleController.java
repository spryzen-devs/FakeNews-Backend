package com.example.Test.Controller;

import com.example.Test.Entity.Rules;
import com.example.Test.Service.RuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rules")
public class RuleController {
    @Autowired
    private RuleService ruleService;

    @PostMapping("/save")
    public Rules saveRules(@RequestBody Rules rules){
        return ruleService.saveRule(rules);
    }

    @GetMapping("rule1/{content}")
    public int rule1(@PathVariable String content){
        return ruleService.rule1(content);
    }
}
