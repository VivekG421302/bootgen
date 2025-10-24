package com.boot.gen.repository;

import com.boot.gen.model.FieldModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FieldModelRepo extends JpaRepository<FieldModel, Long> {
    List<FieldModel> findByEntityId(Long entityId);
}
