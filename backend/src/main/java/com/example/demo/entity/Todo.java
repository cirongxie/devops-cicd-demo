package com.example.demo.entity;

import jakarta.persistence.*;

/**
 * 待办事项实体(一张表就够演示用)
 */
@Entity
@Table(name = "todo")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;          // 待办内容

    private Boolean done = false;  // 是否完成

    public Todo() {}

    public Todo(String title) {
        this.title = title;
        this.done = false;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Boolean getDone() { return done; }
    public void setDone(Boolean done) { this.done = done; }
}
