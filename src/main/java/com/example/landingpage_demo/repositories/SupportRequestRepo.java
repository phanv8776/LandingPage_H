package com.example.landingpage_demo.repositories;

import com.example.landingpage_demo.entity.SupportRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupportRequestRepo extends JpaRepository<SupportRequest,Integer> {
}
