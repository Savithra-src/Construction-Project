package com.example.Construction.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Construction.model.Material;
@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {}
