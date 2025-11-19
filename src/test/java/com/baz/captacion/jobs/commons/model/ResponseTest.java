/**
 * 
 */
package com.baz.captacion.jobs.commons.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * @author Marco Antonio Lara de la Cruz
 *
 */
class ResponseTest {
	
	@Test
	void testResponse() {
		Object obj = null;
		Response response = new Response(1, "EXITO", "PRUEBAS JUNIT", "PRUEBAS JUNIT", obj);
		int codigoEsperado = 1;
		int codigoActual = response.getCodigoOperacion();
		
		assertEquals(codigoEsperado, codigoActual);
	}
	
	@Test
	void testGetMensaje() {
		Response response = new Response(1, "EXITO", "PRUEBAS JUNIT", "PRUEBAS JUNIT", null);
		String msgEsperado = "PRUEBAS JUNIT";
		String msgActual = response.getMensaje();
		
		assertEquals(msgEsperado, msgActual);
	}
	
	@Test
	void testGetTipoMensaje() {
		Response response = new Response(1, "EXITO", "PRUEBAS JUNIT", "PRUEBAS JUNIT", null);
		String msgTipoMsgEsperado = "EXITO";
		String msgTipoMsgActual = response.getTipoMensaje();
		
		assertEquals(msgTipoMsgEsperado, msgTipoMsgActual);
	}
	
	@Test
	void testToString() {
		Response response = new Response(1, "EXITO", "PRUEBAS JUNIT", "PRUEBAS JUNIT", null);
		String msgTipoMsgActual = response.toString();
	}
	
}
