package com.example.model;



import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name = "pagomembresia")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pagomembresia {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idpagoMembresia;
    
    private Integer numeroCuota;
    
    private float fraccionMonto;
    
    @Enumerated(EnumType.STRING)
    private Estado estado;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "membresias_idmembresias", nullable = false)
    private Membresias membresias;
}
