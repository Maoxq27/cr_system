package com.system.repository;

import com.system.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, String> {
    // 根据id查询教师信息
    @Query("select t from Teacher t where t.userId =:userId")
    Optional<Teacher> findByUserId(@Param("userId") String userId);

    // 查询所有教师信息
    @Query("select t from Teacher t where t.user.isDeleted = 0")
    List<Teacher> findAllTeacher();

    // 更新教师信息
    @Query("update Teacher t set t.name =:name, t.thId =:thId, t.department =:department, t.phone =:phone where t.userId =:userId")
    @Modifying
    void updateTeacher(@Param("userId") String userId, @Param("name") String name, @Param("thId") String thId, @Param("department") String department, @Param("phone") String phone);

    // 增加教师信息
    @Modifying
    @Query(value = "insert into Teacher (user_id, name, th_id, phone, department) values (:userId, :name, :thId, :phone, :department)", nativeQuery = true)
    void addTeacher(@Param("userId") String userId, @Param("name") String name, @Param("thId") String thId, @Param("phone") String phone, @Param("department") String department);
}
