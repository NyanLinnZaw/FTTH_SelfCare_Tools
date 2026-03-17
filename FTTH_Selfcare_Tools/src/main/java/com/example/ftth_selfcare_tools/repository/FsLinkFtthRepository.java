package com.example.ftth_selfcare_tools.repository;

import com.example.ftth_selfcare_tools.dto.FtthUserDto;
import com.example.ftth_selfcare_tools.entity.FsLinkFtth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FsLinkFtthRepository extends JpaRepository<FsLinkFtth, Long> {

    @Query("""
        SELECT new com.example.ftth_selfcare_tools.dto.FtthUserDto(
            f.ftthAccountId,
            f.createdAt,
            f.status,
            u.phoneNumber
        )
        FROM FsLinkFtth f
        JOIN f.user u
        WHERE (:ftthAccountId IS NULL OR f.ftthAccountId = :ftthAccountId)
        AND (:status IS NULL OR f.status = :status)
        AND (:fromDate IS NULL OR f.createdAt >= :fromDate)
        AND (:toDate IS NULL OR f.createdAt <= :toDate)
    """)
    List<FtthUserDto> search(
            @Param("ftthAccountId") String ftthAccountId,
            @Param("status") String status,
            @Param("fromDate") LocalDateTime fromDate,
            @Param("toDate") LocalDateTime toDate
    );
}
