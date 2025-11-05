package com.system.controller;


import com.system.entity.Teacher;
import com.system.entity.User;
import com.system.repository.TeacherRepository;
import com.system.service.AdminService;
import com.system.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class AdminController {
    private final UserService userService;
    public final AdminService adminService;
    public AdminController(UserService userService, AdminService adminService) {
        this.userService = userService;
        this.adminService = adminService;
    }

    @GetMapping("/admin/home")
    public String adminHome(Model model, HttpSession session){
        model.addAttribute("currentPage", "home");

        String username = userService.findNameById(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        model.addAttribute("UserCount", adminService.countUser());
        model.addAttribute("CompCount", adminService.countComp());
        model.addAttribute("RegWaitCount", adminService.countRegWait());
        model.addAttribute("RegCount", adminService.countReg());

        model.addAttribute("CompList", adminService.findCompWait());
        model.addAttribute("RegList", adminService.findRegWait());

        return "admin/home";
    }

    @GetMapping("/admin/user-management")
    public String usersManagement(Model model, HttpSession session){
        model.addAttribute("currentPage", "user-management");
        String username = userService.findNameById(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        model.addAttribute("StudentList", adminService.findAllStudents());
        model.addAttribute("TeacherList", adminService.findAllTeacher());

        model.addAttribute("StudentCount", adminService.countStudent());
        model.addAttribute("TeacherCount", adminService.countTeacher());

        model.addAttribute("newStudentUserId", adminService.buildUserId());
        model.addAttribute("newTeacherUserId", adminService.buildUserId());

        model.addAttribute("currentTime", adminService.getCurrentTime());

        if (model.containsAttribute("success")){
            model.addAttribute("success", model.getAttribute("success"));
        }
        if (model.containsAttribute("error")){
            model.addAttribute("error", model.getAttribute("error"));
        }

        return "admin/user-management";
    }
        @PostMapping("/admin/user/delete/{userId}")
        public String deleteUser(@PathVariable("userId") String userId, HttpSession session, RedirectAttributes redirectAttributes){
            try {
                adminService.deleteUser(userId);
                redirectAttributes.addFlashAttribute("success", "删除成功！");
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "删除失败！" + e.getMessage());
            }

            return "redirect:/admin/user-management";
        }

        @PostMapping("/admin/user/change-student")
        public String changeStudent(RedirectAttributes redirectAttributes,
                                    @RequestParam("userId") String userId, @RequestParam("name") String name,
                                    @RequestParam("stuId") String stuId,
                                    @RequestParam("major") String major, @RequestParam("grade") String grade,
                                    @RequestParam("email") String email, @RequestParam("phone") String phone,
                                    @RequestParam("registerTime")String registerTime){
            if (adminService.existsUser(userId)){
                try {
                    adminService.updateStudent(userId,name,stuId,email,phone,major,grade);
                    redirectAttributes.addFlashAttribute("success", "学生信息修改成功");
                }catch (Exception e){
                    redirectAttributes.addFlashAttribute("error", "学生信息修改失败！" + e.getMessage());
                }
            }else {
                try {
                    String formattedTime = adminService.formatTime(registerTime);
                    adminService.addStudent(userId,name,stuId,email,phone,major,grade,formattedTime);
                    redirectAttributes.addFlashAttribute("success","学生信息添加成功");
                }catch (Exception e){
                    System.out.println(e.getMessage());
                    redirectAttributes.addFlashAttribute("error", "学生信息添加失败！" + e.getMessage());
                }

            }
            return "redirect:/admin/user-management";
        }

        @PostMapping("/admin/user/change-teacher")
        public String changeTeacher(RedirectAttributes redirectAttributes,
                                    @RequestParam("userId") String userId, @RequestParam("name") String name,
                                    @RequestParam("thId") String thId, @RequestParam("department") String department,
                                     @RequestParam("email") String email, @RequestParam("phone") String phone,
                                    @RequestParam("registerTime")String registerTime){
            System.out.println(adminService.formatTime(registerTime));
            if (adminService.existsUser(userId)){
                try {
                    adminService.updateTeacher(userId,name,thId,email,phone,department);
                    redirectAttributes.addFlashAttribute("success", "教师信息修改成功");
                }catch (Exception e){
                    redirectAttributes.addFlashAttribute("error", "教师信息修改失败！" + e.getMessage());
                }
            }else {
                try {
                    adminService.addTeacher(userId,name,thId,email,phone,department,adminService.formatTime(registerTime));
                    redirectAttributes.addFlashAttribute("success","教师信息添加成功");
                }catch (Exception e){
                    redirectAttributes.addFlashAttribute("error", "教师信息添加失败！" + e.getMessage());
                }

            }
            return "redirect:/admin/user-management";
        }

    @GetMapping("/admin/competition-management")
    public String competitionManagement(Model model, HttpSession session){
        model.addAttribute("currentPage", "competition-management");
        String username = userService.findNameById(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        model.addAttribute("CompList", adminService.findAllComp());

        model.addAttribute("newCompId", adminService.buildCompId());

        if (model.containsAttribute("success")){
            model.addAttribute("success", model.getAttribute("success"));
        }
        if (model.containsAttribute("error")){
            model.addAttribute("error", model.getAttribute("error"));
        }


        return "admin/competition-management";
    }

        @PostMapping("/admin/competition/change")
        public String competitionEdit(RedirectAttributes redirectAttributes,
                                      @RequestParam("compId") String compId, @RequestParam("name") String name,
                                       @RequestParam("description") String description,@RequestParam("organizer") String organizer,
                                      @RequestParam("location") String location,
                                       @RequestParam("startTime") String startTime, @RequestParam("endTime") String endTime,
                                      @RequestParam("registrationStartTime") String registrationStartTime,
                                      @RequestParam("registrationDeadline") String registrationDeadline,@RequestParam("maxTeams") String maxTeams){

            if (adminService.existsComp(compId)){
                try {
                    adminService.updateComp(compId, name, description, organizer, location, adminService.formatTime(startTime), adminService.formatTime(endTime), adminService.formatTime(registrationStartTime),adminService.formatTime(registrationDeadline), Integer.parseInt(maxTeams));
                    redirectAttributes.addFlashAttribute("success", "修改成功！");
                }catch (Exception e){
                    redirectAttributes.addFlashAttribute("error", "修改失败！" + e.getMessage());
                }
            }else {
                try {
                    adminService.createComp(compId, name, description, organizer, location, adminService.formatTime(startTime), adminService.formatTime(endTime),adminService.formatTime(registrationStartTime), adminService.formatTime(registrationDeadline), Integer.parseInt(maxTeams));
                    redirectAttributes.addFlashAttribute("success", "创建成功！");
                }catch (Exception e){
                    redirectAttributes.addFlashAttribute("error", "创建失败！" + e.getMessage());
                }
            }

            return "redirect:/admin/competition-management";
        }

        @PostMapping("/admin/competition/pass/{compId}")
        public String CompetitionPass(@PathVariable("compId") String compId, RedirectAttributes redirectAttributes){
            try {
                adminService.CompPass(compId);
                redirectAttributes.addFlashAttribute("success", "审核已通过！");
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "审核失败！" + e.getMessage());
            }
            return "redirect:/admin/competition-management";
        }

        @PostMapping("/admin/competition/wait/{compId}")
        public String CompetitionWait(@PathVariable("compId") String compId, RedirectAttributes redirectAttributes){
            try {
                adminService.CompWait(compId);
                redirectAttributes.addFlashAttribute("success", "审核已返回等待！");
            }catch (Exception e){
                redirectAttributes.addFlashAttribute("error", "审核返回失败！" + e.getMessage());
            }
            return "redirect:/admin/competition-management";
        }

        @PostMapping("/admin/competition/refuse/{compId}")
        public String CompetitionRefuse(@PathVariable("compId") String compId, RedirectAttributes redirectAttributes){
            try {
                adminService.CompRefuse(compId);
                redirectAttributes.addFlashAttribute("success", "审核已拒绝！");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "审核失败！" + e.getMessage());
            }
            return "redirect:/admin/competition-management";
        }

        @PostMapping("/admin/competition/delete/{compId}")
        public String deleteCompetition(@PathVariable("compId") String compId, RedirectAttributes redirectAttributes){
            try {
                adminService.DeleteComp(compId);
                redirectAttributes.addFlashAttribute("success", "删除成功！");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "删除失败！" + e.getMessage());
            }
            return "redirect:/admin/competition-management";
        }



    @GetMapping("/admin/registration-management")
    public String registrationManagement(Model model, HttpSession session){
        model.addAttribute("currentPage", "registration-management");
        String username = userService.findNameById(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        model.addAttribute("regList", adminService.findRegInfo());

        if (model.containsAttribute("success")){
            model.addAttribute("success", model.getAttribute("success"));
        }
        if (model.containsAttribute("error")){
            model.addAttribute("error", model.getAttribute("error"));
        }

        return "admin/registration-management";
    }

        @PostMapping("/admin/registration/delete/{regId}")
        public String deleteRegistration(@PathVariable("regId") String regId, RedirectAttributes redirectAttributes){
            try {
                adminService.deleteReg(regId);
                redirectAttributes.addFlashAttribute("success", "删除成功！");
            }catch (Exception e){
                System.out.println(e.getMessage());
                redirectAttributes.addFlashAttribute("error", "删除失败！" + e.getMessage());
            }
            return "redirect:/admin/registration-management";
        }

        @PostMapping("/admin/registration/edit/{regId}-{status}")
        public String editRegistration(@PathVariable("regId") String regId,@PathVariable("status") String status, RedirectAttributes redirectAttributes){
            try {
                adminService.editReg(regId, status);
                if (status.equals("PASS")){
                    redirectAttributes.addFlashAttribute("success", "该报名信息已通过！");
                }else {
                    redirectAttributes.addFlashAttribute("success", "该报名信息已拒绝！");
                }
            }catch (Exception e){
                System.out.println(e.getMessage());
                redirectAttributes.addFlashAttribute("error", "失败！" + e.getMessage());
            }
            return "redirect:/admin/registration-management";
        }


    @GetMapping("/admin/info-management")
    public String infoManagement(Model model, HttpSession session){
        model.addAttribute("currentPage", "info-management");
        String username = userService.findNameById(session.getAttribute("user_id").toString());
        model.addAttribute("username", username);

        if (model.containsAttribute("success")){
            model.addAttribute("success", model.getAttribute("success"));
        }
        if (model.containsAttribute("error")){
            model.addAttribute("error", model.getAttribute("error"));
        }

        model.addAttribute("teacher", adminService.findByUserId((String) session.getAttribute("user_id")));
        return "admin/info-management";
    }

    @PostMapping("/admin/info/update-info")
    public String updateInfo(HttpSession session, RedirectAttributes redirectAttributes,
                             @RequestParam("userId") String userId, @RequestParam("name") String name,
                             @RequestParam("thId") String thId, @RequestParam("email") String email,
                             @RequestParam("phone") String phone, @RequestParam("department") String department){
        String result = adminService.updateInfo(userId, name, thId, email, phone, department);
        if (result.equals("success")){
            redirectAttributes.addFlashAttribute("success", "信息修改成功！");
        }else {
            redirectAttributes.addFlashAttribute("error", "信息修改失败！");
        }
        return "redirect:/admin/info-management";
    }
}
