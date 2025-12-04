package com.example.Construction.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Construction.model.MaterialUsage;
@Repository
public interface MaterialUsageRepository extends JpaRepository<MaterialUsage, Long> {}
