package com.example.plan.vo;
/** @author PLanxuli */
import com.example.plan.entity.WorkPlan;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class PlanVO {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private String planType;
    private String title;
    private String content;
    private LocalDate planDate;
    private String planMonth;
    private String status;
    private String approvalComment;
    private Long approvedBy;
    private String approvedByName;
    private LocalDateTime approvedTime;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public static PlanVO from(WorkPlan plan) {
        PlanVO vo = new PlanVO();
        vo.setId(plan.getId());
        vo.setEmployeeId(plan.getEmployeeId());
        vo.setPlanType(plan.getPlanType());
        vo.setTitle(plan.getTitle());
        vo.setContent(plan.getContent());
        vo.setPlanDate(plan.getPlanDate());
        vo.setPlanMonth(plan.getPlanMonth());
        vo.setStatus(plan.getStatus());
        vo.setApprovalComment(plan.getApprovalComment());
        vo.setApprovedBy(plan.getApprovedBy());
        vo.setApprovedTime(plan.getApprovedTime());
        vo.setCreateTime(plan.getCreateTime());
        vo.setUpdateTime(plan.getUpdateTime());
        return vo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getPlanType() {
        return planType;
    }

    public void setPlanType(String planType) {
        this.planType = planType;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDate getPlanDate() {
        return planDate;
    }

    public void setPlanDate(LocalDate planDate) {
        this.planDate = planDate;
    }

    public String getPlanMonth() {
        return planMonth;
    }

    public void setPlanMonth(String planMonth) {
        this.planMonth = planMonth;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getApprovalComment() {
        return approvalComment;
    }

    public void setApprovalComment(String approvalComment) {
        this.approvalComment = approvalComment;
    }

    public Long getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(Long approvedBy) {
        this.approvedBy = approvedBy;
    }

    public String getApprovedByName() {
        return approvedByName;
    }

    public void setApprovedByName(String approvedByName) {
        this.approvedByName = approvedByName;
    }

    public LocalDateTime getApprovedTime() {
        return approvedTime;
    }

    public void setApprovedTime(LocalDateTime approvedTime) {
        this.approvedTime = approvedTime;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}
