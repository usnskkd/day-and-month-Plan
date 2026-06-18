package com.example.plan.constant;
/** @author PLanxuli */
import java.util.Arrays;

public final class ResultStatuses {
    public static final String SUBMITTED = "SUBMITTED";
    public static final String ACCEPTED = "ACCEPTED";
    public static final String REJECTED = "REJECTED";

    private ResultStatuses() {
    }

    public static boolean isValid(String status) {
        return Arrays.asList(SUBMITTED, ACCEPTED, REJECTED).contains(status);
    }
}
