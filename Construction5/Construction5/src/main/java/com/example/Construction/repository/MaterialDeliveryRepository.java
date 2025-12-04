package com.example.Construction.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Construction.model.MaterialDelivery;
@Repository
public interface MaterialDeliveryRepository extends JpaRepository<MaterialDelivery, Long> {}
