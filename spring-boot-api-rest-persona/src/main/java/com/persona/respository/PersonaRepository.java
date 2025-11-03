package com.persona.respository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.persona.modelo.Persona;

public interface PersonaRepository extends JpaRepository<Persona, Integer>{
	//TODOS LOS METODOS YA ESTAN ESTAN PROGRAMADOS EN JPA RESPOSITORY

}
