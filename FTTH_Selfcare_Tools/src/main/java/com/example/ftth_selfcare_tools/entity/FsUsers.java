package com.example.ftth_selfcare_tools.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "FS_USERS")
@Data
public class FsUsers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "USERNAME")
    private String username;

    @Column(name = "PASSWORD")
    private String password;

    @Column(name = "FULL_NAME")
    private String fullName;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "PHONE_NUMBER")
    private String phoneNumber;

    @Column(name = "CONTACT_PHONE_NUMBER")
    private String contactPhoneNumber;

    @Column(name = "ACCOUNT_TYPE")
    private String accountType;

    @Column(name = "ADDRESS")
    private String address;

    @Column(name = "CONTACT_ID")
    private String contactId;

    @Column(name = "INDIVIDUAL_ID")
    private String individualId;

    @Column(name = "NRC")
    private String nrc;

    @Column(name = "PACKAGE_ID")
    private Long packageId;

    @Column(name = "PROMOTION_ID")
    private Long promotionId;

    @Column(name = "PACKAGE_REGISTER_AT")
    private LocalDateTime packageRegisterAt;

    @Column(name = "PACKAGE_EXPIRE_AT")
    private LocalDateTime packageExpireAt;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "PROVIDER_NAME")
    private String providerName;

    @Column(name = "PROVIDER_VALUE")
    private String providerValue;

    @Column(name = "VERIFIED_AT")
    private LocalDateTime verifiedAt;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @Column(name = "CREATED_BY")
    private String createdBy;

    @Column(name = "UPDATED_BY")
    private String updatedBy;

    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<FsLinkFtth> ftthLinks;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

}
