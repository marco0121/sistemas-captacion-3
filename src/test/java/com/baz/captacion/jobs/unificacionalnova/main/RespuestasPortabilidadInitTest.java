/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.main;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

/**
 * 
 */
class RespuestasPortabilidadInitTest {

	/**
	 * Test method for {@link com.baz.captacion.jobs.unificacionalnova.main.RespuestasPortabilidadInit#main(java.lang.String[])}.
	 */
	@Test
	void testMain() {
		//
		RespuestasPortabilidadInit.main(null);
		//
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}


}
