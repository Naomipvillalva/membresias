package com.example.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "membresias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Membresias {
     
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idmembresias;
    
	
    private LocalDate fechaInicio;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "socios_idsocios", nullable = false)
    private Socios socios;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "planmembresia_idplanMembresia", nullable = false)
    private Planmembresia planmembresia;
    
}
