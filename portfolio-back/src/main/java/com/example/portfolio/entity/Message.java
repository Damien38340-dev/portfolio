package com.example.portfolio.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String sender;
    private String recipient;
    private String content;
    private LocalDateTime sendAt;

    @PrePersist
    protected void onCreate() {
        this.sendAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.sendAt = LocalDateTime.now();
    }

}