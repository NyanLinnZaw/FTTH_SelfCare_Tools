package com.example.ftth_selfcare_tools.repository;

import com.example.ftth_selfcare_tools.entity.FsUsers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FsUsersRepository extends JpaRepository<FsUsers, Long> {

    @Query("SELECT u FROM FsUsers u LEFT JOIN FETCH u.ftthLinks WHERE u.id = :id")
    FsUsers findUserWithFtthAccounts(@Param("id") Long id);
}
