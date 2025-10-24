package com.boot.gen.service;

import com.boot.gen.dto.FieldModelDto;
import java.util.List;

public interface FieldModelService {
    FieldModelDto createField(Long entityId, FieldModelDto fieldDto);
    FieldModelDto updateField(Long id, FieldModelDto fieldDto);
    FieldModelDto getFieldById(Long id);
    List<FieldModelDto> getFieldsByEntity(Long entityId);
    void deleteField(Long id);
}
