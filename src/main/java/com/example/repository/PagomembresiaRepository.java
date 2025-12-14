package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Pagomembresia;



public interface PagomembresiaRepository extends JpaRepository<Pagomembresia, Integer>{
	List<Pagomembresia> findByIdpagoMembresia(Integer idpagoMembresia);
}
