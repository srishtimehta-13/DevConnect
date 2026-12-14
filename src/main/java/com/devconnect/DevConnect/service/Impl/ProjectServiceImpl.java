
package com.devconnect.DevConnect.service.Impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectStatus;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;

    public ProjectServiceImpl(
            ProjectRepository projectRepository,
            DeveloperRepository developerRepository) {

        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
    }

    // 1. Get all projects
    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getAllProjects() {

        return projectRepository.findAll()
                .stream()
                .map(ProjectResponseDTO::from)
                .collect(Collectors.toList());
    }

    // 2. Get all projects for a developer
    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getAllProjectsForDeveloper(
            Long developerId) {

        return projectRepository.findAllByDeveloperId(developerId)
                .stream()
                .map(ProjectResponseDTO::from)
                .collect(Collectors.toList());
    }

    // 3. Create project
    @Override
    @Transactional
    public ProjectResponseDTO createProject(
            CreateProjectRequestDTO requestDTO) {

        Developer owner = developerRepository.findById(
                requestDTO.getOwnerId()
        ).orElse(null);

        if (owner == null) {
            return null;
        }

        Project project = new Project();

        project.setTitle(requestDTO.getTitle());
        project.setDescription(requestDTO.getDescription());
        project.setStatus(requestDTO.getStatus());
        project.setOwner(owner);

        Project savedProject = projectRepository.save(project);

        return ProjectResponseDTO.from(savedProject);
    }

    // 4. Complete update (PUT)
    @Override
    @Transactional
    public ProjectResponseDTO updateProject(
            Long projectId,
            CreateProjectRequestDTO requestDTO) {

        Project project = projectRepository.findById(
                projectId
        ).orElse(null);

        if (project == null) {
            return null;
        }

        Developer owner = developerRepository.findById(
                requestDTO.getOwnerId()
        ).orElse(null);

        if (owner == null) {
            return null;
        }

        project.setTitle(requestDTO.getTitle());
        project.setDescription(requestDTO.getDescription());
        project.setStatus(requestDTO.getStatus());
        project.setOwner(owner);

        Project updatedProject = projectRepository.save(project);

        return ProjectResponseDTO.from(updatedProject);
    }

    // 5. Partial update (PATCH)
    @Override
    @Transactional
    public ProjectResponseDTO partialUpdateProject(
            Long projectId,
            Map<String, Object> updatedValues) {

        Project project = projectRepository.findById(
                projectId
        ).orElse(null);

        if (project == null) {
            return null;
        }

        for (Map.Entry<String, Object> entry : updatedValues.entrySet()) {

            String key = entry.getKey();
            Object value = entry.getValue();

            switch (key) {

                case "title":
                    if (!(value instanceof String) ||
                            ((String) value).isBlank()) {
                        throw new IllegalArgumentException(
                                "Title must not be blank"
                        );
                    }
                    project.setTitle((String) value);
                    break;

                case "description":
                    if (!(value instanceof String) ||
                            ((String) value).isBlank()) {
                        throw new IllegalArgumentException(
                                "Description must not be blank"
                        );
                    }
                    project.setDescription((String) value);
                    break;

                case "status":
                    if (value instanceof String) {
                        project.setStatus(
                                ProjectStatus.valueOf((String) value)
                        );
                    } else if (value instanceof ProjectStatus) {
                        project.setStatus((ProjectStatus) value);
                    } else {
                        throw new IllegalArgumentException(
                                "Invalid project status"
                        );
                    }
                    break;

                case "ownerId":
                    if (!(value instanceof Number)) {
                        throw new IllegalArgumentException(
                                "ownerId must be a number"
                        );
                    }

                    Long ownerId = ((Number) value).longValue();

                    Developer owner = developerRepository.findById(
                            ownerId
                    ).orElse(null);

                    if (owner == null) {
                        return null;
                    }

                    project.setOwner(owner);
                    break;

                default:
                    throw new IllegalArgumentException(
                            "Invalid field: " + key
                    );
            }
        }

        Project updatedProject = projectRepository.save(project);

        return ProjectResponseDTO.from(updatedProject);
    }

    // 6. Delete project
    @Override
    @Transactional
    public boolean deleteProject(Long projectId) {

        if (!projectRepository.existsById(projectId)) {
            return false;
        }

        projectRepository.deleteById(projectId);

        return true;
    }
}
