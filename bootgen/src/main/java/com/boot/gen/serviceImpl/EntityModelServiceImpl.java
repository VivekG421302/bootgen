package com.boot.gen.serviceImpl;

import com.boot.gen.dto.EntityModelDto;
import com.boot.gen.mapper.EntityModelMapper;
import com.boot.gen.model.EntityModel;
import com.boot.gen.model.Project;
import com.boot.gen.repository.EntityModelRepo;
import com.boot.gen.repository.ProjectRepo;
import com.boot.gen.service.EntityModelService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EntityModelServiceImpl implements EntityModelService {

    private final EntityModelRepo entityRepository;
    private final ProjectRepo projectRepository;
    private final EntityModelMapper entityModelMapper;

    public EntityModelServiceImpl(EntityModelRepo entityRepository,
                                  ProjectRepo projectRepository,
                                  EntityModelMapper entityModelMapper) {
        this.entityRepository = entityRepository;
        this.projectRepository = projectRepository;
        this.entityModelMapper = entityModelMapper;
    }

    @Override
    public EntityModelDto createEntity(Long projectId, EntityModelDto entityDto) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + projectId));

        EntityModel entity = entityModelMapper.toEntity(entityDto, true);
        entity.setProject(project);

        return entityModelMapper.toDto(entityRepository.save(entity), true);
    }

    @Override
    public EntityModelDto updateEntity(Long id, EntityModelDto entityDto) {
        EntityModel existing = entityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entity not found with ID: " + id));

        EntityModel updated = entityModelMapper.toEntity(entityDto, true);
        updated.setId(existing.getId());
        updated.setProject(existing.getProject());

        return entityModelMapper.toDto(entityRepository.save(updated), true);
    }

    @Override
    public EntityModelDto getEntityById(Long id) {
        EntityModel entity = entityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entity not found with ID: " + id));
        return entityModelMapper.toDto(entity, true);
    }

    @Override
    public List<EntityModelDto> getEntitiesByProject(Long projectId) {
        return entityRepository.findByProjectId(projectId)
                .stream()
                .map(e -> entityModelMapper.toDto(e, false))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteEntity(Long id) {
        entityRepository.deleteById(id);
    }
}
