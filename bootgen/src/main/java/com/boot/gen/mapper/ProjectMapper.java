package com.boot.gen.mapper;

import com.boot.gen.dto.EntityModelDto;
import com.boot.gen.dto.ProjectDto;
import com.boot.gen.model.EntityModel;
import com.boot.gen.model.Project;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProjectMapper {

    private final EntityModelMapper entityModelMapper;

    public ProjectMapper(EntityModelMapper entityModelMapper) {
        this.entityModelMapper = entityModelMapper;
    }

    public ProjectDto toDto(Project project, boolean includeEntities) {
        if (project == null) return null;

        ProjectDto dto = new ProjectDto();
        dto.setId(project.getId());
        dto.setProjectName(project.getProjectName());
        dto.setBasePackage(project.getBasePackage());
        dto.setProjectDescription(project.getProjectDescription());
        dto.setDbType(project.getDbType());
        dto.setDbHost(project.getDbHost());
        dto.setDbPort(project.getDbPort());
        dto.setDbName(project.getDbName());
        dto.setDbUsername(project.getDbUsername());
        dto.setDbPassword(project.getDbPassword());
        dto.setUseJwtSecurity(project.getUseJwtSecurity());
        dto.setStatus(project.getStatus());
        dto.setOutputPath(project.getOutputPath());
        dto.setCreatedAt(project.getCreatedAt());
        dto.setUpdatedAt(project.getUpdatedAt());

        if (includeEntities && project.getEntities() != null) {
            List<EntityModelDto> entityDtos = project.getEntities()
                    .stream()
                    .map(e -> entityModelMapper.toDto(e, true)) // ✅ Lambda instead of method ref
                    .collect(Collectors.toList());
            dto.setEntities(entityDtos);
        }

        return dto;
    }

    public Project toEntity(ProjectDto dto, boolean includeEntities) {
        if (dto == null) return null;

        Project project = new Project();
        project.setId(dto.getId());
        project.setProjectName(dto.getProjectName());
        project.setBasePackage(dto.getBasePackage());
        project.setProjectDescription(dto.getProjectDescription());
        project.setDbType(dto.getDbType());
        project.setDbHost(dto.getDbHost());
        project.setDbPort(dto.getDbPort());
        project.setDbName(dto.getDbName());
        project.setDbUsername(dto.getDbUsername());
        project.setDbPassword(dto.getDbPassword());
        project.setUseJwtSecurity(dto.getUseJwtSecurity());
        project.setStatus(dto.getStatus());
        project.setOutputPath(dto.getOutputPath());
        project.setCreatedAt(dto.getCreatedAt());
        project.setUpdatedAt(dto.getUpdatedAt());

        if (includeEntities && dto.getEntities() != null) {
            List<EntityModel> entities = dto.getEntities()
                    .stream()
                    .map(e -> entityModelMapper.toEntity(e, true)) // ✅ Lambda fixes type error
                    .collect(Collectors.toList());
            entities.forEach(e -> e.setProject(project));
            project.setEntities(entities);
        }

        return project;
    }
}
