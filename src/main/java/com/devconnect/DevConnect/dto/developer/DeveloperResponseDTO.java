package com.devconnect.DevConnect.dto.developer;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.devconnect.DevConnect.model.Developer;

public class DeveloperResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String bio;
    private Double yearsOfExperience;
    private String githubUrl;
    private String linkedinUrl;
    private List<String> skills;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String city;

    // Converts Developer entity into DeveloperResponseDTO
    public static DeveloperResponseDTO from(Developer developer) {

        DeveloperResponseDTO response = new DeveloperResponseDTO();

        response.id = developer.getDeveloperId();
        response.name = developer.getName();
        response.email = developer.getEmail();
        response.bio = developer.getBio();
        response.yearsOfExperience = developer.getYearsOfExperience();
        response.githubUrl = developer.getGithubInURL();
        response.linkedinUrl = developer.getLinkedInURL();
        response.city = developer.getCity();

        if (developer.getSkills() != null) {
            response.skills = developer.getSkills()
                    .stream()
                    .map(skill -> skill.getName())
                    .sorted()
                    .collect(Collectors.toList());
        } else {
            response.skills = List.of();
        }

        response.createdAt = developer.getCreatedAt();
        response.updatedAt = developer.getUpdatedAt();

        return response;
    }

    // Getters for JSON serialization
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getBio() {
        return bio;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public String getLinkedinUrl() {
        return linkedinUrl;
    }

    public List<String> getSkills() {
        return skills;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public String getCity() {
        return city;
    }
}
