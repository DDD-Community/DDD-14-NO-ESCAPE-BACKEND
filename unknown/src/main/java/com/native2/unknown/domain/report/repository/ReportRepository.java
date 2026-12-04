package com.native2.unknown.domain.report.repository;

import com.native2.unknown.domain.report.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReportRepository extends JpaRepository<Report, Long> {

    @Modifying
    @Query("delete from Report r where r.message.id in "
            + "(select m.id from Message m where m.chatRoom.user.id = :userId)")
    void deleteAllByUserId(@Param("userId") Long userId);
}
