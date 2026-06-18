package com.example.plan.vo;
/** @author PLanxuli */
import com.example.plan.entity.PlanResult;

import java.time.LocalDateTime;

public class ResultVO {
    private Long id;
    private Long planId;
    private Long employeeId;
    private String employeeName;
    private String planTitle;
    private String planType;
    private String resultSummary;
    private String evidenceUrl;
    private String status;
    private String acceptanceComment;
    private Long acceptedBy;
    private String acceptedByName;
    private LocalDateTime acceptedTime;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public static ResultVO from(PlanResult result) {
        ResultVO vo = new ResultVO();
        vo.setId(result.getId());
        vo.setPlanId(result.getPlanId());
        vo.setEmployeeId(result.getEmployeeId());
        vo.setResultSummary(result.getResultSummary());
        vo.setEvidenceUrl(result.getEvidenceUrl());
        vo.setStatus(result.getStatus());
        vo.setAcceptanceComment(result.getAcceptanceComment());
        vo.setAcceptedBy(result.getAcceptedBy());
        vo.setAcceptedTime(result.getAcceptedTime());
        vo.setCreateTime(result.getCreateTime());
        vo.setUpdateTime(result.getUpdateTime());
        return vo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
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

    public String getPlanTitle() {
        return planTitle;
    }

    public void setPlanTitle(String planTitle) {
        this.planTitle = planTitle;
    }

    public String getPlanType() {
        return planType;
    }

    public void setPlanType(String planType) {
        this.planType = planType;
    }

    public String getResultSummary() {
        return resultSummary;
    }

    public void setResultSummary(String resultSummary) {
        this.resultSummary = resultSummary;
    }

    public String getEvidenceUrl() {
        return evidenceUrl;
    }

    public void setEvidenceUrl(String evidenceUrl) {
        this.evidenceUrl = evidenceUrl;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAcceptanceComment() {
        return acceptanceComment;
    }

    public void setAcceptanceComment(String acceptanceComment) {
        this.acceptanceComment = acceptanceComment;
    }

    public Long getAcceptedBy() {
        return acceptedBy;
    }

    public void setAcceptedBy(Long acceptedBy) {
        this.acceptedBy = acceptedBy;
    }

    public String getAcceptedByName() {
        return acceptedByName;
    }

    public void setAcceptedByName(String acceptedByName) {
        this.acceptedByName = acceptedByName;
    }

    public LocalDateTime getAcceptedTime() {
        return acceptedTime;
    }

    public void setAcceptedTime(LocalDateTime acceptedTime) {
        this.acceptedTime = acceptedTime;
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
