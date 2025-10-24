package com.boot.gen.serviceImpl;

import com.boot.gen.dto.FieldModelDto;
import com.boot.gen.mapper.FieldModelMapper;
import com.boot.gen.model.EntityModel;
import com.boot.gen.model.FieldModel;
import com.boot.gen.repository.EntityModelRepo;
import com.boot.gen.repository.FieldModelRepo;
import com.boot.gen.service.FieldModelService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class FieldModelServiceImpl implements FieldModelService {

    private final FieldModelRepo fieldRepository;
    private final EntityModelRepo entityRepository;
    private final FieldModelMapper fieldModelMapper;

    public FieldModelServiceImpl(FieldModelRepo fieldRepository,
                                 EntityModelRepo entityRepository,
                                 FieldModelMapper fieldModelMapper) {
        this.fieldRepository = fieldRepository;
        this.entityRepository = entityRepository;
        this.fieldModelMapper = fieldModelMapper;
    }

    @Override
    public FieldModelDto createField(Long entityId, FieldModelDto fieldDto) {
        EntityModel entity = entityRepository.findById(entityId)
                .orElseThrow(() -> new RuntimeException("Entity not found with ID: " + entityId));

        FieldModel field = fieldModelMapper.toEntity(fieldDto);
        field.setEntity(entity);

        return fieldModelMapper.toDto(fieldRepository.save(field));
    }

    @Override
    public FieldModelDto updateField(Long id, FieldModelDto fieldDto) {
        FieldModel existing = fieldRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Field not found with ID: " + id));

        FieldModel updated = fieldModelMapper.toEntity(fieldDto);
        updated.setId(existing.getId());
        updated.setEntity(existing.getEntity());

        return fieldModelMapper.toDto(fieldRepository.save(updated));
    }

    @Override
    public FieldModelDto getFieldById(Long id) {
        FieldModel field = fieldRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Field not found with ID: " + id));
        return fieldModelMapper.toDto(field);
    }

    @Override
    public List<FieldModelDto> getFieldsByEntity(Long entityId) {
        return fieldRepository.findByEntityId(entityId)
                .stream()
                .map(f -> fieldModelMapper.toDto(f))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteField(Long id) {
        fieldRepository.deleteById(id);
    }
}
