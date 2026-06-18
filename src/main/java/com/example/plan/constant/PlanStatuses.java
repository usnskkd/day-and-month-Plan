package com.example.plan.constant;
/** @author PLanxuli */
import java.util.Arrays;

public final class PlanStatuses {
    public static final String SUBMITTED = "SUBMITTED";
    public static final String APPROVED = "APPROVED";
    public static final String REJECTED = "REJECTED";

    private PlanStatuses() {
    }

    public static boolean isValid(String status) {
        return Arrays.asList(SUBMITTED, APPROVED, REJECTED).contains(status);
    }
}
