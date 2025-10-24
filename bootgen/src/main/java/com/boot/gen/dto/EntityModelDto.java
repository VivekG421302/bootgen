package com.boot.gen.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EntityModelDto {

    private Long id;
    private ProjectDto project;
    private String entityName;
    private String tableName;
    private String description;
    private Boolean hasAuditFields = false;
    private Boolean softDeleteEnabled = false;
    private LocalDateTime createdAt = LocalDateTime.now();
    private List<FieldModelDto> fields;

}
