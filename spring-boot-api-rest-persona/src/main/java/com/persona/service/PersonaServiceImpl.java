package com.persona.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.persona.modelo.Persona;
import com.persona.respository.PersonaRepository;

@Service
public class PersonaServiceImpl implements IPersonaService{
	
	@Autowired
	private PersonaRepository respository;

	@Override
	public List<Persona> listPersonas() {
		return (List<Persona>) respository.findAll();
	}

	@Override
	public Optional<Persona> getPersonasByID(int id) {
		return respository.findById(id);
	}

	@Override
	public Persona savePersona(Persona persona) {
		respository.save(persona);
		return persona;
	}

	@Override
	public void deletePersona(int id) {
		respository.deleteById(id);
		
	}
	

}
