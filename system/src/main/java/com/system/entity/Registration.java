package com.system.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "registration")
public class Registration {
    @Id
    @Column(name = "enroll_id", nullable = false)
    private String enrollId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")
    private Team team;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comp_id")
    private Competition comp;

    @Column(name = "enroll_time")
    private String enrollTime;

    @Column(name = "status")
    private String status;

    @ColumnDefault("0")
    @Column(name = "is_deleted")
    private Integer isDeleted;

    public Registration() {
    }

    public Registration(String enrollId, Team team, Competition comp, String enrollTime) {
        this.enrollId = enrollId;
        this.team = team;
        this.comp = comp;
        this.enrollTime = enrollTime;
        this.status = "WAIT";
        this.isDeleted = 0;
    }

    public String getEnrollId() {
        return enrollId;
    }

    public void setEnrollId(String enrollId) {
        this.enrollId = enrollId;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public Competition getComp() {
        return comp;
    }

    public void setComp(Competition comp) {
        this.comp = comp;
    }

    public String getEnrollTime() {
        return enrollTime;
    }

    public void setEnrollTime(String enrollTime) {
        this.enrollTime = enrollTime;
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
        return "Registration{" +
                "enrollId='" + enrollId + '\'' +
                ", team=" + team +
                ", comp=" + comp +
                ", enrollTime='" + enrollTime + '\'' +
                ", status='" + status + '\'' +
                ", isDeleted=" + isDeleted +
                '}';
    }
}