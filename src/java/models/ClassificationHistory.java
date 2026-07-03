/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import enume.SecurityStatus;
import enume.UAVType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 *
 * @author HPC
 */
public class ClassificationHistory {

    private long classificationId;
    private int uavId;
    private UAVType uavType;
    private SecurityStatus securityStatus;
    private BigDecimal confidenceScore;
    private String classificationReason;
    private LocalDateTime classifiedAt;
    private LocalDateTime createdAt;

    // joined
    private UAV uav;

    public ClassificationHistory() {
    }

    public ClassificationHistory(int uavId, UAVType uavType,
            SecurityStatus securityStatus,
            BigDecimal confidenceScore, String reason) {
        this.uavId = uavId;
        this.uavType = uavType;
        this.securityStatus = securityStatus;
        this.confidenceScore = confidenceScore;
        this.classificationReason = reason;
        this.classifiedAt = LocalDateTime.now();
    }

    // ── Getters & Setters ────────────────────────────────────────────────────
    public long getClassificationId() {
        return classificationId;
    }

    public void setClassificationId(long classificationId) {
        this.classificationId = classificationId;
    }

    public int getUavId() {
        return uavId;
    }

    public void setUavId(int uavId) {
        this.uavId = uavId;
    }

    public UAVType getUavType() {
        return uavType;
    }

    public void setUavType(UAVType uavType) {
        this.uavType = uavType;
    }

    public void setUavType(String uavType) {
        this.uavType = UAVType.valueOf(uavType);
    }

    public SecurityStatus getSecurityStatus() {
        return securityStatus;
    }

    public void setSecurityStatus(SecurityStatus securityStatus) {
        this.securityStatus = securityStatus;
    }

    public void setSecurityStatus(String securityStatus) {
        this.securityStatus = SecurityStatus.valueOf(securityStatus);
    }

    public BigDecimal getConfidenceScore() {
        return confidenceScore;
    }

    public void setConfidenceScore(BigDecimal confidenceScore) {
        this.confidenceScore = confidenceScore;
    }

    public String getClassificationReason() {
        return classificationReason;
    }

    public void setClassificationReason(String classificationReason) {
        this.classificationReason = classificationReason;
    }

    public LocalDateTime getClassifiedAt() {
        return classifiedAt;
    }

    public void setClassifiedAt(LocalDateTime classifiedAt) {
        this.classifiedAt = classifiedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public UAV getUav() {
        return uav;
    }

    public void setUav(UAV uav) {
        this.uav = uav;
    }
}
