package com.example.plan.controller;
/** @author PLanxuli */
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> index() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("name", "日/月计划和成果验收系统后端");
        data.put("status", "running");
        data.put("login", "POST /api/auth/login");
        data.put("defaultAccounts", Arrays.asList(
                "员工 emp01 / 123456",
                "领导 leader01 / 123456"
        ));
        data.put("apis", Arrays.asList(
                "GET /api/auth/me",
                "POST /api/plans",
                "GET /api/plans/my",
                "GET /api/plans/pending",
                "POST /api/plans/{planId}/approval",
                "POST /api/results",
                "GET /api/results/my",
                "GET /api/results/pending",
                "POST /api/results/{resultId}/acceptance"
        ));
        return data;
    }
}
