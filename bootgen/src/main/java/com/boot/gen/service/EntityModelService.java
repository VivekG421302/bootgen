package com.boot.gen.service;

import com.boot.gen.dto.EntityModelDto;
import java.util.List;

public interface EntityModelService {
    EntityModelDto createEntity(Long projectId, EntityModelDto entityDto);
    EntityModelDto updateEntity(Long id, EntityModelDto entityDto);
    EntityModelDto getEntityById(Long id);
    List<EntityModelDto> getEntitiesByProject(Long projectId);
    void deleteEntity(Long id);
}
