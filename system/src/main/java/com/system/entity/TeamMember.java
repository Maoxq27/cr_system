package com.system.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "team_member")
public class TeamMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "user_id", nullable = false)
    private Student student;

    @Column(name = "tm_role")
    private String tmRole;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "team_id")
    private Team team;

    @Column(name = "join_time")
    private String joinTime;

    @ColumnDefault("0")
    @Column(name = "is_deleted")
    private Integer isDeleted;

    public TeamMember() {

    }

    public TeamMember(Student student, String tmRole, Team team, String joinTime) {
        this.student = student;
        this.tmRole = tmRole;
        this.team = team;
        this.joinTime = joinTime;
        this.isDeleted = 0;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public String getTmRole() {
        return tmRole;
    }

    public void setTmRole(String tmRole) {
        this.tmRole = tmRole;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public String getJoinTime() {
        return joinTime;
    }

    public void setJoinTime(String joinTime) {
        this.joinTime = joinTime;
    }

    public Integer getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Integer isDeleted) {
        this.isDeleted = isDeleted;
    }

    @Override
    public String toString() {
        return "TeamMember{" +
                "id=" + id +
                ", student=" + student +
                ", tmRole='" + tmRole + '\'' +
                ", team=" + team +
                ", joinTime='" + joinTime + '\'' +
                ", isDeleted=" + isDeleted +
                '}';
    }
}