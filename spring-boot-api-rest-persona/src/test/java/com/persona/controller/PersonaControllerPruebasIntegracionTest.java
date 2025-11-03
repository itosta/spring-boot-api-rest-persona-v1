package com.persona.controller;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.persona.modelo.Persona;

@SpringBootTest
@AutoConfigureMockMvc
public class PersonaControllerPruebasIntegracionTest {

	@Autowired
	private MockMvc mockMvc;
	
	@BeforeEach
	public void setup() {
		/*
		 * CARGAR BD, LIMPIAR BD, CREAR UNA BD DE PRUEBA,
		 * CONFIGURACIÓN INICIAL ANTES DE CADA PRUEBA
		 */
	}
	
	@Test
	public void testListarPersonas() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.get("/personas/listar"))
		//ENVIA ESTADO 200 OK
		.andExpect(status().isOk())
		//ASEGURAR QUE LA RESPUESTA SEA UN ARREGLO DE PERSONAS
		.andExpect(MockMvcResultMatchers.jsonPath("$").isArray())
		// ASEGURAR QUE LA RESPUESTA NO ESTE VACIA
		.andExpect(MockMvcResultMatchers.jsonPath("$").isNotEmpty());
	}
	
	@Test
	public void testAgregarPersonas() throws Exception{
		
		Persona persona = new Persona();
		persona.setNombre("Frohebel");
		persona.setTelefono("34104324");
		
		mockMvc.perform(MockMvcRequestBuilders.post("/personas")
				.contentType("application/json")
				.content("{\"nombre\" : \"Frohebel\", \"telefono\" : \"34104324\"}"))
		.andExpect(status().isCreated())
		.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("Frohebel"))
		.andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("34104324"));
	}
	
	@Test
	public void testGetPersonaById() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.get("/personas/3002"))
			.andExpect(status().isOk())
			.andExpect(MockMvcResultMatchers.jsonPath("$.id").value(3002));
	}
	
	@Test
	public void testModificarPersona() throws Exception{
		
		mockMvc.perform(MockMvcRequestBuilders.put("/personas/3002")
				.contentType("application/json")
				.content("{\"nombre\" : \"Frohebel 2\", \"telefono\" : \"34104324 2\"}"))
		.andExpect(status().isCreated())
		.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("Frohebel 2"))
		.andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("34104324 2"));
	}
	
	@Test
	public void testEliminarPersona() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.delete("/personas/3152"))
			.andExpect(status().isOk());
	}
	
	//VERIFICAR EN LA BASE DE DATOS QUE EXISTAN LOS IDS QUE VAN A EDITAR Y ELIMINAR
}
