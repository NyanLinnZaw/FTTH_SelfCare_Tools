package com.example.ftth_selfcare_tools.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "FS_TMP_FTTH_ACCOUNT")
@Data
public class FsTmpFtthAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "FTTH_ACCOUNT_ID")
    private String ftthAccountId;

    @Column(name = "REQUEST_ID")
    private String requestId;
}
