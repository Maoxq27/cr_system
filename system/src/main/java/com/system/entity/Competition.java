package com.system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "competition")
public class Competition {
    @Id
    @Column(name = "comp_id", nullable = false)
    private String compId;

    @Column(name = "name")
    private String name;

    @Column(name = "organizer")
    private String organizer;

    @Column(name = "location")
    private String location;

    @Column(name = "description")
    private String description;

    @Column(name = "max_teams")
    private Integer maxTeams;

    @Column(name = "start_time")
    private String startTime;

    @Column(name = "end_time")
    private String endTime;

    @Column(name = "registration_start")
    private String registrationStartTime;

    @Column(name = "registration_deadline")
    private String registrationDeadline;

    @Column(name = "status")
    private String status;

    @ColumnDefault("0")
    @Column(name = "is_deleted", nullable = false)
    private Integer isDeleted;

    public Competition() {
    }

    public Competition(String compId, String name, String organizer, String location, String description, Integer maxTeams, String startTime, String endTime, String registrationStartTime, String registrationDeadline, String status, Integer isDeleted) {
        this.compId = compId;
        this.name = name;
        this.organizer = organizer;
        this.location = location;
        this.description = description;
        this.maxTeams = maxTeams;
        this.startTime = startTime;
        this.endTime = endTime;
        this.registrationStartTime = registrationStartTime;
        this.registrationDeadline = registrationDeadline;
        this.status = status;
        this.isDeleted = isDeleted;
    }

    public String getCompId() {
        return compId;
    }

    public void setCompId(String compId) {
        this.compId = compId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOrganizer() {
        return organizer;
    }

    public void setOrganizer(String organizer) {
        this.organizer = organizer;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getMaxTeams() {
        return maxTeams;
    }

    public void setMaxTeams(Integer maxTeams) {
        this.maxTeams = maxTeams;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getRegistrationStartTime() {
        return registrationStartTime;
    }

    public void setRegistrationStartTime(String registrationStartTime) {
        this.registrationStartTime = registrationStartTime;
    }

    public String getRegistrationDeadline() {
        return registrationDeadline;
    }

    public void setRegistrationDeadline(String registrationDeadline) {
        this.registrationDeadline = registrationDeadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Integer isDeleted) {
        this.isDeleted = isDeleted;
    }

    @Override
    public String toString() {
        return "Competition{" +
                "compId='" + compId + '\'' +
                ", name='" + name + '\'' +
                ", organizer='" + organizer + '\'' +
                ", location='" + location + '\'' +
                ", description='" + description + '\'' +
                ", maxTeams=" + maxTeams +
                ", startTime='" + startTime + '\'' +
                ", endTime='" + endTime + '\'' +
                ", registrationStartTime='" + registrationStartTime + '\'' +
                ", registrationDeadline='" + registrationDeadline + '\'' +
                ", status='" + status + '\'' +
                ", isDeleted=" + isDeleted +
                '}';
    }
}