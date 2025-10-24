package com.boot.gen.repository;

import com.boot.gen.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping
public interface ProjectRepo extends JpaRepository<Project, Long> {
}
