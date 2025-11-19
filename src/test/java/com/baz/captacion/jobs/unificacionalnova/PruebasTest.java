/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

/**
 * 
 */
class PruebasTest {

	@Test
	void test() {
		//
		Pruebas.main(null);
		//
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
}
