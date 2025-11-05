package com.system.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;

@Entity
@Table(name = "team")
public class Team {
    @Id
    @Column(name = "team_id", nullable = false)
    private String teamId;

    @Column(name = "name")
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "th_id")
    private Teacher th;

    @Column(name = "created_time")
    private String createdTime;

    @ColumnDefault("0")
    @Column(name = "is_deleted")
    private Integer isDeleted;

    public Team() {
    }

    public Team(String teamId, String name, Teacher th, String createdTime) {
        this.teamId = teamId;
        this.name = name;
        this.th = th;
        this.createdTime = createdTime;
        this.isDeleted = 0;
    }

    public Team(String teamId, String teamName, String teacherId, String string, int i) {
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Teacher getTh() {
        return th;
    }

    public void setTh(Teacher th) {
        this.th = th;
    }

    public String getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(String createdTime) {
        this.createdTime = createdTime;
    }

    public Integer getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Integer isDeleted) {
        this.isDeleted = isDeleted;
    }

    @Override
    public String toString() {
        return "Team{" +
                "teamId='" + teamId + '\'' +
                ", name='" + name + '\'' +
                ", th=" + th +
                ", createdTime='" + createdTime + '\'' +
                ", isDeleted=" + isDeleted +
                '}';
    }
}