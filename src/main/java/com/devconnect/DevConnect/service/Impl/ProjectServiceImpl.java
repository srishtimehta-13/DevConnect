package com.devconnect.DevConnect.service.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ConcurrentHashMap<Long, Project> projectStore =
            new ConcurrentHashMap<>();

    private final AtomicLong idCounter = new AtomicLong(1);

    // 1. Get all projects
    @Override
    public List<Project> getAllProjects() {
        return new ArrayList<>(projectStore.values());
    }

    // 2. Get all projects for a particular developer
    @Override
    public List<Project> getAllProjectsForDeveloper(Long developerId) {

        List<Project> result = new ArrayList<>();

        for (Project project : projectStore.values()) {

            if (project.getDeveloperId() != null &&
                project.getDeveloperId().equals(developerId)) {

                result.add(project);
            }
        }

        return result;
    }

    // 3. Create project
    @Override
    public Project createProject(Project project) {

        Long id = idCounter.getAndIncrement();

        project.setId(id);

        projectStore.put(id, project);

        return project;
    }

    // 4. Complete update (PUT)
    @Override
    public Project updateProject(Long projectId, Project newProject) {

        if (!projectStore.containsKey(projectId)) {
            return null;
        }

        newProject.setId(projectId);

        Project existingProject = projectStore.get(projectId);

        // Preserve original creation time
        newProject.setCreatedAt(existingProject.getCreatedAt());

        projectStore.put(projectId, newProject);

        return newProject;
    }

    // 5. Partial update (PATCH)
    @Override
    public Project partialUpdateProject(Long projectId, Project updatedData) {

        Project existingProject = projectStore.get(projectId);

        if (existingProject == null) {
            return null;
        }

        if (updatedData.getTitle() != null) {
            existingProject.setTitle(updatedData.getTitle());
        }

        if (updatedData.getDescription() != null) {
            existingProject.setDescription(updatedData.getDescription());
        }

        if (updatedData.getTechnologies() != null &&
            !updatedData.getTechnologies().isEmpty()) {

            existingProject.setTechnologies(updatedData.getTechnologies());
        }

        if (updatedData.getGithubURL() != null) {
            existingProject.setGithubURL(updatedData.getGithubURL());
        }

        if (updatedData.getLiveURL() != null) {
            existingProject.setLiveURL(updatedData.getLiveURL());
        }

        if (updatedData.getDeveloperId() != null) {
            existingProject.setDeveloperId(updatedData.getDeveloperId());
        }

        return existingProject;
    }

    // 6. Delete project
    @Override
    public boolean deleteProject(Long projectId) {

        return projectStore.remove(projectId) != null;
    }
}
