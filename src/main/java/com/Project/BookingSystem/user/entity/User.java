package com.Project.BookingSystem.user.entity;

import com.Project.BookingSystem.audit.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "Users")
@Getter
@Setter
public class User extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String name;

    @Column(
            nullable = false,
            unique=true
    )
    private String email;
}
