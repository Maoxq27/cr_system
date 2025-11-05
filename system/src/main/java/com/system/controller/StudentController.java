package com.system.controller;

import com.system.service.StudentService;
import com.system.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService, UserService userService) {
        this.studentService = studentService;
    }

    @GetMapping("/student/home")
    public String studentHome(HttpSession session, Model model) {
        model.addAttribute("currentPage", "home");
        String username =studentService.findNameByUserId(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        model.addAttribute("teamInfo", studentService.findTeam(session.getAttribute("user_id").toString()));
        model.addAttribute("recentCompInfoList", studentService.findRecentCompInfo());

        return "student/home";
    }

    @GetMapping("/student/info-management")
    public String studentInfo(HttpSession session, Model model) {
        model.addAttribute("currentPage", "info");
        String username =studentService.findNameByUserId(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        if (model.containsAttribute("success")){
            model.addAttribute("success", model.getAttribute("success"));
        }
        if (model.containsAttribute("error")){
            model.addAttribute("error", model.getAttribute("error"));
        }

        model.addAttribute("student", studentService.findStudentByUserId(session.getAttribute("user_id").toString()));
        return "/student/info-management";
    }

        @PostMapping("/student/info/update-info")
        public String updateInfo(RedirectAttributes redirectAttributes,
                                 @RequestParam("userId") String userId, @RequestParam("name") String name,
                                 @RequestParam("stuId") String stuId, @RequestParam("email") String email,
                                 @RequestParam("phone") String phone, @RequestParam("major") String major,
                                 @RequestParam("grade") String grade){
            String result = studentService.updateInfo(userId, name, stuId, email, phone, major, grade);
            if (result.equals("success")){
                redirectAttributes.addFlashAttribute("success", "信息修改成功！");
            }else {
                redirectAttributes.addFlashAttribute("error", "信息修改失败！");
            }
            return "redirect:/student/info-management";
        }


    @GetMapping("/student/competition")
    public String studentCompetition(HttpSession session, Model model) {
        model.addAttribute("currentPage", "competition");
        String username =studentService.findNameByUserId(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        model.addAttribute("CompList", studentService.findAllPassComp());
        return "student/competition";
    }

    @GetMapping("/student/registration")
    public String studentRegistration(HttpSession session, Model model) {
        model.addAttribute("currentPage", "registration");
        String username =studentService.findNameByUserId(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        model.addAttribute("regList",studentService.findRegInfo(session.getAttribute("user_id").toString()));
        return "student/registration";
    }

    @GetMapping("/student/team")
    public String studentTeam(HttpSession session, Model model) {
        model.addAttribute("currentPage", "team");
        String username =studentService.findNameByUserId(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);
        model.addAttribute("user_id", session.getAttribute("user_id").toString());

        model.addAttribute("teamInfo", studentService.findOther(session.getAttribute("user_id").toString()));
        return "student/team";
    }
}
