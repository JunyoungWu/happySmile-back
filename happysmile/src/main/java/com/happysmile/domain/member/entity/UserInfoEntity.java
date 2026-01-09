package com.happysmile.domain.member.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tn_user_info")
public class UserInfoEntity {

    @Id
    @Column(name = "user_id", length = 20)
    private String userId;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @Column(name = "user_nm", length = 50, nullable = false)
    private String userNm;

    @Column(name = "email", length = 100, nullable = false)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "birth_dt")
    private LocalDate birthDt;

    @Column(name = "gender", length = 1)
    private String gender;

    @Column(name = "profile_img_url", length = 255)
    private String profileImgUrl;

    @Column(name = "use_yn", length = 1, nullable = false)
    private String useYn;

    @Column(name = "del_yn", length = 1, nullable = false)
    private String delYn;

    @Column(name = "crt_dttm", nullable = false, updatable = false)
    private LocalDateTime crtDttm;

    @Column(name = "upd_dttm", nullable = false)
    private LocalDateTime updDttm;

}
