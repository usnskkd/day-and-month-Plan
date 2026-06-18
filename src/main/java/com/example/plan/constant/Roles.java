package com.example.plan.constant;
/** @author PLanxuli */
import java.util.Arrays;

public final class Roles {
    public static final String EMPLOYEE = "EMPLOYEE";
    public static final String LEADER = "LEADER";

    private Roles() {
    }

    public static boolean isValid(String role) {
        return Arrays.asList(EMPLOYEE, LEADER).contains(role);
    }
}
