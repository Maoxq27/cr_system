package com.system.repository;

import com.system.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team, String> {
    // 根据队伍id查询队伍信息
    @Query("select t from Team t where t.teamId in :teamIds and t.isDeleted = 0")
    List<Team> findByTeamIds(@Param("teamIds") List<String> teamIds);

    // 根据指导教师id查询队伍数量
    @Query("select count(t) from Team t where t.th.userId = :userId and t.isDeleted = 0")
    long TeamCount(@Param("userId") String userId);

    // 根据指导教师id查询队伍信息
    @Query("select t from Team t where t.th.userId = :userId and t.isDeleted = 0")
    List<Team> findTeamByTeacherId(@Param("userId") String userId);

    // 根据指导教师id查询队伍id
    @Query("select t.teamId from Team t where t.th.userId = :userId and t.isDeleted = 0")
    List<String> findTeamIdsByTeacherId(@Param("userId") String userId);

    // 获取所有队伍id
    @Query("select t.teamId from Team t")
    List<String> getTeamIds();

    // 根据队伍id更新名称
    @Modifying
    @Query("update Team t set t.name = :newName where t.teamId = :teamId")
    void updateTeamName(@Param("teamId") String teamId, @Param("newName") String newName);

    // 根据队伍id删除队伍
    @Modifying
    @Query("update Team t set t.isDeleted = 1 where t.teamId = :teamId")
    void deleteTeam(@Param("teamId") String teamId);


}
