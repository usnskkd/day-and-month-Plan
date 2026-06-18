package com.example.plan.dto;
/** @author PLanxuli */
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class UserCreateRequest {
    @NotBlank
    @Size(max = 64)
    private String username;
    @NotBlank
    @Size(min = 6, max = 32)
    private String password;
    @NotBlank
    @Size(max = 64)
    private String realName;
    @NotBlank
    private String role;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
