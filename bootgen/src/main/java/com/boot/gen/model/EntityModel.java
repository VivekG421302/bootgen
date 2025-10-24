package com.boot.gen.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "entities")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EntityModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    @ToString.Exclude
    private Project project;

    @Column(name = "entity_name", nullable = false)
    private String entityName;

    @Column(name = "table_name")
    private String tableName;

    @Column(name = "description")
    private String description;

    @Column(name = "has_audit_fields")
    private Boolean hasAuditFields = false;

    @Column(name = "is_soft_delete_enabled")
    private Boolean softDeleteEnabled = false;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "entity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FieldModel> fields;
}
