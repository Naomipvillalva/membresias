package com.example.model;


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
@Table(name = "planmembresia")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Planmembresia {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idplanMembresia;
    
    @Column(nullable = false, length = 45)
    private String descripcion;
    
    @OneToMany(mappedBy = "planmembresia", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Membresias> membresias;

}
