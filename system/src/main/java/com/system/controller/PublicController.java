package com.system.controller;

import com.system.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Enumeration;


@Controller
public class PublicController {
    private UserService userService;
    public PublicController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping({"/", "/index"})
    public String index(HttpSession session) {
        session.invalidate();
        return "public/index";
    }

    @GetMapping("/login")
    public String login(@RequestParam(value = "error", required = false) String error, Model model, HttpSession session){
        if (error != null && error.equals("true")){
            model.addAttribute("error", session.getAttribute("error"));
            session.removeAttribute("error");
        }
        model.addAttribute("success", session.getAttribute("success"));
        session.removeAttribute("success");
        return "public/login";
    }

    @GetMapping("/redirect")
    public String register(HttpSession session) {
        String role = (String) session.getAttribute("role");

        if (role == null){
            session.setAttribute("error", "会话已过期，请重新登录！");
            return "redirect:/login?error=true";
        }
        switch (role){
            case "ADMIN":
                return "redirect:/admin/home";
            case "TEACHER":
                return "redirect:/teacher/home";
            case "STUDENT":
                return "redirect:/student/home";
            default:
                session.setAttribute("error", "权限异常！");
                return "redirect:/login?error=true";
        }
    }

    @GetMapping("/reset")
    public String reset(HttpSession session, Model model){
        if (session.getAttribute("role") != null){
            model.addAttribute("session_exists", true);
            String role = (String) session.getAttribute("role");
            String LowRole = role.toLowerCase();

            model.addAttribute("back_url", "/"+LowRole+"/info-management");
            model.addAttribute("account", (String) session.getAttribute("user_id"));
        }else {
            model.addAttribute("session_exists", false);
            model.addAttribute("back_url", "/login");
        }
        return "public/reset";
    }

    @PostMapping("/api/reset")
    public String reset(@RequestParam("account") String account, @RequestParam("password") String password, @RequestParam("confirmPassword") String confirmPassword, HttpSession session, RedirectAttributes redirectAttributes){
        if (userService.existsByIdOrEmail(account)){
            if (password.equals(confirmPassword)){
                if (userService.checkPassword(account, password)){
                    redirectAttributes.addFlashAttribute("error", "新密码不能与旧密码相同！");
                    return "redirect:/reset";
                }else {
                    userService.updatePassword(account, password);

                    session.setAttribute("success", "密码修改成功！");

                    if (session.getAttribute("role")!= null)
                    {
                        String role = session.getAttribute("role").toString().toLowerCase();
                        redirectAttributes.addFlashAttribute("success", "密码修改成功！");
                        return String.format("redirect:/%s/info-management", role);
                    }
                        return "redirect:/login";

                }
            }else {
                redirectAttributes.addFlashAttribute("error", "两次输入的密码不一致！");
                return "redirect:/reset";
            }
        }else {
            redirectAttributes.addFlashAttribute("error", "账号不存在！");
            return "redirect:/reset";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/access-denied")
    public String accessDenied(){
        return "public/access-denied";
    }

}
