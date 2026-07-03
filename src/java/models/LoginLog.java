/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import enume.LoginResult;
import java.time.LocalDateTime;

/**
 *
 * @author HPC
 */
public class LoginLog {
    private long logId;
    private int userId;
    private LocalDateTime loginTime;
    private String ipAddress;
    private LoginResult result;
    private String description;

    public LoginLog() {
    }

    public LoginLog(int userId, String ipAddress, LoginResult result, String description) {
        this.userId = userId;
        this.ipAddress = ipAddress;
        this.result = result;
        this.description = description;
    }

    public long getLogId() {
        return logId;
    }

    public void setLogId(long logId) {
        this.logId = logId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public LocalDateTime getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(LocalDateTime loginTime) {
        this.loginTime = loginTime;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public LoginResult getResult() {
        return result;
    }

    public void setResult(LoginResult result) {
        this.result = result;
    }

    public void setResult(String result) {
        this.result = LoginResult.valueOf(result);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
