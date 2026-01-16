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

import com.example.demo.Entity.Region;
import com.example.demo.service.inter.RegionService;


@RestController
@RequestMapping("/regions")
public class RegionController {
	@Autowired
    private RegionService regionService;

    @PostMapping
    public ResponseEntity<Object> createRegion(@RequestBody Region region) {
        return regionService.createRegion(region);
    }

    @GetMapping("/{id}")
    public Optional<Region> getRegionById(@PathVariable Long id) {
        return regionService.getRegionById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateRegion(@PathVariable Long id, @RequestBody Region region) {
        return regionService.updateRegion(id, region);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteRegion(@PathVariable Long id) {
        return regionService.deleteRegion(id);
    }

    @GetMapping
    public List<Region> getAllRegions() {
        return regionService.getAllRegions();
    }


}
