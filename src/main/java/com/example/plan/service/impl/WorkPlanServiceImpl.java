package com.example.plan.service.impl;
/** @author PLanxuli */
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.plan.common.BusinessException;
import com.example.plan.constant.PlanStatuses;
import com.example.plan.constant.PlanTypes;
import com.example.plan.constant.Roles;
import com.example.plan.dto.ApprovalRequest;
import com.example.plan.dto.PlanSubmitRequest;
import com.example.plan.entity.WorkPlan;
import com.example.plan.mapper.WorkPlanMapper;
import com.example.plan.service.SysUserService;
import com.example.plan.service.WorkPlanService;
import com.example.plan.utils.AuthUser;
import com.example.plan.utils.TextUtil;
import com.example.plan.vo.PlanVO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class WorkPlanServiceImpl extends ServiceImpl<WorkPlanMapper, WorkPlan> implements WorkPlanService {
    private final SysUserService sysUserService;

    public WorkPlanServiceImpl(SysUserService sysUserService) {
        this.sysUserService = sysUserService;
    }

    @Override
    public PlanVO submitPlan(PlanSubmitRequest request, AuthUser employee) {
        String planType = normalizePlanType(request.getPlanType());
        validatePlanTarget(planType, request);

        WorkPlan plan = new WorkPlan();
        plan.setEmployeeId(employee.getUserId());
        plan.setPlanType(planType);
        plan.setTitle(TextUtil.trimToNull(request.getTitle()));
        plan.setContent(TextUtil.trimToNull(request.getContent()));
        plan.setPlanDate(PlanTypes.DAY.equals(planType) ? request.getPlanDate() : null);
        plan.setPlanMonth(PlanTypes.MONTH.equals(planType) ? request.getPlanMonth().trim() : null);
        plan.setStatus(PlanStatuses.SUBMITTED);
        save(plan);
        return enrich(PlanVO.from(plan));
    }

    @Override
    public PlanVO getPlanDetail(Long planId, AuthUser currentUser) {
        WorkPlan plan = requirePlan(planId);
        if (Roles.EMPLOYEE.equals(currentUser.getRole()) && !plan.getEmployeeId().equals(currentUser.getUserId())) {
            throw new BusinessException(403, "只能查看自己的计划");
        }
        return enrich(PlanVO.from(plan));
    }

    @Override
    public List<PlanVO> listMyPlans(AuthUser employee, String status, String planType) {
        LambdaQueryWrapper<WorkPlan> wrapper = Wrappers.<WorkPlan>lambdaQuery()
                .eq(WorkPlan::getEmployeeId, employee.getUserId());
        applyPlanFilters(wrapper, status, planType);
        wrapper.orderByDesc(WorkPlan::getCreateTime);
        return list(wrapper).stream()
                .map(PlanVO::from)
                .map(this::enrich)
                .collect(Collectors.toList());
    }

    @Override
    public List<PlanVO> listPlansForLeader(String status, String planType) {
        LambdaQueryWrapper<WorkPlan> wrapper = Wrappers.lambdaQuery();
        applyPlanFilters(wrapper, status, planType);
        wrapper.orderByDesc(WorkPlan::getCreateTime);
        return list(wrapper).stream()
                .map(PlanVO::from)
                .map(this::enrich)
                .collect(Collectors.toList());
    }

    @Override
    public PlanVO approvePlan(Long planId, ApprovalRequest request, AuthUser leader) {
        WorkPlan plan = requirePlan(planId);
        if (!PlanStatuses.SUBMITTED.equals(plan.getStatus())) {
            throw new BusinessException("只有待审批计划可以审批");
        }
        plan.setStatus(Boolean.TRUE.equals(request.getApproved()) ? PlanStatuses.APPROVED : PlanStatuses.REJECTED);
        plan.setApprovalComment(TextUtil.trimToNull(request.getComment()));
        plan.setApprovedBy(leader.getUserId());
        plan.setApprovedTime(LocalDateTime.now());
        updateById(plan);
        return enrich(PlanVO.from(plan));
    }

    private WorkPlan requirePlan(Long planId) {
        WorkPlan plan = getById(planId);
        if (plan == null) {
            throw new BusinessException("计划不存在");
        }
        return plan;
    }

    private void applyPlanFilters(LambdaQueryWrapper<WorkPlan> wrapper, String status, String planType) {
        if (StringUtils.hasText(status)) {
            String normalizedStatus = status.trim().toUpperCase(Locale.ROOT);
            if (!PlanStatuses.isValid(normalizedStatus)) {
                throw new BusinessException("计划状态不正确");
            }
            wrapper.eq(WorkPlan::getStatus, normalizedStatus);
        }
        if (StringUtils.hasText(planType)) {
            wrapper.eq(WorkPlan::getPlanType, normalizePlanType(planType));
        }
    }

    private String normalizePlanType(String planType) {
        String normalized = planType == null ? null : planType.trim().toUpperCase(Locale.ROOT);
        if (!PlanTypes.isValid(normalized)) {
            throw new BusinessException("计划类型只能是 DAY 或 MONTH");
        }
        return normalized;
    }

    private void validatePlanTarget(String planType, PlanSubmitRequest request) {
        if (PlanTypes.DAY.equals(planType) && request.getPlanDate() == null) {
            throw new BusinessException("日计划必须填写 planDate，格式 yyyy-MM-dd");
        }
        if (PlanTypes.MONTH.equals(planType)) {
            String planMonth = TextUtil.trimToNull(request.getPlanMonth());
            if (planMonth == null || !planMonth.matches("\\d{4}-\\d{2}")) {
                throw new BusinessException("月计划必须填写 planMonth，格式 yyyy-MM");
            }
        }
    }

    private PlanVO enrich(PlanVO vo) {
        vo.setEmployeeName(sysUserService.resolveRealName(vo.getEmployeeId()));
        vo.setApprovedByName(sysUserService.resolveRealName(vo.getApprovedBy()));
        return vo;
    }
}
