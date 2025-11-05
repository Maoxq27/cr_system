package com.system.repository;

import com.system.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, String> {
    // 查询未删除且待审核的报名信息的总数
    @Query("select count(r) from Registration r where r.isDeleted = 0 and r.status = 'WAIT'")
    Long countRegWait();

    // 查询未删除的报名信息的总数
    @Query("select count(r) from Registration r where r.isDeleted = 0")
    Long countReg();

    // 查询所有未审核且未删除的报名信息
    @Query("select r from Registration r where r.isDeleted = 0 and r.status = 'WAIT'")
    List<Registration> findRegWait();

    // 查询所有未删除的报名信息
    @Query("select r from Registration r where r.isDeleted = 0")
    List<Registration> findReg();

    // 根据队伍ID查询未删除的报名信息
    @Query("select r from Registration r where r.isDeleted = 0 and r.team.teamId in :teamIds")
    List<Registration> findRegByTeamIds(@Param("teamIds") List<String> teamIds);

    // 删除报名信息
    @Query("update Registration r set r.isDeleted = 1 where r.enrollId = :regId")
    @Modifying
    void deleteReg(@Param("regId") String regId);

    // 审核报名信息
    @Query("update Registration r set r.status = :status where r.enrollId = :regId")
    @Modifying
    void updateRegStatus(@Param("regId") String regId, @Param("status") String status);

    // 根据比赛id查询未删除的报名信息的总数
    @Query("select count(r) from Registration r where r.isDeleted = 0 and r.comp.compId = :compId")
    Long countRegByCompId(@Param("compId") String compId);

    // 获取所有报名信息的比赛id
    @Query("select r.enrollId from Registration r")
    List<String> getAllRegIds();

}

