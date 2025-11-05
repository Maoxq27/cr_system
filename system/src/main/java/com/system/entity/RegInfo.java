package com.system.entity;

public class RegInfo {
    private String regId;
    private String status;
    private String compName;
    private String teamName;
    private String thName;
    private String captainName;
    private String member1Name;
    private String member2Name;
    private String member3Name;
    private String registrationDate;

    public String getRegId() {
        return regId;
    }

    public void setRegId(String regId) {
        this.regId = regId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCompName() {
        return compName;
    }

    public void setCompName(String compName) {
        this.compName = compName;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getThName() {
        return thName;
    }

    public void setThName(String thName) {
        this.thName = thName;
    }

    public String getCaptainName() {
        return captainName;
    }

    public void setCaptainName(String captainName) {
        this.captainName = captainName;
    }

    public String getMember1Name() {
        return member1Name;
    }

    public void setMember1Name(String member1Name) {
        this.member1Name = member1Name;
    }

    public String getMember2Name() {
        return member2Name;
    }

    public void setMember2Name(String member2Name) {
        this.member2Name = member2Name;
    }

    public String getMember3Name() {
        return member3Name;
    }

    public void setMember3Name(String member3Name) {
        this.member3Name = member3Name;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
    }

    @Override
    public String toString() {
        return "RegInfo{" +
                "regId='" + regId + '\'' +
                ", status='" + status + '\'' +
                ", compName='" + compName + '\'' +
                ", teamName='" + teamName + '\'' +
                ", thName='" + thName + '\'' +
                ", captainName='" + captainName + '\'' +
                ", member1Name='" + member1Name + '\'' +
                ", member2Name='" + member2Name + '\'' +
                ", member3Name='" + member3Name + '\'' +
                ", registrationDate='" + registrationDate + '\'' +
                '}';
    }
}
