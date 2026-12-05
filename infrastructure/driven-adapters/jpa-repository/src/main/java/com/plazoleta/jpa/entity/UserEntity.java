package com.plazoleta.jpa.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserEntity {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Size(min = 2, max = 50)
    private String surname;

    @Column(unique = true, nullable = false, length = 20)
    private String dniNumber;

    @Column(nullable = false)
    private String phone;

    private LocalDate birthdate;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;
    @ManyToOne
    @JoinColumn(name = "id_role", nullable = false)
    private RoleEntity role;
}
