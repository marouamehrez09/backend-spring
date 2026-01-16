package com.example.demo.service.inter;

import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.example.demo.Entity.Reservoir;

public interface ReservoirService {
	ResponseEntity<Object> createReservoir(Reservoir reservoir);
    Optional<Reservoir> getReservoirById(Long id);
    ResponseEntity<Object> updateReservoir(Long id, Reservoir reservoir);
    ResponseEntity<Object> updateNiveau(Long id, double niveauActuel);
    ResponseEntity<Object> deleteReservoir(Long id);
}
