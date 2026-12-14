
package com.devconnect.DevConnect.service;

import java.util.List;
import java.util.Map;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;

public interface DeveloperService {

    // Get all developers
    List<DeveloperResponseDTO> getAllDevelopers();

    // Get one developer using ID
    DeveloperResponseDTO getDeveloperByID(Long developerId);

    // Search developers by skill
    List<DeveloperResponseDTO> getDevelopersBySkill(String skill);

    // Create a developer
    DeveloperResponseDTO addDeveloper(CreateDeveloperRequestDTO requestDTO);

    // Replace all editable developer details
    DeveloperResponseDTO replaceDeveloper(
            Long developerId,
            CreateDeveloperRequestDTO requestDTO
    );

    // Partially update developer details
    DeveloperResponseDTO updateDeveloper(
            Long developerId,
            Map<String, Object> updatedValues
    );
}
