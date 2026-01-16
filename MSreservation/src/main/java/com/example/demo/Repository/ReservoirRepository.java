package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Reservoir;


public interface ReservoirRepository extends JpaRepository<Reservoir , Long> {

}
