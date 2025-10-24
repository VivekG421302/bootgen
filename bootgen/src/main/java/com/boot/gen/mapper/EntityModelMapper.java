package com.boot.gen.mapper;

import com.boot.gen.dto.EntityModelDto;
import com.boot.gen.dto.FieldModelDto;
import com.boot.gen.model.EntityModel;
import com.boot.gen.model.FieldModel;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EntityModelMapper {

    private final FieldModelMapper fieldModelMapper;

    public EntityModelMapper(FieldModelMapper fieldModelMapper) {
        this.fieldModelMapper = fieldModelMapper;
    }

    public EntityModelDto toDto(EntityModel model, boolean includeFields) {
        if (model == null) return null;

        EntityModelDto dto = new EntityModelDto();
        dto.setId(model.getId());
        dto.setEntityName(model.getEntityName());
        dto.setTableName(model.getTableName());
        dto.setDescription(model.getDescription());
        dto.setHasAuditFields(model.getHasAuditFields());
        dto.setSoftDeleteEnabled(model.getSoftDeleteEnabled());
        dto.setCreatedAt(model.getCreatedAt());

        if (includeFields && model.getFields() != null) {
            List<FieldModelDto> fieldDtos = model.getFields()
                    .stream()
                    .map(fieldModelMapper::toDto) // ✅ Lambda fixes type inference
                    .collect(Collectors.toList());
            dto.setFields(fieldDtos);
        }
        // Avoid recursive project mapping here
        return dto;
    }

    public EntityModel toEntity(EntityModelDto dto, boolean includeFields) {
        if (dto == null) return null;

        EntityModel model = new EntityModel();
        model.setId(dto.getId());
        model.setEntityName(dto.getEntityName());
        model.setTableName(dto.getTableName());
        model.setDescription(dto.getDescription());
        model.setHasAuditFields(dto.getHasAuditFields());
        model.setSoftDeleteEnabled(dto.getSoftDeleteEnabled());
        model.setCreatedAt(dto.getCreatedAt());

        if (includeFields && dto.getFields() != null) {
            List<FieldModel> fields = dto.getFields()
                    .stream()
                    .map(fieldModelMapper::toEntity) // ✅ fixed type mismatch
                    .collect(Collectors.toList());
            fields.forEach(f -> f.setEntity(model));
            model.setFields(fields);
        }

        return model;
    }
}
