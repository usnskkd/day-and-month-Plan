package com.example.plan.service.impl;
/** @author PLanxuli */
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.plan.common.BusinessException;
import com.example.plan.constant.PlanStatuses;
import com.example.plan.constant.ResultStatuses;
import com.example.plan.constant.Roles;
import com.example.plan.dto.AcceptanceRequest;
import com.example.plan.dto.ResultSubmitRequest;
import com.example.plan.entity.PlanResult;
import com.example.plan.entity.WorkPlan;
import com.example.plan.mapper.PlanResultMapper;
import com.example.plan.service.PlanResultService;
import com.example.plan.service.SysUserService;
import com.example.plan.service.WorkPlanService;
import com.example.plan.utils.AuthUser;
import com.example.plan.utils.TextUtil;
import com.example.plan.vo.ResultVO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class PlanResultServiceImpl extends ServiceImpl<PlanResultMapper, PlanResult> implements PlanResultService {
    private final WorkPlanService workPlanService;
    private final SysUserService sysUserService;

    public PlanResultServiceImpl(WorkPlanService workPlanService, SysUserService sysUserService) {
        this.workPlanService = workPlanService;
        this.sysUserService = sysUserService;
    }

    @Override
    public ResultVO submitResult(ResultSubmitRequest request, AuthUser employee) {
        WorkPlan plan = requirePlan(request.getPlanId());
        if (!plan.getEmployeeId().equals(employee.getUserId())) {
            throw new BusinessException(403, "只能提交自己的计划成果");
        }
        if (!PlanStatuses.APPROVED.equals(plan.getStatus())) {
            throw new BusinessException("只有已通过审批的计划可以提交成果");
        }

        PlanResult result = getOne(Wrappers.<PlanResult>lambdaQuery()
                .eq(PlanResult::getPlanId, request.getPlanId()), false);
        if (result != null && ResultStatuses.SUBMITTED.equals(result.getStatus())) {
            throw new BusinessException("成果已提交，等待领导验收");
        }
        if (result != null && ResultStatuses.ACCEPTED.equals(result.getStatus())) {
            throw new BusinessException("成果已验收通过，不能重复提交");
        }
        if (result == null) {
            result = new PlanResult();
            result.setPlanId(request.getPlanId());
            result.setEmployeeId(employee.getUserId());
        }
        result.setResultSummary(TextUtil.trimToNull(request.getResultSummary()));
        result.setEvidenceUrl(TextUtil.trimToNull(request.getEvidenceUrl()));
        result.setStatus(ResultStatuses.SUBMITTED);
        result.setAcceptanceComment(null);
        result.setAcceptedBy(null);
        result.setAcceptedTime(null);
        if (result.getId() == null) {
            save(result);
        } else {
            updateById(result);
        }
        return enrich(ResultVO.from(result));
    }

    @Override
    public ResultVO getResultDetail(Long resultId, AuthUser currentUser) {
        PlanResult result = requireResult(resultId);
        if (Roles.EMPLOYEE.equals(currentUser.getRole()) && !result.getEmployeeId().equals(currentUser.getUserId())) {
            throw new BusinessException(403, "只能查看自己的成果");
        }
        return enrich(ResultVO.from(result));
    }

    @Override
    public List<ResultVO> listMyResults(AuthUser employee, String status) {
        LambdaQueryWrapper<PlanResult> wrapper = Wrappers.<PlanResult>lambdaQuery()
                .eq(PlanResult::getEmployeeId, employee.getUserId());
        applyStatusFilter(wrapper, status);
        wrapper.orderByDesc(PlanResult::getCreateTime);
        return list(wrapper).stream()
                .map(ResultVO::from)
                .map(this::enrich)
                .collect(Collectors.toList());
    }

    @Override
    public List<ResultVO> listResultsForLeader(String status) {
        LambdaQueryWrapper<PlanResult> wrapper = Wrappers.lambdaQuery();
        applyStatusFilter(wrapper, status);
        wrapper.orderByDesc(PlanResult::getCreateTime);
        return list(wrapper).stream()
                .map(ResultVO::from)
                .map(this::enrich)
                .collect(Collectors.toList());
    }

    @Override
    public ResultVO acceptResult(Long resultId, AcceptanceRequest request, AuthUser leader) {
        PlanResult result = requireResult(resultId);
        if (!ResultStatuses.SUBMITTED.equals(result.getStatus())) {
            throw new BusinessException("只有待验收成果可以验收");
        }
        result.setStatus(Boolean.TRUE.equals(request.getAccepted()) ? ResultStatuses.ACCEPTED : ResultStatuses.REJECTED);
        result.setAcceptanceComment(TextUtil.trimToNull(request.getComment()));
        result.setAcceptedBy(leader.getUserId());
        result.setAcceptedTime(LocalDateTime.now());
        updateById(result);
        return enrich(ResultVO.from(result));
    }

    private WorkPlan requirePlan(Long planId) {
        WorkPlan plan = workPlanService.getById(planId);
        if (plan == null) {
            throw new BusinessException("计划不存在");
        }
        return plan;
    }

    private PlanResult requireResult(Long resultId) {
        PlanResult result = getById(resultId);
        if (result == null) {
            throw new BusinessException("成果不存在");
        }
        return result;
    }

    private void applyStatusFilter(LambdaQueryWrapper<PlanResult> wrapper, String status) {
        if (!StringUtils.hasText(status)) {
            return;
        }
        String normalizedStatus = status.trim().toUpperCase(Locale.ROOT);
        if (!ResultStatuses.isValid(normalizedStatus)) {
            throw new BusinessException("成果状态不正确");
        }
        wrapper.eq(PlanResult::getStatus, normalizedStatus);
    }

    private ResultVO enrich(ResultVO vo) {
        WorkPlan plan = workPlanService.getById(vo.getPlanId());
        if (plan != null) {
            vo.setPlanTitle(plan.getTitle());
            vo.setPlanType(plan.getPlanType());
        }
        vo.setEmployeeName(sysUserService.resolveRealName(vo.getEmployeeId()));
        vo.setAcceptedByName(sysUserService.resolveRealName(vo.getAcceptedBy()));
        return vo;
    }
}
