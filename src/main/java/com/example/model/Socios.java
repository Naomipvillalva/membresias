package com.example.model;

import java.time.LocalDate;
import java.util.List;



import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "socios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Socios {
      
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idsocios;
    
    @Column(nullable = false, length = 45)
    private String nombres;
    
    @Column(nullable = false, length = 45)
    private String apellidos;
    
    @Column(nullable = false, length = 8)
    private String dni;
    
    @Column
    private LocalDate fechaNacimiento;
    
    @Column(nullable = false, length = 45)
    private String direccion; 
    
    @OneToMany(mappedBy = "socios", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Membresias> membresias;
    
}
