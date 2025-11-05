package com.system.config;

import com.system.repository.UserRepository;
import com.system.config.SuccessHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final SuccessHandler successHandler;
    private final UserRepository userRepository;
    private final UserDetailsService userDetailsService;
    public SecurityConfig(SuccessHandler successHandler, UserRepository userRepository, UserDetailsService userDetailsService) {
        this.successHandler = successHandler;
        this.userRepository = userRepository;
        this.userDetailsService = userDetailsService;
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/index", "/login", "/logout","/reset", "/error", "access-denied", "/css/**", "/js/**", "/images/**").permitAll()

                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/teacher/**").hasRole("TEACHER")
                        .requestMatchers("/student/**").hasRole("STUDENT")

                        .requestMatchers(HttpMethod.POST, "/api/**").permitAll()
                        .requestMatchers("/api/**").denyAll()
                        .anyRequest().authenticated()
                )
                .userDetailsService(userDetailsService)
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/api/login")
                        .usernameParameter("account")
                        .passwordParameter("password")
                        .successHandler(successHandler)
                        .failureHandler(FailureHandler())
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login")
                        .invalidateHttpSession(true)
                        .permitAll()
                )
                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/access-denied")
                );
        return http.build();
    }

    @Bean
    public AuthenticationFailureHandler FailureHandler() {
        return (request, response, e) -> {
            String errorMsg = "登录失败！请检查账号或密码是否正确！";
            String account = request.getParameter("account");

            Throwable cause = e;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }

            if (e instanceof InternalAuthenticationServiceException && cause != null){
                if (cause instanceof DisabledException || cause instanceof LockedException){
                    errorMsg = cause.getMessage();
                }
            }else if (e instanceof DisabledException){
                errorMsg = e.getMessage();
            }else if (e instanceof BadCredentialsException){
                if (userRepository.existsByIdOrEmail(account)){
                    errorMsg = "密码错误！";
                }else {
                    errorMsg = "账号不存在！";
                }
            }else if (e instanceof UsernameNotFoundException){
                errorMsg = "账号不存在！";
            }else if (e instanceof LockedException){
                errorMsg = e.getMessage();
            }
            request.getSession().setAttribute("error", errorMsg);
            response.sendRedirect("/login?error=true");

        };
    }


}
