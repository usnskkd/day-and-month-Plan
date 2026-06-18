package com.example.plan.controller;
/** @author PLanxuli */
import com.example.plan.common.ApiResponse;
import com.example.plan.common.RequireRole;
import com.example.plan.constant.PlanStatuses;
import com.example.plan.constant.Roles;
import com.example.plan.dto.ApprovalRequest;
import com.example.plan.dto.PlanSubmitRequest;
import com.example.plan.service.WorkPlanService;
import com.example.plan.utils.CurrentUserContext;
import com.example.plan.vo.PlanVO;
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
@RequestMapping("/api/plans")
public class WorkPlanController {
    private final WorkPlanService workPlanService;

    public WorkPlanController(WorkPlanService workPlanService) {
        this.workPlanService = workPlanService;
    }

    @RequireRole(Roles.EMPLOYEE)
    @PostMapping
    public ApiResponse<PlanVO> submit(@Valid @RequestBody PlanSubmitRequest request) {
        return ApiResponse.success(workPlanService.submitPlan(request, CurrentUserContext.get()));
    }

    @RequireRole(Roles.EMPLOYEE)
    @GetMapping("/my")
    public ApiResponse<List<PlanVO>> myPlans(@RequestParam(required = false) String status,
                                             @RequestParam(required = false) String planType) {
        return ApiResponse.success(workPlanService.listMyPlans(CurrentUserContext.get(), status, planType));
    }

    @RequireRole(Roles.LEADER)
    @GetMapping("/leader")
    public ApiResponse<List<PlanVO>> leaderPlans(@RequestParam(required = false) String status,
                                                 @RequestParam(required = false) String planType) {
        return ApiResponse.success(workPlanService.listPlansForLeader(status, planType));
    }

    @RequireRole(Roles.LEADER)
    @GetMapping("/pending")
    public ApiResponse<List<PlanVO>> pendingPlans(@RequestParam(required = false) String planType) {
        return ApiResponse.success(workPlanService.listPlansForLeader(PlanStatuses.SUBMITTED, planType));
    }

    @GetMapping("/{planId}")
    public ApiResponse<PlanVO> detail(@PathVariable Long planId) {
        return ApiResponse.success(workPlanService.getPlanDetail(planId, CurrentUserContext.get()));
    }

    @RequireRole(Roles.LEADER)
    @PostMapping("/{planId}/approval")
    public ApiResponse<PlanVO> approve(@PathVariable Long planId, @Valid @RequestBody ApprovalRequest request) {
        return ApiResponse.success(workPlanService.approvePlan(planId, request, CurrentUserContext.get()));
    }
}
