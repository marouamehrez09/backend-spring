package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Region;


public interface RegionRepository extends JpaRepository<Region, Long>{

}