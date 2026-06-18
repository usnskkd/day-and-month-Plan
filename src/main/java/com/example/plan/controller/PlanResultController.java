package com.example.plan.controller;
/** @author PLanxuli */
import com.example.plan.common.ApiResponse;
import com.example.plan.common.RequireRole;
import com.example.plan.constant.ResultStatuses;
import com.example.plan.constant.Roles;
import com.example.plan.dto.AcceptanceRequest;
import com.example.plan.dto.ResultSubmitRequest;
import com.example.plan.service.PlanResultService;
import com.example.plan.utils.CurrentUserContext;
import com.example.plan.vo.ResultVO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@Validated
@RestController
@RequestMapping("/api/results")
public class PlanResultController {
    private final PlanResultService planResultService;

    public PlanResultController(PlanResultService planResultService) {
        this.planResultService = planResultService;
    }

    @RequireRole(Roles.EMPLOYEE)
    @PostMapping
    public ApiResponse<ResultVO> submit(@Valid @RequestBody ResultSubmitRequest request) {
        return ApiResponse.success(planResultService.submitResult(request, CurrentUserContext.get()));
    }

    @RequireRole(Roles.EMPLOYEE)
    @GetMapping("/my")
    public ApiResponse<List<ResultVO>> myResults(@RequestParam(required = false) String status) {
        return ApiResponse.success(planResultService.listMyResults(CurrentUserContext.get(), status));
    }

    @RequireRole(Roles.LEADER)
    @GetMapping("/leader")
    public ApiResponse<List<ResultVO>> leaderResults(@RequestParam(required = false) String status) {
        return ApiResponse.success(planResultService.listResultsForLeader(status));
    }

    @RequireRole(Roles.LEADER)
    @GetMapping("/pending")
    public ApiResponse<List<ResultVO>> pendingResults() {
        return ApiResponse.success(planResultService.listResultsForLeader(ResultStatuses.SUBMITTED));
    }

    @GetMapping("/{resultId}")
    public ApiResponse<ResultVO> detail(@PathVariable Long resultId) {
        return ApiResponse.success(planResultService.getResultDetail(resultId, CurrentUserContext.get()));
    }

    @RequireRole(Roles.LEADER)
    @PostMapping("/{resultId}/acceptance")
    public ApiResponse<ResultVO> accept(@PathVariable Long resultId, @Valid @RequestBody AcceptanceRequest request) {
        return ApiResponse.success(planResultService.acceptResult(resultId, request, CurrentUserContext.get()));
    }
}
