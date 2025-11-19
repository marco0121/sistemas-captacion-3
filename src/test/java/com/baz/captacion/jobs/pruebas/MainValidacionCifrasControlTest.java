package com.baz.captacion.jobs.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

/**
 * 
 * @author Alexis Alan Martinez Crespo
 *
 */
class MainValidacionCifrasControlTest {

	@Test
	void test() {
		//
		MainValidacionCifrasControl.main(null);
		//
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}

}
