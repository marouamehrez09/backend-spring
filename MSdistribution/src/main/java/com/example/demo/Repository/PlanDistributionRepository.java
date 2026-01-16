package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.PlanDistribution;

public interface PlanDistributionRepository extends JpaRepository <PlanDistribution, Long>{
	List<PlanDistribution> findByReservoirId(Long reservoirId);
}
