package com.example.td1soa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.td1soa.model.Serveur;

@Repository
public interface ServeurRepository extends JpaRepository<Serveur, Long> {
    
}
