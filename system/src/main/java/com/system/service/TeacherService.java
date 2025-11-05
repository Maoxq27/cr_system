package com.system.service;

import com.system.entity.*;
import com.system.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.lang.module.FindException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final CompetitionRepository competitionRepository;
    private final TeamRepository teamRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final RegistrationRepository registrationRepository;
    private final PasswordEncoder passwordEncoder;

    public TeacherService(TeacherRepository teacherRepository, UserRepository userRepository, StudentRepository studentRepository,
                          CompetitionRepository competitionRepository, TeamRepository teamRepository,
                          TeamMemberRepository teamMemberRepository, RegistrationRepository registrationRepository,
                          PasswordEncoder passwordEncoder) {
        this.teacherRepository = teacherRepository;
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
        this.competitionRepository = competitionRepository;
        this.teamRepository = teamRepository;
        this.teamMemberRepository = teamMemberRepository;
        this.registrationRepository = registrationRepository;
        this.passwordEncoder = passwordEncoder;
    }


    // 根据userId查询教师信息
    public Teacher findTeacherByUserId(String userId) {
        Optional<Teacher> teacher = teacherRepository.findByUserId(userId);
        return teacher.orElse(null);
    }

    // 更新教师信息
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public String updateInfo(String userId, String name, String thId, String email, String phone, String department ){
        try {
            Optional<Teacher> OptTeacher = teacherRepository.findByUserId(userId);
            if (OptTeacher.isPresent()) {
                Teacher teacher = OptTeacher.get();
                teacher.setName(name);
                teacher.setThId(thId);
                teacher.setPhone(phone);
                teacher.setDepartment(department);
                teacherRepository.save(teacher);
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

    // 获取学生数量
    public Long StudentCount() {
        return userRepository.countStudent();
    }

    // 获取指导的队伍数量
    public Long TeamCount(String userId) {
        return  teamRepository.TeamCount(userId);
    }

    // 获取指导的所有队伍
    public List<TeamInfo> findTeamByTeacherId(String userId) {
        List<String> teamIds = teamMemberRepository.findTeamIdByThUserId(userId);
        List<Team> teams = teamRepository.findByTeamIds(teamIds);

        List<TeamInfo> teamInfos = new ArrayList<>();

        for (Team team : teams){
            List<TeamMember> members = teamMemberRepository.findTMByTeamId(team.getTeamId());

            TeamInfo teamInfo = new TeamInfo();
            teamInfo.setTeam(team);
            teamInfo.setMembers(members);

            teamInfos.add(teamInfo);
        }
        return teamInfos;

    }

    // 报名信息整合
    public List<RegInfo> findReg(String userId){
        List<String> teamIds = teamMemberRepository.findTeamIdByThUserId(userId);
        List<Registration> regList = registrationRepository.findRegByTeamIds(teamIds);

        List<RegInfo> InfoList = new ArrayList<>();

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
            InfoList.add(regInfo);
        }

        return InfoList;

    }

    // 学生列表
    public List<Student> findStudentList() {
        return studentRepository.findAllStudents();
    }

    // 构建新的学生用户id
    public String buildStudentUserId(){
        String userId;
        do {
            userId = buildRandomNum(4);
        }while (userRepository.existsById(userId));
        return userId;
    }
    // 生成随机4位数字
    public String buildRandomNum(int length){
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    // 更新学生信息
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void updateStudentInfo(String userId, String name, String stuId, String email, String phone, String major, String grade ){
        studentRepository.updateStudentInfo(userId, name, stuId, phone,major, grade);
        userRepository.updateEmail(userId, email);
    }

    // 增加学生
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void addStudent(String userId, String name, String stuId,
                           String email, String phone, String major,
                           String grade, String registerTime ){

        userRepository.addUser(userId, passwordEncoder.encode(email), email, "STUDENT", registerTime);
        studentRepository.addStudentInfo(userId, name, stuId, phone, grade, major);
    }

    // 时间格式化
    public String formatTime(String time){
        LocalDateTime dateTime = LocalDateTime.parse(time);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        return dateTime.format(formatter);
    }

    // 删除学生
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void deleteStudent(String userId){
        userRepository.updateIsDeleted(userId);
    }

    // 查看比赛信息
    public List<CompInfo> findCompInfo(){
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

            Long RegCount = registrationRepository.countRegByCompId(comp.getCompId());
            compInfo.setRegCount(RegCount);

            compInfo.setCompId(comp.getCompId());
            compInfo.setCompName(comp.getName());
            compInfo.setDescription(comp.getDescription());
            compInfo.setOrganizer(comp.getOrganizer());
            compInfo.setLocation(comp.getLocation());
            compInfo.setMaxTeams(comp.getMaxTeams());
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

    // 保存报名信息
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void saveReg(String compId, String teamIds){
        String[] teamId = teamIds.split(",");

        LocalDateTime createTime = LocalDateTime.now();
        String StrTime = formatTime(createTime.toString());

        Competition comp = competitionRepository.findById(compId).orElse(null);

        if (teamId.length == 1){
            String teamIdStr = teamId[0];

            String enrollId = "ENR" + String.format("%04d",getMaxEnrollId()+1);
            Team team = teamRepository.findById(teamIdStr).orElse(null);

            registrationRepository.save(new Registration(enrollId, team, comp, StrTime));
        }else {
            for (String id : teamId){
                Team team = teamRepository.findById(id).orElse(null);
                String enrollId = "ENR" + String.format("%04d",getMaxEnrollId()+1);

                registrationRepository.save(new Registration(enrollId, team, comp, StrTime));
            }
        }

    }


    // 删除报名信息
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void deleteReg(String regId){
        registrationRepository.deleteReg(regId);
    }

    // 获取数据库中最大的ENROLL_ID
    public Long getMaxEnrollId(){
        List<String> enrollIds = registrationRepository.getAllRegIds();
        List<Long> enrollIdList = new ArrayList<>();
        for (String id : enrollIds){
            String numStr = id.replaceAll("[^0-9]", "");
            Long num = Long.parseLong(numStr);
            enrollIdList.add(num);
        }
        return Collections.max(enrollIdList);
    }

    // 获取指导的所有队伍的信息
    public List<TeamInfo> findTeamInfo(String userId){
        List<Team> teams = teamRepository.findTeamByTeacherId(userId);

        List<TeamInfo> teamInfoList = new ArrayList<>();

        for (Team team : teams){
            List<TeamMember> members = teamMemberRepository.findTMByTeamId(team.getTeamId());

            TeamInfo teamInfo = new TeamInfo();
            teamInfo.setTeam(team);
            teamInfo.setMembers(members);

            teamInfoList.add(teamInfo);
        }
        return teamInfoList;
    }

    // 获取数据库中最大的team_id
    public Long getMaxTeamId(){
        List<String> teamIds = teamRepository.getTeamIds();
        List<Long> teamIdList = new ArrayList<>();
        for (String id : teamIds){
            String numStr = id.replaceAll("[^0-9]", "");
            Long num = Long.parseLong(numStr);
            teamIdList.add(num);
        }
        return Collections.max(teamIdList);
    }

    // 新建队伍
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void addTeam(String teamName, String th_userId){
        String teamId = "TEAM" + String.format("%04d",getMaxTeamId()+1);
        Teacher th = teacherRepository.findByUserId(th_userId).orElse(null);

        LocalDateTime createTime = LocalDateTime.now();
        String StrTime = formatTime(createTime.toString());

        teamRepository.save(new Team(teamId, teamName, th,StrTime));
    }

    // 增加成员
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void addMember(String userIds, String teamId){
        String[] userId = userIds.split(",");

        LocalDateTime now = LocalDateTime.now();
        String joinTime = formatTime(now.toString());

        Team team = teamRepository.findById(teamId).orElse(null);
        if ( userId.length == 1){
            String userIdStr = userId[0];
            Student student = studentRepository.findById(userIdStr).orElse(null);
            teamMemberRepository.save(new TeamMember(student, "CAPTAIN",team, joinTime));
        }else {
            String captainId = userId[0];
            Student student = studentRepository.findById(captainId).orElse(null);
            teamMemberRepository.save(new TeamMember(student, "CAPTAIN",team, joinTime));
            for (int i = 1; i < userId.length; i++){
                String memberId = userId[i];
                Student member = studentRepository.findById(memberId).orElse(null);
                teamMemberRepository.save(new TeamMember(member, "MEMBER"+(i),team, joinTime));
            }
        }
    }

    // 替换成员
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void replaceMember(String teamId, String oldUserId, String newUserId){
        List<TeamMember> oldMembers = teamMemberRepository.findTMByTeamId(teamId);
        List<String> oldUserIds = new ArrayList<>();
        for (TeamMember oldMember : oldMembers){
            oldUserIds.add(oldMember.getStudent().getUserId());
        }

        if (!oldUserIds.contains(newUserId)){
            Student student = studentRepository.findById(newUserId).orElse(null);
            teamMemberRepository.updateTMByTeamIdAndUserId(student, oldUserId, teamId);
        }

    }

    // 修改队伍名称
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void updateTeamName(String teamId, String newName){
        teamRepository.updateTeamName(teamId, newName);
    }

    // 删除队伍
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void deleteTeam(String teamId){
        teamRepository.deleteTeam(teamId);
    }


}

