package com.system.repository;

import com.system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    // 根据邮箱查询用户
    @Query("select u from User u where u.email = :email")
    Optional<User> findByEmail(@Param("email") String email);

    // 查询用户是否存在
    @Query("select case when (count(u) > 0) then true else false end from User u where u.userId = :account or u.email = :account and u.isDeleted = 0")
    boolean existsByIdOrEmail(@Param("account") String account);

    // 根据用户id或邮箱查询对应密码
    @Query("select u.password from User u where u.userId = :account or u.email = :account")
    String findPasswordByAccount(@Param("account") String account);

    // 查询没有删除的用户的总数
    @Query("select count(u) from User u where u.isDeleted = 0")
    Long countAll();

    // 更新密码
    @Modifying
    @Query("update User u set u.password = :password where u.userId = :account or u.email = :account")
    void updatePassword(@Param("account") String account, @Param("password") String password);

    // 更新邮箱
    @Modifying
    @Query("update User u set u.email = :email where u.userId = :userId")
    void updateEmail(@Param("userId") String userId, @Param("email") String email);

    // 统计所有学生的数量
    @Query("select count(u) from User u where u.role = 'STUDENT' and u.isDeleted = 0")
    Long countStudent();

    // 统计所有教师的数量
    @Query("select count(u) from User u where u.role = 'TEACHER'and u.isDeleted = 0")
    Long countTeacher();

    // 把用户软删除
    @Modifying
    @Query("update User u set u.isDeleted = 1 where u.userId = :userId")
    void updateIsDeleted(@Param("userId") String userId);

    // 增加用户
    @Modifying
    @Query(value = "insert into User (user_id, password, email, role, register_time, is_deleted) values (:userId, :password, :email, :role, :registerTime, 0)", nativeQuery = true)
    void addUser(@Param("userId") String userId, @Param("password") String password, @Param("email") String email, @Param("role") String role, @Param("registerTime") String registerTime);
}
