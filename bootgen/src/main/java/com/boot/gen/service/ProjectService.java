package com.boot.gen.service;

import com.boot.gen.dto.ProjectDto;
import java.util.List;

public interface ProjectService {
    ProjectDto createProject(ProjectDto projectDto);
    ProjectDto updateProject(Long id, ProjectDto projectDto);
    ProjectDto getProjectById(Long id);
    List<ProjectDto> getAllProjects();
    void deleteProject(Long id);
}