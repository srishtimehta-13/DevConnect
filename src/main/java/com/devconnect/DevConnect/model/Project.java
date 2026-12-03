
package com.devconnect.DevConnect.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Project {

    private Long id;
    private String title;
    private String description;
    private List<String> technologies = new ArrayList<>();
    private String githubURL;
    private String liveURL;
    private Long developerId;
    private LocalDateTime createdAt;

    public Project() {
        this.createdAt = LocalDateTime.now();
        this.technologies = new ArrayList<>();
    }

    public Project(Long id, String title, String description,
                   List<String> technologies, String githubURL,
                   String liveURL, Long developerId) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.technologies = technologies == null
                ? new ArrayList<>()
                : new ArrayList<>(technologies);
        this.githubURL = githubURL;
        this.liveURL = liveURL;
        this.developerId = developerId;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getTechnologies() {
        return technologies;
    }

    public void setTechnologies(List<String> technologies) {
        this.technologies = technologies == null
                ? new ArrayList<>()
                : new ArrayList<>(technologies);
    }

    public String getGithubURL() {
        return githubURL;
    }

    public void setGithubURL(String githubURL) {
        this.githubURL = githubURL;
    }

    public String getLiveURL() {
        return liveURL;
    }

    public void setLiveURL(String liveURL) {
        this.liveURL = liveURL;
    }

    public Long getDeveloperId() {
        return developerId;
    }

    public void setDeveloperId(Long developerId) {
        this.developerId = developerId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
