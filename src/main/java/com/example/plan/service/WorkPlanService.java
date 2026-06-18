package com.example.plan.service;
/** @author PLanxuli */
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.plan.dto.ApprovalRequest;
import com.example.plan.dto.PlanSubmitRequest;
import com.example.plan.entity.WorkPlan;
import com.example.plan.utils.AuthUser;
import com.example.plan.vo.PlanVO;

import java.util.List;

public interface WorkPlanService extends IService<WorkPlan> {
    PlanVO submitPlan(PlanSubmitRequest request, AuthUser employee);

    PlanVO getPlanDetail(Long planId, AuthUser currentUser);

    List<PlanVO> listMyPlans(AuthUser employee, String status, String planType);

    List<PlanVO> listPlansForLeader(String status, String planType);

    PlanVO approvePlan(Long planId, ApprovalRequest request, AuthUser leader);
}
