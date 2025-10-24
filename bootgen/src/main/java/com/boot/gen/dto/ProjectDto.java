package com.boot.gen.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectDto {

    private Long id;
    private String projectName; //Name
    private String basePackage; //Package
    private String projectDescription; //Description
    private String dbType; // e.g., MYSQL, POSTGRESQL
    private String dbHost; //
    private Integer dbPort;
    private String dbName;
    private String dbUsername;
    private String dbPassword; // optionally encrypted
    private Boolean useJwtSecurity = false;
    private String status; // DRAFT, GENERATED, FAILED
    private String outputPath;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
    private List<EntityModelDto> entities;

}
