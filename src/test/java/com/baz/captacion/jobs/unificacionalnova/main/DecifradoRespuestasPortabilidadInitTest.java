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
class DecifradoRespuestasPortabilidadInitTest {

	/**
	 * Test method for {@link com.baz.captacion.jobs.unificacionalnova.main.DecifradoRespuestasPortabilidadInit#main(java.lang.String[])}.
	 */
	@Test
	void testMain() {
		//
		DecifradoRespuestasPortabilidadInit.main(null);
		//
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}

}
