package com.persona.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

//CrossOrigin VINCULA EL PROYECTO BACKEND(API REST) CON EL PROYECTO 
@CrossOrigin(origins = "http://localhost:4200/")
@RestController
@RequestMapping({ "personas" })
@Tag(name = "Personas", description = "Operaciones relacionadas a gestión de personas")
public class PersonaController {

	@Autowired
	private IPersonaService service;

	// RECURSO, GET, ENDPOINT: http:\\localhost:7575\personas\listar
	@Operation(summary = "Obtener el listado de Personas", 
			description = "Devuelve todas las filas de la tabla de Personas.")
	@GetMapping("listar")
	public List<Persona> listPersonas() {
		List<Persona> personas = (List<Persona>) service.listPersonas();
		return personas;
	}


	// RECURSO, GET, ENDPOINT: http://localhost:7575/personas/listar

	@GetMapping("/{id}")
	public ResponseEntity<Persona> getPersonaById(@PathVariable int id) {
		Optional<Persona> persona = service.getPersonasByID(id);
		if (persona.isPresent()) {
			//RETORNA A LA PERSONA ENCONTRADA CON STATUS 200OK
			return ResponseEntity.ok(persona.get());
		} else {
			//RETORNA ESTADO HTTP 404 NOT FOUND SI NO SE ENCUENTRA
			return ResponseEntity.notFound().build();
		}
	}
	
	/*
	 * RECURSO, POST, ENDPOINT: http://localhost:7575/personas
	 * 
	 * BODY, RAW {"nombre":"JUAN API", "telefono": "22-22-22-22"}
	 * */
	@PostMapping
	public ResponseEntity<Persona> agregarPersona(@RequestBody Persona persona){
		persona = service.savePersona(persona);
		//RETORNA STATUS 200 OK SI LA PERSONA FUE AGREGAGDA
		return new ResponseEntity<>(persona, HttpStatus.CREATED);
	}
	
	
	/*
	 * RECURSO, PUT o POST(para este hay que poner el id), ENDPOINT: http://localhost:7575/personas/id
	 * 
	 * BODY, RAW {"nombre":"JUAN GARCIA", "telefono": "01-22-22-22-22"}
	 * */
	@PutMapping("/{id}")
	public ResponseEntity<Persona> modificarPersona(@RequestBody Persona persona, @PathVariable int id){
		persona.setId(id);
		persona = service.savePersona(persona);
		//RETORNA STATUS 201 OK SI LA PERSONA FUE MODIFICADA
		return new ResponseEntity<>(persona, HttpStatus.CREATED);
	}
	
	
	/*
	 * RECURSO, DELETE, ENDPOINT: http://localhost:7575/personas/id
	 * */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarPersona(@PathVariable int id) {
		Optional<Persona> persona = service.getPersonasByID(id);
		if(persona.isPresent()) {
			//SI EXISTE LA PERSONA, LA ELIMINA DE LA BD, STATUS 200 OK
			service.deletePersona(id);
			return ResponseEntity.ok().build();
		}else {
			//SI NO EXISTE ENVIA STATUS 404 NOT FOUND
			return ResponseEntity.notFound().build();
			}
	}

}
