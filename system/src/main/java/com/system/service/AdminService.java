package com.system.service;

import com.system.entity.*;
import com.system.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.xml.stream.events.Characters;
import java.awt.*;
import java.lang.module.FindException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class AdminService {
    private final UserRepository userRepository;
    private final TeacherRepository teacherRepository;
    private final CompetitionRepository competitionRepository;
    private final RegistrationRepository registrationRepository;
    private final StudentRepository studentRepository;
    private final TeamRepository teamRepository;
    private final TeamMemberRepository teamMemberRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminService(UserRepository userRepository, TeacherRepository teacherRepository,
                        CompetitionRepository competitionRepository, RegistrationRepository registrationRepository, StudentRepository studentRepository,
                        PasswordEncoder passwordEncoder, TeamRepository teamRepository, TeamMemberRepository teamMemberRepository) {
        this.userRepository = userRepository;
        this.teacherRepository = teacherRepository;
        this.competitionRepository = competitionRepository;
        this.registrationRepository = registrationRepository;
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
        this.teamRepository = teamRepository;
        this.teamMemberRepository = teamMemberRepository;
    }
    // 查询用户总数
    public long countUser(){
        return userRepository.countAll();
    }

    // 查询待审核比赛总数
    public long countComp(){
        return competitionRepository.countWait();
    }

    // 查询待审核报名总数
    public long countRegWait(){
        return registrationRepository.countRegWait();
    }

    // 查询所有报名总数
    public long countReg(){
        return registrationRepository.countReg();
    }

    // 查询所有未删除且待审核的比赛信息
    public List<Competition> findCompWait(){
        return competitionRepository.findCompWait();
    }

    // 查询所有未删除且待审核的报名信息
    public List<Registration> findRegWait(){
        return registrationRepository.findRegWait();
    }

    // 根据id获取用户信息
    public Teacher findByUserId(String userId){
        Optional<Teacher> teacherOpt = teacherRepository.findByUserId(userId);
        return teacherOpt.orElse(null);
    }

    // 更新用户信息
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public String updateInfo(String userId, String name, String thId, String email, String phone, String department ){
        try {


            Optional<Teacher> teacherOpt = teacherRepository.findByUserId(userId);
            if (teacherOpt.isPresent()) {
                Teacher teacher = teacherOpt.get();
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

    // 获取所有比赛信息
    public List<Competition> findAllComp(){
        return competitionRepository.findAllComp();
    }

    // 根据id获取比赛信息
    public Competition findCompById(String compId) {
        Optional<Competition> compOpt = competitionRepository.findById(compId);
        return compOpt.orElse(null);
    }

    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    // 根据对应Id将对应比赛信息删除
    public void DeleteComp(String compId){
        competitionRepository.DeleteComp(compId);
    }

    // 比赛审核通过
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void CompPass(String compId){
        competitionRepository.CompPass(compId);
    }

    // 比赛审核拒绝
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void CompRefuse(String compId){
        competitionRepository.CompRefuse(compId);
    }

    // 比赛审核待审核
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void CompWait(String compId){
        competitionRepository.CompWait(compId);
    }


    // 时间格式化
    public String formatTime(String time){
        LocalDateTime dateTime = LocalDateTime.parse(time);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        return dateTime.format(formatter);
    }

    // 比赛信息修改
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void updateComp(String compId, String name, String description, String organizer, String location,String startTime, String endTime, String registrationStartTIme,String registrationDeadline, Integer maxTeams) {
        competitionRepository.updateComp(compId, name, description, organizer, location, startTime, endTime, registrationStartTIme,registrationDeadline, maxTeams);
    }

    // 生成可用的比赛id
    public String buildCompId(){
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String compId;

        do {
            String randomPart = buildRandomPart(4);
            compId = datePart + randomPart;
        } while (competitionRepository.existsById(compId));

        return compId;
    }

    // 生成随机大写字母
    public String buildRandomPart(int length){
        StringBuilder sb = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++) {
            char randomChar = (char) (65 + random.nextInt(26));
            sb.append(randomChar);
        }

        return sb.toString();
    }

    // 比赛id是否存在
    public boolean existsComp(String compId){
        return competitionRepository.existsById(compId);
    }

    // 创建赛事
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void createComp(String compId, String name, String description,
                           String organizer, String location, String startTime,
                           String endTime,String registrationStartTime, String registrationDeadline, Integer maxTeams) {
        Competition competition = new Competition(compId, name, organizer,
                location, description, maxTeams,
                startTime, endTime, registrationStartTime,registrationDeadline, "WAIT", 0);
        competitionRepository.save(competition);
    }

    // 学生列表
    public List<Student> findAllStudents(){
        return studentRepository.findAllStudents();
    }

    // 教师列表
    public List<Teacher> findAllTeacher(){
        return teacherRepository.findAllTeacher();
    }

    // 统计学生数量
    public long countStudent(){
        return userRepository.countStudent();
    }

    // 统计教师数量
    public long countTeacher(){
        return userRepository.countTeacher();
    }

    // 软删除用户
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void deleteUser(String userId){
        userRepository.updateIsDeleted(userId);
    }

    // 生成可用的用户id
    public String buildUserId(){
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

    // 获取当前时间
    public String getCurrentTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return now.format(formatter);
    }


    // 用户是否存在
    public boolean existsUser(String userId){
        return userRepository.existsById(userId);
    }

    // 更新教师信息
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void updateTeacher(String userId, String name, String thId, String email, String phone, String department ){
        teacherRepository.updateTeacher(userId, name, thId, department, phone);
        userRepository.updateEmail(userId, email);
    }

    // 更新学生信息
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void updateStudent(String userId, String name, String stuId, String email, String phone, String major, String grade ){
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

    // 增加教师
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void addTeacher(String userId, String name, String thId, String email, String phone, String department, String registerTime ){
        userRepository.addUser(userId, passwordEncoder.encode(email), email, "TEACHER", registerTime);
        teacherRepository.addTeacher(userId, name, thId, phone, department);
    }


    // 报名信息整合
    public List<RegInfo> findRegInfo(){
        List<Registration> regList = registrationRepository.findReg();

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

    // 报名信息删除
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void deleteReg(String regId){
        registrationRepository.deleteReg(regId);
    }

    // 报名信息审核
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void editReg(String regId, String status){
        registrationRepository.updateRegStatus(regId, status);
    }
}
