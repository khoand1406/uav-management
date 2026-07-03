/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import enume.ConnectionStatus;
import enume.SecurityStatus;
import enume.UAVType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 *
 * @author HPC
 */
public class UAV {

    private int uavId;
    private String uavCode;
    private Integer modelId;
    private Integer ownerId;
    private String serialNumber;
    private UAVType uavType;
    private SecurityStatus securityStatus;
    private BigDecimal currentConfidence;
    private ConnectionStatus connectionStatus;
    private String registrationNumber;
    private LocalDateTime registeredAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private UAVModel model;
    private Owner owner;

    public UAV() {
    }
    
    public UAV(String uavCode) {
        this.uavCode           = uavCode;
        this.uavType           = UAVType.UNKNOWN;
        this.securityStatus    = SecurityStatus.UNKNOWN;
        this.connectionStatus  = ConnectionStatus.ONLINE;
        this.currentConfidence = BigDecimal.ZERO;
    }

    public UAV(int uavId, String uavCode, Integer modelId, Integer ownerId, 
            String serialNumber, UAVType uavType, SecurityStatus securityStatus, 
            BigDecimal currentConfidence, ConnectionStatus connectionStatus, 
            String registrationNumber, LocalDateTime registeredAt, LocalDateTime createdAt, 
            LocalDateTime updatedAt, UAVModel model, Owner owner) {
        this.uavId = uavId;
        this.uavCode = uavCode;
        this.modelId = modelId;
        this.ownerId = ownerId;
        this.serialNumber = serialNumber;
        this.uavType = uavType;
        this.securityStatus = securityStatus;
        this.currentConfidence = currentConfidence;
        this.connectionStatus = connectionStatus;
        this.registrationNumber = registrationNumber;
        this.registeredAt = registeredAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.model = model;
        this.owner = owner;
    }
    
    

    public int getUavId() {
        return uavId;
    }

    public void setUavId(int uavId) {
        this.uavId = uavId;
    }

    public String getUavCode() {
        return uavCode;
    }

    public void setUavCode(String uavCode) {
        this.uavCode = uavCode;
    }

    public Integer getModelId() {
        return modelId;
    }

    public void setModelId(Integer modelId) {
        this.modelId = modelId;
    }

    public Integer getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(Integer ownerId) {
        this.ownerId = ownerId;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public UAVType getUavType() {
        return uavType;
    }

    public void setUavType(String uavType) {
        this.uavType = UAVType.valueOf(uavType);
    }

    public SecurityStatus getSecurityStatus() {
        return securityStatus;
    }

    public void setSecurityStatus(String securityStatus) {
        this.securityStatus = SecurityStatus.valueOf(securityStatus);
    }

    public BigDecimal getCurrentConfidence() {
        return currentConfidence;
    }

    public void setCurrentConfidence(BigDecimal currentConfidence) {
        this.currentConfidence = currentConfidence;
    }

    public ConnectionStatus getConnectionStatus() {
        return connectionStatus;
    }

    public void setConnectionStatus(String connectionStatus) {
        this.connectionStatus = ConnectionStatus.valueOf(connectionStatus);
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public LocalDateTime getRegisteredAt() {
        return registeredAt;
    }

    public void setRegisteredAt(LocalDateTime registeredAt) {
        this.registeredAt = registeredAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public UAVModel getModel() {
        return model;
    }

    public void setModel(UAVModel model) {
        this.model = model;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }
    public boolean isThreat() {
        return SecurityStatus.THREAT.equals(this.securityStatus);
    }
 
    public boolean isAuthorized() {
        return SecurityStatus.AUTHORIZED.equals(this.securityStatus);
    }
 
    public boolean isOnline() {
        return ConnectionStatus.ONLINE.equals(this.connectionStatus);
    }
      public String getStatusCssClass() {
        if (securityStatus == null) return "badge-unknown";
        return switch (securityStatus) {
            case AUTHORIZED -> "badge-auth";
            case THREAT -> "badge-threat";
            default -> "badge-unknown";
        };
    }
}
