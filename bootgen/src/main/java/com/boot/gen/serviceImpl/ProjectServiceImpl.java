package com.boot.gen.serviceImpl;

import com.boot.gen.dto.ProjectDto;
import com.boot.gen.mapper.ProjectMapper;
import com.boot.gen.model.Project;
import com.boot.gen.repository.ProjectRepo;
import com.boot.gen.service.ProjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepo projectRepository;
    private final ProjectMapper projectMapper;

    public ProjectServiceImpl(ProjectRepo projectRepository, ProjectMapper projectMapper) {
        this.projectRepository = projectRepository;
        this.projectMapper = projectMapper;
    }

    @Override
    public ProjectDto createProject(ProjectDto projectDto) {
        Project project = projectMapper.toEntity(projectDto, true);
        return projectMapper.toDto(projectRepository.save(project), true);
    }

    @Override
    public ProjectDto updateProject(Long id, ProjectDto projectDto) {
        Project existing = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + id));
        Project updated = projectMapper.toEntity(projectDto, true);
        updated.setId(existing.getId());
        return projectMapper.toDto(projectRepository.save(updated), true);
    }

    @Override
    public ProjectDto getProjectById(Long id) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + id));
        return projectMapper.toDto(project, true);
    }

    @Override
    public List<ProjectDto> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(p -> projectMapper.toDto(p, false))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }
}
