package com.boot.gen.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Spring Boot project configuration in the generator.
 * Each field corresponds to a configurable aspect of the project.
 */
@Entity
@Table(name = "projects")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Project {

    /** Primary key for the project entity */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id = 0L;

    /** Name of the project (used for folder and artifact names) */
    @Column(name = "project_name", nullable = false, unique = true)
    @Builder.Default
    private String projectName = "MySpringBootApp";

    /** Base package for generated Java classes */
    @Column(name = "base_package", nullable = false)
    @Builder.Default
    private String basePackage = "com.example";

    /** Optional description of the project */
    @Column(name = "project_description")
    @Builder.Default
    private String projectDescription = "A generated Spring Boot project.";

    /** Database type used for the project (MYSQL, POSTGRESQL, H2, etc.) */
    @Column(name = "db_type", nullable = false)
    @Builder.Default
    private String dbType = "MYSQL";

    /** Database host (default: localhost) */
    @Column(name = "db_host")
    @Builder.Default
    private String dbHost = "localhost";

    /** Database port (default: 3306 for MySQL) */
    @Column(name = "db_port")
    @Builder.Default
    private Integer dbPort = 3306;

    /** Database name for the project */
    @Column(name = "db_name")
    @Builder.Default
    private String dbName = "bootgen";

    /** Database username */
    @Column(name = "db_username")
    @Builder.Default
    private String dbUsername = "root";

    /** Database password (can be encrypted later) */
    @Column(name = "db_password")
    @Builder.Default
    private String dbPassword = "root";

    /** Whether JWT security should be used for this project */
    @Column(name = "use_jwt_security")
    @Builder.Default
    private Boolean useJwtSecurity = false;

    /** Status of the project generation process (DRAFT, GENERATED, FAILED) */
    @Column(name = "status")
    @Builder.Default
    private String status = "DRAFT";

    /** Output path where the generated project files are stored */
    @Column(name = "output_path")
    @Builder.Default
    private String outputPath = "workspace/";

    /** Timestamp when the project was created */
    @Column(name = "created_at")
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    /** Timestamp when the project was last updated */
    @Column(name = "updated_at")
    @Builder.Default
    private LocalDateTime updatedAt = LocalDateTime.now();

    /** List of entities (tables) associated with this project */
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<EntityModel> entities = new ArrayList<>();
}
