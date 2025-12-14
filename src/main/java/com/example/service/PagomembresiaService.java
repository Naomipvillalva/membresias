package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.model.Pagomembresia;
import com.example.repository.PagomembresiaRepository;

@Service
public class PagomembresiaService {
	@Autowired
    private PagomembresiaRepository pagoRepository;
    
    public List<Pagomembresia> obtenerTodos() {
        return pagoRepository.findAll();
    }
    
    public Optional<Pagomembresia> obtenerPorId(Integer id) {
        return pagoRepository.findById(id);
    }
    
    public Pagomembresia guardar(Pagomembresia pago) {
        return pagoRepository.save(pago);
    }
    
    public Pagomembresia actualizar(Integer id, Pagomembresia pagoActualizado) {
        Optional<Pagomembresia> opcional = pagoRepository.findById(id); 
        if (opcional.isPresent()) {
            Pagomembresia pago  = opcional.get();
            pago.setNumeroCuota(pagoActualizado.getNumeroCuota());
            pago.setFraccionMonto(pagoActualizado.getFraccionMonto());
            pago.setEstado(pagoActualizado.getEstado());
            pago.setMembresias(pagoActualizado.getMembresias());
            return pagoRepository.save(pago);
        }
        return null;
    }
    
    public void eliminar(Integer id) {
        pagoRepository.deleteById(id);
    }
    
    public List<Pagomembresia> buscarPormembresia(Integer membresiaId) {
        return pagoRepository.findByIdpagoMembresia(membresiaId);
    }
    
}
