package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Socios;
import com.example.repository.SociosRepository;

@Service
public class SociosService {
      
	 @Autowired
	    private SociosRepository socioRepository;
	    
	    public List<Socios> obtenerTodos() {
	        return socioRepository.findAll();
	    }
	    
	    public Optional<Socios> obtenerPorId(Integer id){
	    	return socioRepository.findById(id);
	    }
	    
	    public Socios guardar(Socios socio) {
	    	return socioRepository.save(socio);
	    }
	    
	    public Socios actualizar(Integer id,Socios socioActualizado) {
	    	Optional<Socios> opcional = socioRepository.findById(id);
	    	if(opcional.isPresent()) {
	    		Socios socio = opcional.get();
	    		socio.setNombres(socioActualizado.getNombres());
	    		socio.setApellidos(socioActualizado.getApellidos());
	    		socio.setDni(socioActualizado.getDni());
	    		socio.setFechaNacimiento(socioActualizado.getFechaNacimiento());
	    		socio.setDireccion(socioActualizado.getDireccion());
	    		return socioRepository.save(socio);
	    	}
	    	return null;
	    }
	    
	    public void eliminar(Integer id) {
	    	socioRepository.deleteById(id);
	    }
}
