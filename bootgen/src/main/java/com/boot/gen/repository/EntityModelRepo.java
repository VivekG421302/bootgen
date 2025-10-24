package com.boot.gen.repository;

import com.boot.gen.model.EntityModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EntityModelRepo extends JpaRepository<EntityModel, Long> {
    List<EntityModel> findByProjectId(Long projectId);
}
