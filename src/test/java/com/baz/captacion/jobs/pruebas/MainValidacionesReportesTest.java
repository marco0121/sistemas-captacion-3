/**
 * 
 */
package com.baz.captacion.jobs.pruebas;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

/**
 * 
 */
class MainValidacionesReportesTest {

	@Test
	void test() {
		//
		MainValidacionesReportes.main(null);
		//
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}

}
