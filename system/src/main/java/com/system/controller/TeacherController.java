package com.system.controller;

import com.system.service.TeacherService;
import com.system.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.boot.web.servlet.server.Session;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TeacherController {
    private final TeacherService teacherService;
    private final UserService userService;

    public TeacherController(TeacherService teacherService, UserService userService) {
        this.teacherService = teacherService;
        this.userService = userService;
    }

    @GetMapping("/teacher/home")
    public String teacherHome(HttpSession session, Model model){
        model.addAttribute("currentPage", "home");
        String username = userService.findNameById(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        model.addAttribute("StudentCount", teacherService.StudentCount());
        model.addAttribute("TeamCount", teacherService.TeamCount(session.getAttribute("user_id").toString()));

        model.addAttribute("teamInfoList", teacherService.findTeamByTeacherId(session.getAttribute("user_id").toString()));
        return "teacher/home";
    }

    @GetMapping("/teacher/info-management")
    public String teacherInfo(HttpSession session, Model model){
        model.addAttribute("currentPage", "info");
        String username = userService.findNameById(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        if (model.containsAttribute("success")){
            model.addAttribute("success", model.getAttribute("success"));
        }
        if (model.containsAttribute("error")){
            model.addAttribute("error", model.getAttribute("error"));
        }

        model.addAttribute("teacher", teacherService.findTeacherByUserId(session.getAttribute("user_id").toString()));
        return "/teacher/info-management";
    }

        @PostMapping("/teacher/info/update-info")
        public String updateInfo(RedirectAttributes redirectAttributes,
                                 @RequestParam("userId") String userId, @RequestParam("name") String name,
                                 @RequestParam("thId") String thId, @RequestParam("email") String email,
                                 @RequestParam("phone") String phone, @RequestParam("department") String department){
            String result = teacherService.updateInfo(userId, name, thId, email, phone, department);
            if (result.equals("success")){
                redirectAttributes.addFlashAttribute("success", "信息修改成功！");
            }else {
                redirectAttributes.addFlashAttribute("error", "信息修改失败！");
            }
            return "redirect:/teacher/info-management";
        }

    @GetMapping("/teacher/students")
    public String teacherStudents(HttpSession session, Model model){
        model.addAttribute("currentPage", "students");
        String username = userService.findNameById(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        if (model.containsAttribute("success")){
            model.addAttribute("success", model.getAttribute("success"));
        }
        if (model.containsAttribute("error")){
            model.addAttribute("error", model.getAttribute("error"));
        }

        model.addAttribute("newUserId", teacherService.buildStudentUserId());
        model.addAttribute("StudentList", teacherService.findStudentList());
        return "teacher/students";
    }

        @PostMapping("/teacher/students/change-student")
        public String changeStudent(RedirectAttributes redirectAttributes,
                                    @RequestParam("userId") String userId, @RequestParam("name") String name,
                                    @RequestParam("stuId") String stuId,
                                    @RequestParam("major") String major, @RequestParam("grade") String grade,
                                    @RequestParam("email") String email, @RequestParam("phone") String phone,
                                    @RequestParam("registerTime")String registerTime){
        if (userService.existsByIdOrEmail(userId)){
            try {
                teacherService.updateStudentInfo(userId, name, stuId, email, phone, grade,major);
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "学生信息修改失败！" + e.getMessage());
            }
        }else {
            try {
                String formattedTime = teacherService.formatTime(registerTime);
                teacherService.addStudent(userId, name, stuId, email, phone, grade,major, formattedTime);
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "注册学生失败" + e.getMessage());
            }
        }

        return "redirect:/teacher/students";
        }

        @PostMapping("/teacher/students/delete/{userId}")
        public String deleteStudent(RedirectAttributes redirectAttributes, @PathVariable("userId") String userId){
            try {
                teacherService.deleteStudent(userId);
                redirectAttributes.addFlashAttribute("success", "删除成功!");
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "删除失败！" + e.getMessage());
            }

            return "redirect:/teacher/students";
        }

    @GetMapping("/teacher/teams")
    public String teacherTeams(HttpSession session, Model model){
        model.addAttribute("currentPage", "teams");
        String username = userService.findNameById(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        if (model.containsAttribute("success")){
            model.addAttribute("success", model.getAttribute("success"));
        }
        if (model.containsAttribute("error")){
            model.addAttribute("error", model.getAttribute("error"));
        }

        model.addAttribute("teamInfoList", teacherService.findTeamInfo(session.getAttribute("user_id").toString()));
        model.addAttribute("studentList", teacherService.findStudentList());
        return "teacher/teams";
    }

        @PostMapping("/teacher/teams/addTeam")
        public String addTeam(RedirectAttributes redirectAttributes, @RequestParam("newTeamName") String teamName, HttpSession session) {
            try {
                teacherService.addTeam(teamName, session.getAttribute("user_id").toString());
                redirectAttributes.addFlashAttribute("success", "创建团队成功!");
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "创建团队失败！" + e.getMessage());
            }
            return "redirect:/teacher/teams";
        }

        @PostMapping("/teacher/teams/addMember")
        public String addMember(RedirectAttributes redirectAttributes,@RequestParam("members") String members, @RequestParam("teamId") String teamId){
            try {
                teacherService.addMember(members, teamId);
                redirectAttributes.addFlashAttribute("success", "添加成员成功!");
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "添加成员失败！" + e.getMessage());
            }
            return "redirect:/teacher/teams";
        }

        @PostMapping("/teacher/teams/changeTeamName")
        public String changeTeamName(RedirectAttributes redirectAttributes, @RequestParam("newName") String newName,@RequestParam("id") String teamId){
            try {
                teacherService.updateTeamName(teamId, newName);
                redirectAttributes.addFlashAttribute("success", "修改团队名称成功!");
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "修改团队名称失败！" + e.getMessage());
            }

            return "redirect:/teacher/teams";
        }

        @PostMapping("/teacher/teams/deleteTeam/{teamId}")
        public String deleteTeam(RedirectAttributes redirectAttributes, @PathVariable("teamId") String teamId){
            try {
                teacherService.deleteTeam(teamId);
                redirectAttributes.addFlashAttribute("success", "删除团队成功!");
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "删除团队失败！" + e.getMessage());
            }
            return "redirect:/teacher/teams";
        }

        @PostMapping("/teacher/teams/changeMember")
        public String changeMember(RedirectAttributes redirectAttributes, @RequestParam("teamId") String teamId,@RequestParam("oldId") String oldId, @RequestParam("newId") String newId){
            try {
                teacherService.replaceMember(teamId, oldId, newId);
                redirectAttributes.addFlashAttribute("success", "修改成员成功!");
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "修改成员失败！" + e.getMessage());
            }
            return "redirect:/teacher/teams";
        }

    @GetMapping("/teacher/competition-registration")
    public String teacherCompetitionRegistration(HttpSession session, Model model){
        model.addAttribute("currentPage", "competition-registration");
        String username = userService.findNameById(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        if (model.containsAttribute("success")){
            model.addAttribute("success", model.getAttribute("success"));
        }
        if (model.containsAttribute("error")){
            model.addAttribute("error", model.getAttribute("error"));
        }

        model.addAttribute("teamInfoList", teacherService.findTeamInfo(session.getAttribute("user_id").toString()));
        model.addAttribute("CompList", teacherService.findCompInfo());
        return "teacher/competition-registration";
    }
        @PostMapping("/teacher/comp-reg")
        public String competitionRegister(RedirectAttributes redirectAttributes,@RequestParam("compId") String compId,@RequestParam("teamIds") String teamIds){
            try {
                teacherService.saveReg(compId, teamIds);
                redirectAttributes.addFlashAttribute("success", "报名成功!");
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "报名失败！" + e.getMessage());
            }

            return "redirect:/teacher/competition-registration";
        }

    @GetMapping("/teacher/registration")
    public String teacherRegistration(HttpSession session, Model model){
        model.addAttribute("currentPage", "registration");
        String username = userService.findNameById(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        model.addAttribute("regList", teacherService.findReg(session.getAttribute("user_id").toString()));

        if (model.containsAttribute("success")){
            model.addAttribute("success", model.getAttribute("success"));
        }
        if (model.containsAttribute("error")){
            model.addAttribute("error", model.getAttribute("error"));
        }

        return "teacher/registration";
    }

        @PostMapping("/teacher/registration/delete/{regId}")
        public String deleteRegistration(RedirectAttributes redirectAttributes, @PathVariable("regId") String regId) {
            try {
                teacherService.deleteReg(regId);
                redirectAttributes.addFlashAttribute("success", "删除成功!");
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "删除失败！" + e.getMessage());
            }
            return "redirect:/teacher/registration";
        }
}
