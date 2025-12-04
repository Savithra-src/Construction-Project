package com.example.Construction.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Construction.model.Project;
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {}
