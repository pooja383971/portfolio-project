package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String githubLink;

    public Project() {
    }

    public Project(Long id, String title, String description, String githubLink) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.githubLink = githubLink;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getGithubLink() {
        return githubLink;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setGithubLink(String githubLink) {
        this.githubLink = githubLink;
    }
}