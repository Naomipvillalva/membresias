package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Membresias;
import com.example.repository.MembresiasRepository;

@Service
public class MembresiasService {
	@Autowired
    private MembresiasRepository membresiasRepository;
    
    public List<Membresias> obtenerTodos() {
        return membresiasRepository.findAll();
    }
    
    public Optional<Membresias> obtenerPorId(Integer id) {
        return membresiasRepository.findById(id);
    }
    
    public Membresias guardar(Membresias membresia) {
        return membresiasRepository.save(membresia);
    }
    
    public Membresias actualizar(Integer id, Membresias membresiaActualizado) {
        Optional<Membresias> opcional = membresiasRepository.findById(id);
        if (opcional.isPresent()) {
            Membresias membresia = opcional.get();
            membresia.setFechaInicio(membresiaActualizado.getFechaInicio());
            membresia.setPlanmembresia(membresiaActualizado.getPlanmembresia());
            membresia.setSocios(membresiaActualizado.getSocios());
            return membresiasRepository.save(membresia);
        }
        return null;
    }
    
    public void eliminar(Integer id) {
        membresiasRepository.deleteById(id);
    }
    
    public List<Membresias> buscarPorAutor(Integer membresiaId) {
        return membresiasRepository.findByIdmembresias(membresiaId);
    }
}
