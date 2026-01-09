package com.happysmile.domain.member.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tn_role")
public class RoleEntity {

    @Id
    @Column(name = "role_id", length = 20, nullable = false)
    private String roleId;

    @Column(name = "role_nm", length = 50, nullable = false)
    private String roleNm;

    @Column(name = "role_desc", length = 255)
    private String roleDesc;

    @Column(name = "use_yn", length = 1, nullable = false)
    private String useYn;

    @Column(name = "crt_dttm", nullable = false, updatable = false)
    private LocalDateTime crtDttm;

    @Column(name = "upd_dttm", nullable = false)
    private LocalDateTime updDttm;

    @OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
    private Set<UserRoleEntity> userRoles = new HashSet<>();

    // getters / setters
}
