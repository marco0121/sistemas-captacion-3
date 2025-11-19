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
class SolicitudesPortabilidadInitTest {

	/**
	 * Test method for {@link com.baz.captacion.jobs.unificacionalnova.main.SolicitudesPortabilidadInit#main(java.lang.String[])}.
	 */
	@Test
	void testMain() {
		//
		SolicitudesPortabilidadInit.main(null);
		//
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
}
