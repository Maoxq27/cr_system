package com.system;

import com.system.entity.*;
import com.system.repository.*;
import com.system.service.AdminService;
import com.system.service.StudentService;
import com.system.service.TeacherService;
import com.system.service.UserService;
import jakarta.xml.bind.Element;
import jakarta.xml.bind.SchemaOutputResolver;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@SpringBootTest
class SystemApplicationTests {

    @Autowired
    private CompetitionRepository competitionRepository;

    @Test
    void contextLoads() {
    }

    @Test
    void passwordEncoder() {
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String email = "@teacher.com";
        List<String> passwords = new ArrayList<>();
        passwords.add("5824");
        passwords.add("7461");

        for (String password : passwords) {

            String encodedPassword = passwordEncoder.encode(password+email);
            System.out.println(password+ email + " -> " + encodedPassword);
        }
    }
    @Autowired
    private AdminService adminService;

    @Test
    @Transactional
    void findByuserId(){
        Teacher teacher = adminService.findByUserId("0000");

        String id = teacher.getUserId();
        String name = teacher.getName();
        String email = teacher.getUser().getEmail();
        String work_number = teacher.getThId();
        String phone = teacher.getPhone();
        String department = teacher.getDepartment();
        System.out.println(id + " " + name + " " + email + " " + work_number + " " + phone + " " + department);
    }

    @Test
    @Transactional
    void updateInfo(){
        adminService.updateInfo("0000", "teacher1", "th0001", "teacher1@email.com", "1234567890", "department1");

        Teacher teacher = adminService.findByUserId("0000");
        String userId = teacher.getUserId();
        String name = teacher.getName();
        String email = teacher.getUser().getEmail();
        String work_number = teacher.getThId();
        String phone = teacher.getPhone();
        String department = teacher.getDepartment();
        System.out.println(userId + " " + name + " " + email + " " + work_number + " " + phone + " " + department);
    }

    @Test
    @Transactional
    void updateComp(){
    }

    @Test
    @Transactional
    void addCompetition(){

    }

    @Autowired
    private StudentRepository studentRepository;
    @Test
    @Transactional
    void addStudent(){
        adminService.addStudent("0001", "student1", "202437465876", "student1@email.com", "1234567890", "major1", "grade1", "2025-09-15 10:00");
        List<Student> students = studentRepository.findAll();
        for (Student student : students){
            System.out.println(student.toString());
        }
    }

    @Autowired
    private TeamMemberRepository teamMemberRepository;

    @Test
    @Transactional
    void findReg(){
        List<RegInfo> regInfos = adminService.findRegInfo();
        for (RegInfo regInfo : regInfos){
            System.out.println(regInfo.toString());
        }
    }

    @Autowired
    private StudentService studentService;
    @Test
    @Transactional
    void team(){
        studentService.findTeam("1632");
    }

    @Test
    @Transactional
    void getTeam(){
        String userId = "1632";
        List<TeamMember> teamMembers = studentService.findTeam(userId);
        if (!teamMembers.isEmpty()){
            for (TeamMember teamMember : teamMembers){
                String teamId = teamMember.getTeam().getTeamId();
                String teamName = teamMember.getTeam().getName();
                String thName = teamMember.getTeam().getTh().getName();
                String createdTime = teamMember.getTeam().getCreatedTime();


                String joinTime = teamMember.getJoinTime();


            }
        }else {
            System.out.println("该学生没有加入任何队伍");
        }
    }

    @Test
    @Transactional
    void getOterMember(){
        String userId = "1632";
        List<TeamInfo> teamInfoList = studentService.findOther(userId);
        for (TeamInfo teamInfo : teamInfoList){
            System.out.println(teamInfo.toString());
        }
    }


    @Autowired
    private TeamRepository teamRepository;
    // 新建队伍
    @Test
    @Transactional
    void getStudent(){
        String teacherId = "1111";
        String teamId = "TEAM005";
        String teamName = "team5";
        LocalDateTime createdTime = LocalDateTime.now();
        adminService.formatTime(createdTime.toString());

        Teacher teacher = adminService.findByUserId("1111");
        teamRepository.save(new Team(teamId, teamName, teacher, createdTime.toString()));

        List<Team> teams = teamRepository.findAll();
        for (Team team : teams){
            System.out.println(team.toString());
        }
    }

    // 报名比赛
    @Autowired
    private RegistrationRepository registrationRepository;
    @Test
    @Transactional
    void comp_reg(){
        String compId = "20251008BLKC";
        String teamId = "TEAM001";
        String regId = "ENR005";

        LocalDateTime createdTime = LocalDateTime.now();
        adminService.formatTime(createdTime.toString());

        Competition competition = competitionRepository.findById(compId).orElse(null);
        Team team = teamRepository.findById(teamId).orElse(null);

        registrationRepository.save(new Registration(regId, team, competition, createdTime.toString()));
        List<Registration> registrations = registrationRepository.findAll();
        for (Registration registration : registrations){
            System.out.println(registration.toString());
        }
    }

    // 为队伍增加成员
    @Test
    @Transactional
    void addTeamMembers(){
        String teamId = "TEAM0005";
        String member1 = "1632";
        String member2 = "1874";
        String member3 = "3564";
        String member4 = "5093";

//        LocalDateTime joinTime = LocalDateTime.now();
//        adminService.formatTime(joinTime.toString());
//
//        Team team = teamRepository.findById(teamId).orElse(null);
//        Student student = studentRepository.findById(member1).orElse(null);
//        Student student1 = studentRepository.findById(member2).orElse(null);
//        Student student2 = studentRepository.findById(member3).orElse(null);
//        Student student3 = studentRepository.findById(member4).orElse(null);
//
//        teamMemberRepository.save(new TeamMember(student, "CAPTAIN", team, joinTime.toString()));
//        teamMemberRepository.save(new TeamMember(student1, "MEMBER1", team, joinTime.toString()));
//        teamMemberRepository.save(new TeamMember(student2, "MEMBER2", team, joinTime.toString()));
//        teamMemberRepository.save(new TeamMember(student3, "MEMBER3", team, joinTime.toString()));
//        List<TeamMember> teamMembers = teamMemberRepository.findAll();
//        for (TeamMember teamMember : teamMembers){
//            System.out.println(teamMember.toString());
//        }
        teacherService.addTeam("team5","1111");

        String members = member1 + "," + member2 + "," + member3 + "," + member4;
        teacherService.addMember(members,teamId);


        List<TeamMember> teamMembers = teamMemberRepository.findAll();
        for (TeamMember teamMember : teamMembers){
            System.out.println(teamMember);
        }
    }


    @Autowired
    private TeacherService teacherService;
    @Test
    void test(){
        System.out.println(teacherService.getMaxEnrollId() + 1);
        System.out.println("String " + String.format("%04d", teacherService.getMaxEnrollId() + 1) );

    }

    @Test
    @Transactional
    void replaceTm(){
        Student student = studentRepository.findStudentByUserId("7091").get();

        teamMemberRepository.updateTMByTeamIdAndUserId(student, "1632", "TEAM0004");
        List<TeamMember> teamMembers = teamMemberRepository.findTMByTeamId("TEAM0004");
        for (TeamMember teamMember : teamMembers){
            System.out.println(teamMember.toString());
        }
    }


}
