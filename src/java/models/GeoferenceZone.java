/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDateTime;

/**
 *
 * @author HPC
 */
public class GeoferenceZone {

    public enum ZoneType {
        NO_FLY_ZONE, RESTRICTED_ZONE, MONITORING_ZONE, SAFE_CORRIDOR
    }

    private int zoneId;
    private String zoneCode;
    private String zoneName;
    private ZoneType zoneType;
    private String description;
    private String polygonData;
    private boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public GeoferenceZone() {
    }

    public GeoferenceZone(String zoneCode, String zoneName, ZoneType zoneType, String polygonData) {
        this.zoneCode = zoneCode;
        this.zoneName = zoneName;
        this.zoneType = zoneType;
        this.polygonData = polygonData;
        this.isActive = true;
    }

    // ── Getters & Setters ────────────────────────────────────────────────────
    public int getZoneId() {
        return zoneId;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public String getZoneCode() {
        return zoneCode;
    }

    public void setZoneCode(String zoneCode) {
        this.zoneCode = zoneCode;
    }

    public String getZoneName() {
        return zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public ZoneType getZoneType() {
        return zoneType;
    }

    public void setZoneType(ZoneType zoneType) {
        this.zoneType = zoneType;
    }

    public void setZoneType(String zoneType) {
        this.zoneType = ZoneType.valueOf(zoneType);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPolygonData() {
        return polygonData;
    }

    public void setPolygonData(String polygonData) {
        this.polygonData = polygonData;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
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

    public String getLeafletColor() {
        if (zoneType == null) {
            return "#888888";
        }
        switch (zoneType) {
            case NO_FLY_ZONE:
                return "#E24B4A";
            case RESTRICTED_ZONE:
                return "#F5A623";  
            case MONITORING_ZONE:
                return "#F5D623";  
            case SAFE_CORRIDOR:
                return "#4CAF50";  
            default:
                return "#888888";
        }
    }
}
