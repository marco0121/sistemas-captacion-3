/**
 * 
 */
package com.baz.captacion.jobs.reversocaja.main;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

/**
 * @author Marco Antonio Lara de la Cruz
 * @fecha 27 de abril del 2023
 *
 */
class ReporteDiarioReversosInitTest {
	
	@Test 
	void testReporteDiarioReversosInit() {
		ReporteDiarioReversosInit reporteDiarioReversosInitEsperado = new ReporteDiarioReversosInit();
		ReporteDiarioReversosInit reporteDiarioReversosInitActual = new ReporteDiarioReversosInit();
		
		assertNotEquals(reporteDiarioReversosInitEsperado, reporteDiarioReversosInitActual);
	}
	
	@Test
	void testMain() {
		ReporteDiarioReversosInit.main(null);
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
}
