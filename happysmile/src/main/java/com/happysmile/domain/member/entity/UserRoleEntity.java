package com.happysmile.domain.member.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name = "tn_user_role")
@IdClass(UserRoleId.class)
@Getter
public class UserRoleEntity {

    @Id
    @Column(name = "user_id", length = 20)
    private String userId;

    @Id
    @Column(name = "role_id", length = 20)
    private String roleId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", insertable = false, updatable = false)
    private RoleEntity role;

    @Column(name = "crt_dttm", nullable = false)
    private LocalDateTime crtDttm;
    
    
}

