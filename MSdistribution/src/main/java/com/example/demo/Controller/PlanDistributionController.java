package com.example.demo.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.PlanDistribution;
import com.example.demo.service.inter.PlanDistributionService;


@RestController
@RequestMapping("/plans")
public class PlanDistributionController {
	@Autowired
    private PlanDistributionService planService;

    @PostMapping
    public ResponseEntity<Object> createPlan(@RequestBody PlanDistribution plan) {
        return planService.createPlan(plan);
    }

    @GetMapping("/{id}")
    public Optional<PlanDistribution> getPlanById(@PathVariable Long id) {
        return planService.getPlanById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updatePlan(@PathVariable Long id, @RequestBody PlanDistribution plan) {
        return planService.updatePlan(id, plan);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletePlan(@PathVariable Long id) {
        return planService.deletePlan(id);
    }

    @PutMapping("/{id}/changer-statut")
    public ResponseEntity<Object> changeStatut(@PathVariable Long id) {
        return planService.changeStatut(id);
    }

    @GetMapping("/reservoir/{reservoirId}")
    public List<PlanDistribution> getPlansByReservoir(@PathVariable Long reservoirId) {
        return planService.getPlansByReservoirId(reservoirId);
    }


}
