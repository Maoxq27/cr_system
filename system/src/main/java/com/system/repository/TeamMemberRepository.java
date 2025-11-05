package com.system.repository;

import com.system.entity.Student;
import com.system.entity.TeamMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamMemberRepository extends JpaRepository<TeamMember, String> {
    // 查询所有未删除的成员
    @Query("select tm from TeamMember tm where tm.isDeleted = 0")
    List<TeamMember> findTMAll();

    // 查询指定团队的所有成员
    @Query("select tm from TeamMember tm where tm.team.teamId = :teamId and tm.isDeleted = 0 and tm.team.isDeleted = 0")
    List<TeamMember> findTMByTeamId(@Param("teamId") String teamId);

    // 根据学生ID查询自己的队伍信息
    @Query("select tm from TeamMember tm where tm.student.userId = :userId and tm.isDeleted = 0 and tm.team.isDeleted = 0")
    List<TeamMember> findTMByUserId(@Param("userId") String userId);

    // 根据学生id查询队伍id
    @Query("select tm.team.teamId from TeamMember tm where tm.student.userId = :userId and tm.isDeleted = 0 and tm.team.isDeleted = 0")
    List<String> findTeamIdByUserId(@Param("userId") String userId);

    // 根据教师id查询队伍id
    @Query("select tm.team.teamId from TeamMember tm where tm.team.th.userId = :userId and tm.isDeleted = 0 and tm.team.isDeleted = 0")
    List<String> findTeamIdByThUserId(@Param("userId") String userId);

    // 根据学生id和团队id查询其他成员信息
    @Query("select tm from TeamMember tm where tm.team.teamId = :teamId and tm.isDeleted = 0 and tm.team.isDeleted = 0")
    List<TeamMember> findOtherTMByTeamIdAndUserId(@Param("teamId") String teamId);

    // 根据学生id和队伍id替换成员信息
    @Modifying
    @Query("update TeamMember tm set tm.student = :student where tm.student.userId = :userId and tm.team.teamId = :teamId")
    void updateTMByTeamIdAndUserId(@Param("student") Student student, @Param("userId") String userId, @Param("teamId") String teamId);
}
