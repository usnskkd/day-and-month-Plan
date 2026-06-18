package com.example.plan.dto;
/** @author PLanxuli */
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class AcceptanceRequest {
    @NotNull
    private Boolean accepted;
    @Size(max = 500)
    private String comment;

    public Boolean getAccepted() {
        return accepted;
    }

    public void setAccepted(Boolean accepted) {
        this.accepted = accepted;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}
