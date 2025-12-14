package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Planmembresia;

public interface PlanmembresiaRepository extends JpaRepository<Planmembresia, Integer>{
	List<Planmembresia> findByIdplanMembresia(Integer idplanMembresia);
}
