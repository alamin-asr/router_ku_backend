package com.ku.router.entity;

import com.ku.router.entity.enums.Role;
import jakarta.persistence.*;
import jakarta.persistence.Id;

import lombok.*;

import java.time.LocalDate;

@Entity @Table(name = "users")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User extends Auditable<String>{
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "users_id_gen")
    @SequenceGenerator(name = "users_id_gen", sequenceName = "users_id_seq", allocationSize = 1)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;
    private String email;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;
    private String  department;
    private String batch;
    private String phone;
    private String bio;
    @Builder.Default
    private Boolean isActive=true;
    @Builder.Default
    private Boolean emailVerified=false;
    @Builder.Default
    private LocalDate joinedDate=LocalDate.now() ;
    private LocalDate lastLoginDate;
    @Builder.Default
    private Integer tokenVersion = 0;

}
