
package com.devconnect.DevConnect.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    // Constructor injection
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // 1. GET all projects
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {

        List<Project> projects = projectService.getAllProjects();

        return ResponseEntity.ok(projects);
    }

    // 2. GET all projects for a developer
    @GetMapping("/developer/{developerId}")
    public ResponseEntity<List<Project>> getAllProjectsForDeveloper(
            @PathVariable Long developerId) {

        List<Project> projects =
                projectService.getAllProjectsForDeveloper(developerId);

        return ResponseEntity.ok(projects);
    }

    // 3. CREATE project
    @PostMapping
    public ResponseEntity<Project> createProject(
            @RequestBody Project project) {

        Project createdProject = projectService.createProject(project);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdProject);
    }

    // 4. COMPLETE UPDATE (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(
            @PathVariable Long id,
            @RequestBody Project project) {

        Project updatedProject =
                projectService.updateProject(id, project);

        if (updatedProject == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedProject);
    }

    // 5. PARTIAL UPDATE (PATCH)
    @PatchMapping("/{id}")
    public ResponseEntity<Project> partialUpdateProject(
            @PathVariable Long id,
            @RequestBody Project project) {

        Project updatedProject =
                projectService.partialUpdateProject(id, project);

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
