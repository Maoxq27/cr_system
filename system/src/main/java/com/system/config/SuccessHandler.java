package com.system.config;

import com.system.entity.User;
import com.system.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class SuccessHandler implements AuthenticationSuccessHandler {
    private final UserRepository userRepository;

    public SuccessHandler(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication)
        throws IOException{
        String account = (String) authentication.getName();

        User user = userRepository.findById(account).orElseGet(() -> findByEmailFallback(account));

        HttpSession session = request.getSession();

        if (user != null) {
            session.setAttribute("user_id",user.getUserId());
            session.setAttribute("email",user.getEmail());
            session.setAttribute("role",user.getRole());
        }

        response.sendRedirect("/redirect");
    }

    private User findByEmailFallback(String email){
        if (email != null && !email.isBlank()){
            return userRepository.findByEmail(email).orElse(null);
        }
        return null;
    }
}
