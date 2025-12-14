package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Planmembresia;
import com.example.repository.PlanmembresiaRepository;

@Service
public class PlanmembresiaService {
     
	@Autowired
	private PlanmembresiaRepository planRepository;
	
	public List<Planmembresia> obtenerTodos() {
        return planRepository.findAll();
    }
    
    public Optional<Planmembresia> obtenerPorId(Integer id) {
        return planRepository.findById(id);
    }
    
    public Planmembresia guardar(Planmembresia plan) {
        return planRepository.save(plan);
    }
    
    public Planmembresia actualizar(Integer id, Planmembresia planActualizado) {
        Optional<Planmembresia> opcional = planRepository.findById(id);
        if (opcional.isPresent()) {
            Planmembresia plan = opcional.get();
            plan.setDescripcion(planActualizado.getDescripcion());
            return planRepository.save(plan);
        }
        return null;
    }
    
    public void eliminar(Integer id) {
        planRepository.deleteById(id);
    }
}
