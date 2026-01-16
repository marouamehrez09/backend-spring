package com.example.demo.Entity;

import java.util.ArrayList;
import java.util.List;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Reservoir {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String nom;
	    private String localisation;
	    private double capacite;
	    private double niveauActuel;

	    @OneToMany(mappedBy = "reservoir")
	    private List<MesureNiveau> mesureNiveau = new ArrayList<>();


}
