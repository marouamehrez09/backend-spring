package com.example.demo.service.inter;

import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.example.demo.Entity.MesureNiveau;


public interface MesureNiveauService {
	ResponseEntity<Object> createMesure(MesureNiveau mesureNiveau);
    Optional<MesureNiveau> getMesureById(Long id);
    ResponseEntity<Object> updateMesure(Long id, MesureNiveau mesureNiveau);
    ResponseEntity<Object> deleteMesure(Long id);
}
