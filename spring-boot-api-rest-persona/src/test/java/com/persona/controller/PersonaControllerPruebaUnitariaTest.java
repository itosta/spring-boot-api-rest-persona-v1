package com.persona.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

@WebMvcTest(PersonaController.class)
public class PersonaControllerPruebaUnitariaTest {
	
	/*
	 * Mock: Un mock es un objeto falso o simulado que imita el comportamiento de un objeto real, pero sin ejecutar su lógica real. 
	 * Se usa para hacer pruebas sin depender de componentes externos (como bases de datos, APIs, archivos, etc.).
	 * 
	 * 
	 * Mockito: Mockito es un framework de pruebas unitarias para Java, que permite crear objetos simulados (mocks) de forma muy sencilla. 
	 * Sirve para probar una parte del código (por ejemplo, un Controller o un Service) sin depender de otras capas, como la base de datos o servicios externos.
	 */
	
	
	@Autowired
	private MockMvc mockMvc;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	@Autowired
	private IPersonaService service;
	
	@TestConfiguration
	static class TestConfig{
		@Bean
		IPersonaService personaService() {
			return Mockito.mock(IPersonaService.class);
		}
	}
	
	/*
	 * 		REGLAS PRUEBAS UNITARIAS
	 * 1.- DEBE EXISTIR EL METODO Test o TestConfig
	 * 2.- TODOS LOS METODOS DEBEN DE LLEVAR LA ANOTACION @Test
	 * 3.- EL NOMBRE DE TODOS LOS METODOS DEBEN DE COMENZAR CON LA PALABRA test
	 * 
	 * 
	 * 		JUNIT
	 * JUnit es un framework de pruebas unitarias para Java.
	 * Sirve para verificar que tu código funciona correctamente, ejecutando pequeñas pruebas llamadas tests.
	 * Se usa junto con Mockito, Spring Boot Test, etc.
	 * 
	 */
	
	@Test
	void testListPersonas() throws Exception{
		Persona p1 = new Persona();
		p1.setId(252);
		p1.setNombre("Frohebel");
		p1.setTelefono("34104324");
		
		Persona p2 = new Persona();
		p2.setId(302);
		p2.setNombre("Javier Correa");
		p2.setTelefono("87543456");
		
		Mockito.when(service.listPersonas()).thenReturn(Arrays.asList(p1, p2));
		
		mockMvc.perform(get("/personas/listar"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$[0].nombre").value("Frohebel"))
		.andExpect(jsonPath("$[0].telefono").value("34104324"))
		.andExpect(jsonPath("$[1].nombre").value("Javier Correa"))
		.andExpect(jsonPath("$[1].telefono").value("87543456"));
	}


	@Test
	void testAgregarPersona() throws Exception{
		Persona p1 = new Persona();
		p1.setId(252);
		p1.setNombre("Frohebel");
		p1.setTelefono("34104324");
		
		
		Mockito.when(service.savePersona(any(Persona.class))).thenReturn(p1);
		
		mockMvc.perform(post("/personas")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(p1)))
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.nombre").value("Frohebel"))
		.andExpect(jsonPath("$.telefono").value("34104324"));
	}
	
	
	@Test
	void testGetPersonaById() throws Exception{
		Persona p1 = new Persona();
		p1.setId(252);
		p1.setNombre("Frohebel");
		p1.setTelefono("34104324");
		
		
		Mockito.when(service.getPersonasByID(252)).thenReturn(Optional.of(p1));
		
		mockMvc.perform(get("/personas/252"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.nombre").value("Frohebel"))
		.andExpect(jsonPath("$.telefono").value("34104324"));
	}
	
	
	@Test
	void testGetPersonaByIdNotFound() throws Exception{
		Mockito.when(service.getPersonasByID(302)).thenReturn(Optional.empty());
		
		mockMvc.perform(get("/personas/302"))
		.andExpect(status().isNotFound());
	}
	
	@Test
	void testModificarPersona() throws Exception{
		Persona p1 = new Persona();
		p1.setId(252);
		p1.setNombre("Frohebel 2");
		p1.setTelefono("34104324 2");
		
		
		Mockito.when(service.savePersona(any(Persona.class))).thenReturn(p1);
		
		mockMvc.perform(put("/personas/252")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(p1)))
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.nombre").value("Frohebel 2"))
		.andExpect(jsonPath("$.telefono").value("34104324 2"));
	}

	
	@Test
	void testEliminarPersona() throws Exception{
		Persona p1 = new Persona();
		p1.setId(252);
		p1.setNombre("Frohebel 2");
		p1.setTelefono("34104324 2");
		
		
		Mockito.when(service.getPersonasByID(252)).thenReturn(Optional.of(p1));
		
		mockMvc.perform(delete("/personas/252"))
		.andExpect(status().isOk());
	}
	

	@Test
	void testEliminarPersonaNotFound() throws Exception{
		
		Mockito.when(service.getPersonasByID(252)).thenReturn(Optional.empty());
		
		mockMvc.perform(delete("/personas/252"))
		.andExpect(status().isNotFound());
		
	}
	
	


}
