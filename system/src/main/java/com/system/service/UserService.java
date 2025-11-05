package com.system.service;

import ch.qos.logback.core.testUtil.RandomUtil;
import com.system.entity.Teacher;
import com.system.entity.User;
import com.system.repository.TeacherRepository;
import com.system.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final TeacherRepository teacherRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, TeacherRepository teacherRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.teacherRepository = teacherRepository;
    }

    // 查询用户是否存在
    public boolean existsByIdOrEmail(String account){
        return userRepository.existsByIdOrEmail(account);
    }

    // 判断密码是否一致
    public boolean checkPassword(String account, String password){
        String dbPassword = userRepository.findPasswordByAccount(account);
        String encodePassword = passwordEncoder.encode(password);
        return passwordEncoder.matches(password, dbPassword);
    }

    // 更新密码
    @Transactional(propagation = Propagation.REQUIRED,
            isolation = Isolation.READ_COMMITTED,
            timeout = 30,
            rollbackFor = Exception.class)
    public void updatePassword(String account, String newPassword){
        String encodePassword = passwordEncoder.encode(newPassword);
        userRepository.updatePassword(account, encodePassword);
    }

    // 根据用户id查询用户姓名（管理员、教师）
    public String findNameById(String userId){
        Optional<Teacher> teacher = teacherRepository.findById(userId);
        if(teacher.isPresent()){
            return teacher.get().getName();
        }else {
            return "null";
        }

    }
}
