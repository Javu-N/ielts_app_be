package com.invidual.ielts_app.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 255)
    private String email;

    @Column(unique = true, length = 20)
    private String phone;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(name = "social_id", length = 255)
    private String socialId;

    @Column(nullable = false, length = 20)
    private String role; // student | teacher | admin

    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "current_level", length = 50)
    private String currentLevel;

    @Column(name = "target_score")
    private Integer targetScore;

    @Column(name = "profile_created_at")
    private LocalDateTime profileCreatedAt = LocalDateTime.now();

    // getters, setters
}
