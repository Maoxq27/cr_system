package com.system.repository;

import com.system.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, String> {
    // 根据用户ID查询学生信息
    @Query("select s from Student s where s.user.userId = :userId")
    Optional<Student> findStudentByUserId(@Param("userId") String userId);
    // 查询所有学生信息
    @Query("select s from Student s where s.user.isDeleted = 0")
    List<Student> findAllStudents();

    // 修改学生信息
    @Query("update Student s set s.name = :name, s.stuId = :stuId, s.phone = :phone, s.grade = :grade, s.major = :major where s.user.userId = :userId")
    @Modifying
    void updateStudentInfo(@Param("userId") String userId, @Param("name") String name, @Param("stuId") String stuId, @Param("phone") String phone, @Param("grade") String grade, @Param("major") String major);

    // 增加学生信息
    @Modifying
    @Query(value = "insert into Student (user_id, name, stu_id, phone, grade, major) values (:userId, :name, :stuId, :phone, :grade, :major)", nativeQuery = true)
    void addStudentInfo(@Param("userId") String userId, @Param("name") String name, @Param("stuId") String stuId, @Param("phone") String phone, @Param("grade") String grade, @Param("major") String major);
}
