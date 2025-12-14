package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.model.Socios;

@Repository
public interface SociosRepository extends JpaRepository<Socios, Integer>{
	List<Socios> findByNombreContainingIgnoreCase(String nombres);
	List<Socios> findByIdsocios(Integer idsocios);
}
