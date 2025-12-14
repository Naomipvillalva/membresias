package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Membresias;
import com.example.model.Planmembresia;
import com.example.model.Socios;


public interface MembresiasRepository extends JpaRepository<Membresias, Integer> {
	List<Membresias> findByIdmembresias(Integer idmembresias);
	List<Membresias> findBySocios(Socios socios);
	List<Membresias> findByPlanmembresia(Planmembresia planmembresia);
}
