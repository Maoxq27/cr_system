package com.system.repository;

import com.system.entity.Competition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompetitionRepository extends JpaRepository<Competition, String> {

    // 获取等待审核且未删除的比赛的数量
    @Query("select count(c) from Competition c where c.status = 'WAIT' and c.isDeleted = 0")
    Long countWait();

    // 获取所有未删除的且待审核的比赛信息
    @Query("select c from Competition c where c.status = 'WAIT' and c.isDeleted = 0")
    List<Competition> findCompWait();

    // 根据id把对应比赛信息状态改为审核通过
    @Query("update Competition c set c.status = 'PASS' where c.compId = :compId")
    @Modifying
    void CompPass(@Param("compId") String compId);

    // 根据id把对应比赛信息状态改为审核不通过
    @Query("update Competition c set c.status = 'REFUSE' where c.compId = :compId")
    @Modifying
    void CompRefuse(@Param("compId") String compId);

    // 根据id把对应比赛信息状态改为待审核
    @Query("update Competition c set c.status = 'WAIT' where c.compId = :compId")
    @Modifying
    void CompWait(@Param("compId") String compId);

    // 根据id软删除对应比赛信息
    @Query("update Competition c set c.isDeleted = 1 where c.compId = :compId")
    @Modifying
    void DeleteComp(@Param("compId") String compId);

    // 获取所有未删除的比赛信息
    @Query("select c from Competition c where c.isDeleted = 0")
    List<Competition> findAllComp();

    // 获取所有未删除且已审核的比赛信息
    @Query("select c from Competition c where c.isDeleted = 0 and c.status = 'PASS'")
    List<Competition> findPassComp();

    // 更新比赛信息
    @Query("update Competition c set c.name = :name, c.description = :description,  c.organizer = :organizer, c.location = :location, c.startTime = :startTime, c.endTime = :endTime, c.registrationStartTime = :registrationStartTime, c.registrationDeadline = :registrationDeadline, c.maxTeams = :maxTeams where c.compId = :compId")
    @Modifying
    void updateComp(@Param("compId") String compId, @Param("name") String name,
                    @Param("description") String description, @Param("organizer") String organizer,
                    @Param("location") String location, @Param("startTime") String startTime,
                    @Param("endTime") String endTime,
                    @Param("registrationStartTime") String registrationStartTime, @Param("registrationDeadline") String registrationDeadline, @Param("maxTeams") Integer maxTeams
                    );
}