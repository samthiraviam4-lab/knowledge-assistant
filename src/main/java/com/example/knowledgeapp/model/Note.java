package com.example.knowledgeapp.model;

import jakarta.persistence.*;

@Entity
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String content;

    @Column(columnDefinition = "TEXT")
    private String summary;

    private Long userId;

    public Long getId() { return id; }
    public String getContent() { return content; }
    public String getSummary() { return summary; }
    public Long getUserId() { return userId; }

    public void setId(Long id) { this.id = id; }
    public void setContent(String content) { this.content = content; }
    public void setSummary(String summary) { this.summary = summary; }
    public void setUserId(Long userId) { this.userId = userId; }
}