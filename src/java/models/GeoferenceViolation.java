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
public class GeoferenceViolation {

    public enum ViolationLevel {
        WARNING, CRITICAL
    }

    private long violationId;
    private int uavId;              
    private int zoneId;            
    private long trackPointId;      
    private ViolationLevel violationLevel;
    private String description; 
    private LocalDateTime detectedAt;

    // joined
    private UAV uav;
    private GeoferenceZone zone;
    private TrackingPoint trackPoint;

    public GeoferenceViolation() {
    }

    public GeoferenceViolation(int uavId, int zoneId, long trackPointId,
            ViolationLevel level, String description) {
        this.uavId = uavId;
        this.zoneId = zoneId;
        this.trackPointId = trackPointId;
        this.violationLevel = level;
        this.description = description;
        this.detectedAt = LocalDateTime.now();
    }

    public long getViolationId() {
        return violationId;
    }

    public void setViolationId(long violationId) {
        this.violationId = violationId;
    }

    public int getUavId() {
        return uavId;
    }

    public void setUavId(int uavId) {
        this.uavId = uavId;
    }

    public int getZoneId() {
        return zoneId;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public long getTrackPointId() {
        return trackPointId;
    }

    public void setTrackPointId(long trackPointId) {
        this.trackPointId = trackPointId;
    }

    public ViolationLevel getViolationLevel() {
        return violationLevel;
    }

    public void setViolationLevel(ViolationLevel violationLevel) {
        this.violationLevel = violationLevel;
    }

    public void setViolationLevel(String violationLevel) {
        this.violationLevel = ViolationLevel.valueOf(violationLevel);
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDetectedAt() {
        return detectedAt;
    }

    public void setDetectedAt(LocalDateTime detectedAt) {
        this.detectedAt = detectedAt;
    }

    public UAV getUav() {
        return uav;
    }

    public void setUav(UAV uav) {
        this.uav = uav;
    }

    public GeoferenceZone getZone() {
        return zone;
    }

    public void setZone(GeoferenceZone zone) {
        this.zone = zone;
    }

    public TrackingPoint getTrackPoint() {
        return trackPoint;
    }

    public void setTrackPoint(TrackingPoint trackPoint) {
        this.trackPoint = trackPoint;
    }
}
