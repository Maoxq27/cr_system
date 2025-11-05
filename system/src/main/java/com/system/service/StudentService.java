package com.system.service;

import com.system.entity.*;
import com.system.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.lang.module.FindException;
import java.net.SocketTimeoutException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;
    private final CompetitionRepository competitionRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final TeamRepository teamRepository;
    private final RegistrationRepository registrationRepository;

    public StudentService(StudentRepository studentRepository, UserRepository userRepository,
                          CompetitionRepository competitionRepository, TeamMemberRepository teamMemberRepository,
                          TeamRepository teamRepository, RegistrationRepository registrationRepository) {
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
        this.competitionRepository = competitionRepository;
        this.teamMemberRepository = teamMemberRepository;
        this.teamRepository = teamRepository;
        this.registrationRepository = registrationRepository;

    }
    // 根据用户id查询学生姓名
    public String findNameByUserId(String userId) {
        Optional<Student> student = studentRepository.findById(userId);
        return student.map(Student::getName).orElse(null);
    }

    // 根据用户id查询学生信息
    public Student findStudentByUserId(String userId) {
        Optional<Student> student = studentRepository.findById(userId);
        return student.orElse(null);
    }

    // 更新学生信息
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public String updateInfo(String userId, String name, String stuId, String email, String phone, String major, String grade){
        try {
            Optional<Student> studentOpt = studentRepository.findStudentByUserId(userId);
            if (studentOpt.isPresent()) {
                Student student = studentOpt.get();
                student.setName(name);
                student.setStuId(stuId);
                student.setPhone(phone);
                student.setMajor(major);
                student.setGrade(grade);
                studentRepository.save(student);
            }

            Optional<User> userOpt = userRepository.findById(userId);
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                user.setEmail(email);
                userRepository.save(user);
            }

            return "success";
        } catch (Exception e){
            return "error" + e.getMessage();
        }

    }

    // 查询近期比赛信息（对比当前时间，获取可参加的比赛）
    public List<CompInfo> findRecentCompInfo() {
        List<Competition> Comps = competitionRepository.findAllComp();
        List<CompInfo> compInfoList = new ArrayList<>();
        for (Competition comp : Comps) {
            CompInfo compInfo = new CompInfo();

            String deadline = comp.getRegistrationDeadline();
            String startTime = comp.getStartTime();
            String regStartTime = comp.getRegistrationStartTime();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

            LocalDateTime deadlineTime = LocalDateTime.parse(deadline, formatter);
            LocalDateTime regStartTimeDate = LocalDateTime.parse(regStartTime, formatter);
            LocalDateTime startTIme = LocalDateTime.parse(startTime, formatter);

            LocalDateTime now = LocalDateTime.now();

            compInfo.setCompId(comp.getCompId());
            compInfo.setCompName(comp.getName());
            compInfo.setDescription(comp.getDescription());
            compInfo.setStartDate(regStartTime);
            compInfo.setDeadline(deadline);
            compInfo.setStartTime(comp.getStartTime());
            compInfo.setEndTime(comp.getEndTime());

            if (now.isBefore(regStartTimeDate)){
                compInfo.setStatus("NS");
            }else if (now.isAfter(regStartTimeDate) && now.isBefore(deadlineTime)){
                compInfo.setStatus("R");
            } else if (now.isAfter(deadlineTime) && now.isBefore(startTIme)) {
                compInfo.setStatus("IP");
            }else {
                compInfo.setStatus("F");
            }

            compInfoList.add(compInfo);
        }
        return compInfoList;
    }

    // 根据学生id查询学生的队伍
    public List<TeamMember> findTeam(String userId) {
        Optional<Student> student = studentRepository.findById(userId);
        List<TeamMember> teamMembers = new ArrayList<>();
        if (student.isPresent()) {
            Student stu = student.get();
            List<TeamMember> teamMember = teamMemberRepository.findTMByUserId(stu.getUserId());
            if (!teamMember.isEmpty()) {
                teamMembers.addAll(teamMember);
            }
        }
        return teamMembers;
    }

    // 查询除用户以外的团队里的其他成员
    public List<TeamInfo> findOther(String userId){
        List<String> teamIds = teamMemberRepository.findTeamIdByUserId(userId);
        List<Team> teams = teamRepository.findByTeamIds(teamIds);

        List<TeamInfo> teamInfoList = new ArrayList<>();

        for (Team team : teams){
            List<TeamMember> otherMembers = teamMemberRepository.findOtherTMByTeamIdAndUserId(team.getTeamId());

            TeamInfo teamInfo = new TeamInfo();
            teamInfo.setTeam(team);
            teamInfo.setMembers(otherMembers);
            teamInfoList.add(teamInfo);
        }
        return teamInfoList;
    }

    // 获取所有审核通过的比赛
    public List<Competition> findAllPassComp() {
        return competitionRepository.findPassComp();
    }

    // 获取报名信息
    public List<RegInfo> findRegInfo(String userId) {
        List<String> teamIds = teamMemberRepository.findTeamIdByUserId(userId);
        List<Registration> regList = registrationRepository.findRegByTeamIds(teamIds);

        List<RegInfo> regInfoList = new ArrayList<>();

        for (Registration reg : regList){
            RegInfo regInfo = new RegInfo();

            regInfo.setRegId(reg.getEnrollId());
            regInfo.setStatus(reg.getStatus());
            regInfo.setCompName(reg.getComp().getName());
            regInfo.setTeamName(reg.getTeam().getName());
            regInfo.setThName(reg.getTeam().getTh().getName());
            regInfo.setRegistrationDate(reg.getEnrollTime());
            List<TeamMember> tms = teamMemberRepository.findTMByTeamId(reg.getTeam().getTeamId());
            for (TeamMember t : tms){
                switch (t.getTmRole()){
                    case "CAPTAIN":
                        regInfo.setCaptainName(t.getStudent().getName());
                        break;
                    case "MEMBER1":
                        regInfo.setMember1Name(t.getStudent().getName());
                        break;
                    case "MEMBER2":
                        regInfo.setMember2Name(t.getStudent().getName());
                        break;
                    default:
                        regInfo.setMember3Name(t.getStudent().getName());
                        break;
                }
            }
            regInfoList.add(regInfo);

        }
        return regInfoList;
    }
}
