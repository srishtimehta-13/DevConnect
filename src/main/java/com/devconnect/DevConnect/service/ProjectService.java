
package com.devconnect.DevConnect.service;

import java.util.List;

import com.devconnect.DevConnect.model.Project;

public interface ProjectService {

    // Get all projects
    List<Project> getAllProjects();

    // Get all projects of a particular developer
    List<Project> getAllProjectsForDeveloper(Long developerId);

    // Create a project
    Project createProject(Project project);

    // Complete update
    Project updateProject(Long projectId, Project project);

    // Partial update
    Project partialUpdateProject(Long projectId, Project project);

    // Delete a project
    boolean deleteProject(Long projectId);
}
