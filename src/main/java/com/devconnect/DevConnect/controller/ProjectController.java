
package com.devconnect.DevConnect.controller;

import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.service.ProjectService;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // 1. GET all projects
    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>> getAllProjects() {

        List<ProjectResponseDTO> projects =
                projectService.getAllProjects();

        return ResponseEntity.ok(projects);
    }

    // 2. GET projects for a developer
    @GetMapping("/developer/{developerId}")
    public ResponseEntity<List<ProjectResponseDTO>>
            getAllProjectsForDeveloper(
                    @PathVariable Long developerId) {

        List<ProjectResponseDTO> projects =
                projectService.getAllProjectsForDeveloper(developerId);

        return ResponseEntity.ok(projects);
    }

    // 3. CREATE project
    @PostMapping
    public ResponseEntity<ProjectResponseDTO> createProject(
            @Valid @RequestBody CreateProjectRequestDTO requestDTO) {

        ProjectResponseDTO createdProject =
                projectService.createProject(requestDTO);

        if (createdProject == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdProject);
    }

    // 4. COMPLETE UPDATE (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> updateProject(
            @PathVariable Long id,
            @Valid @RequestBody CreateProjectRequestDTO requestDTO) {

        ProjectResponseDTO updatedProject =
                projectService.updateProject(id, requestDTO);

        if (updatedProject == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedProject);
    }

    // 5. PARTIAL UPDATE (PATCH)
    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> partialUpdateProject(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updatedValues) {

        if (updatedValues == null || updatedValues.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        ProjectResponseDTO updatedProject =
                projectService.partialUpdateProject(id, updatedValues);

        if (updatedProject == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedProject);
    }

    // 6. DELETE project
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(
            @PathVariable Long id) {

        boolean deleted = projectService.deleteProject(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
