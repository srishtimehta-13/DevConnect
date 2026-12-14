
package com.devconnect.DevConnect.service;

import java.util.List;
import java.util.Map;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;

public interface ProjectService {

    // Get all projects
    List<ProjectResponseDTO> getAllProjects();

    // Get projects owned by or joined by a developer
    List<ProjectResponseDTO> getAllProjectsForDeveloper(Long developerId);

    // Create a project
    ProjectResponseDTO createProject(CreateProjectRequestDTO requestDTO);

    // Complete update
    ProjectResponseDTO updateProject(
            Long projectId,
            CreateProjectRequestDTO requestDTO
    );

    // Partial update
    ProjectResponseDTO partialUpdateProject(
            Long projectId,
            Map<String, Object> updatedValues
    );

    // Delete a project
    boolean deleteProject(Long projectId);
}
