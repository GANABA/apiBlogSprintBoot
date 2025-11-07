package com.gnbr.blog.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String nom;

    @Column(nullable = false,  length = 500)
    private String prenom;

    @Column(nullable = false, unique = true,  length = 500)
    private String email;

    @Column(nullable = false,  length = 500)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,  length = 500)
    private Role role = Role.USER;

}
