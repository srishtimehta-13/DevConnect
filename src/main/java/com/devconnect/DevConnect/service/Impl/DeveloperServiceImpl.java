
package com.devconnect.DevConnect.service.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;

import jakarta.transaction.Transactional;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public DeveloperServiceImpl(
            DeveloperRepository developerRepository,
            SkillRepository skillRepository) {

        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    // Find existing skills or create new ones
    private List<Skill> getOrCreateSkills(List<String> skillNames) {

        List<Skill> skills = new ArrayList<>();

        if (skillNames == null) {
            return skills;
        }

        for (String name : skillNames) {

            if (name == null || name.isBlank()) {
                continue;
            }

            String skillName = name.trim();

            Skill skill = skillRepository
                    .findByNameIgnoreCase(skillName)
                    .orElseGet(() -> skillRepository.save(
                            new Skill(skillName, "General")));

            boolean alreadyAdded = skills.stream()
                    .anyMatch(existing ->
                            existing.getName().equalsIgnoreCase(skill.getName()));

            if (!alreadyAdded) {
                skills.add(skill);
            }
        }

        return skills;
    }

    // Get all developers
    @Override
    @Transactional
    public List<DeveloperResponseDTO> getAllDevelopers() {

        return developerRepository.findAll()
                .stream()
                .map(DeveloperResponseDTO::from)
                .collect(Collectors.toList());
    }

    // Get developer by ID
    @Override
    @Transactional
    public DeveloperResponseDTO getDeveloperByID(Long developerId) {

        Optional<Developer> developer =
                developerRepository.findById(developerId);

        return developer
                .map(DeveloperResponseDTO::from)
                .orElse(null);
    }

    // Search developers by skill
    @Override
    @Transactional
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {

        return developerRepository.findDevelopersBySkill(skill)
                .stream()
                .map(DeveloperResponseDTO::from)
                .collect(Collectors.toList());
    }

    // Create developer
    @Override
    @Transactional
    public DeveloperResponseDTO addDeveloper(
            CreateDeveloperRequestDTO requestDTO) {

        if (developerRepository.findByEmailOrPhoneNumber(
                requestDTO.getEmail(),
                requestDTO.getPhoneNumber()).isPresent()) {
            return null;
        }

        Developer developer = new Developer();

        developer.setName(requestDTO.getName());
        developer.setEmail(requestDTO.getEmail());
        developer.setPhoneNumber(requestDTO.getPhoneNumber());
        developer.setBio(requestDTO.getBio());
        developer.setCity(requestDTO.getCity());
        developer.setYearsOfExperience(requestDTO.getYearsOfExperience());
        developer.setGithubInURL(requestDTO.getGitHubUrl());
        developer.setLinkedInURL(requestDTO.getLinkedInUrl());

        developer.setSkills(getOrCreateSkills(requestDTO.getSkills()));

        Developer savedDeveloper = developerRepository.save(developer);

        return DeveloperResponseDTO.from(savedDeveloper);
    }

    // Replace developer details
    @Override
    @Transactional
    public DeveloperResponseDTO replaceDeveloper(
            Long developerId,
            CreateDeveloperRequestDTO requestDTO) {

        Optional<Developer> optionalDeveloper =
                developerRepository.findById(developerId);

        if (optionalDeveloper.isEmpty()) {
            return null;
        }

        Developer developer = optionalDeveloper.get();

        Optional<Developer> duplicate =
                developerRepository.findByEmailOrPhoneNumber(
                        requestDTO.getEmail(),
                        requestDTO.getPhoneNumber());

        if (duplicate.isPresent()
                && !duplicate.get().getDeveloperId().equals(developerId)) {
            return null;
        }

        developer.setName(requestDTO.getName());
        developer.setEmail(requestDTO.getEmail());
        developer.setPhoneNumber(requestDTO.getPhoneNumber());
        developer.setBio(requestDTO.getBio());
        developer.setCity(requestDTO.getCity());
        developer.setYearsOfExperience(requestDTO.getYearsOfExperience());
        developer.setGithubInURL(requestDTO.getGitHubUrl());
        developer.setLinkedInURL(requestDTO.getLinkedInUrl());

        developer.setSkills(getOrCreateSkills(requestDTO.getSkills()));

        Developer savedDeveloper = developerRepository.save(developer);

        return DeveloperResponseDTO.from(savedDeveloper);
    }

    // Partially update developer details
    @Override
    @Transactional
    public DeveloperResponseDTO updateDeveloper(
            Long developerId,
            Map<String, Object> updatedValues) {

        Optional<Developer> optionalDeveloper =
                developerRepository.findById(developerId);

        if (optionalDeveloper.isEmpty()) {
            return null;
        }

        Developer developer = optionalDeveloper.get();

        for (Map.Entry<String, Object> entry : updatedValues.entrySet()) {

            String key = entry.getKey();
            Object value = entry.getValue();

            switch (key) {

                case "name":
                    developer.setName((String) value);
                    break;

                case "email":
                    developer.setEmail((String) value);
                    break;

                case "phoneNumber":
                    developer.setPhoneNumber((String) value);
                    break;

                case "bio":
                    developer.setBio((String) value);
                    break;

                case "city":
                    developer.setCity((String) value);
                    break;

                case "yearsOfExperience":
                    if (!(value instanceof Number)) {
                        throw new IllegalArgumentException(
                                "yearsOfExperience must be a number");
                    }

                    developer.setYearsOfExperience(
                            ((Number) value).doubleValue());
                    break;

                case "gitHubUrl":
                    developer.setGithubInURL((String) value);
                    break;

                case "linkedInUrl":
                    developer.setLinkedInURL((String) value);
                    break;

                case "skills":

                    if (!(value instanceof List<?>)) {
                        throw new IllegalArgumentException(
                                "skills must be a list of strings");
                    }

                    List<String> skillNames = new ArrayList<>();

                    for (Object item : (List<?>) value) {

                        if (!(item instanceof String)) {
                            throw new IllegalArgumentException(
                                    "Each skill must be a string");
                        }

                        skillNames.add((String) item);
                    }

                    developer.setSkills(getOrCreateSkills(skillNames));
                    break;

                default:
                    throw new IllegalArgumentException(
                            "Invalid field: " + key);
            }
        }

        Optional<Developer> duplicate =
                developerRepository.findByEmailOrPhoneNumber(
                        developer.getEmail(),
                        developer.getPhoneNumber());

        if (duplicate.isPresent()
                && !duplicate.get().getDeveloperId().equals(developerId)) {
            return null;
        }

        Developer savedDeveloper = developerRepository.save(developer);

        return DeveloperResponseDTO.from(savedDeveloper);
    }
}
