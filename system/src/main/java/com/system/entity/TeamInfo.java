package com.system.entity;

import java.util.List;

public class TeamInfo {
    private Team team;
    private List<TeamMember> members;

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public List<TeamMember> getMembers() {
        return members;
    }

    public void setMembers(List<TeamMember> members) {
        this.members = members;
    }

    @Override
    public String toString() {
        return "TeamInfo{" +
                "team=" + team +
                ", members=" + members +
                '}';
    }
}
