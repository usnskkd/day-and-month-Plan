package com.example.plan.constant;
/** @author PLanxuli */
import java.util.Arrays;

public final class PlanTypes {
    public static final String DAY = "DAY";
    public static final String MONTH = "MONTH";

    private PlanTypes() {
    }

    public static boolean isValid(String planType) {
        return Arrays.asList(DAY, MONTH).contains(planType);
    }
}
