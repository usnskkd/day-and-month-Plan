package com.example.plan.dto;
/** @author PLanxuli */
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class ApprovalRequest {
    @NotNull
    private Boolean approved;
    @Size(max = 500)
    private String comment;

    public Boolean getApproved() {
        return approved;
    }

    public void setApproved(Boolean approved) {
        this.approved = approved;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
