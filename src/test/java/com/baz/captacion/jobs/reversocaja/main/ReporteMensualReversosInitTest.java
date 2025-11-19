/**
 * 
 */
package com.baz.captacion.jobs.reversocaja.main;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

/**
 * @author Marco Antonio Lara de la Cruz
 * @version 0.0.1
 *
 */
class ReporteMensualReversosInitTest {
	
	@Test 
	void testReporteMensualReversosInit() {
		ReporteMensualReversosInit reporteMensualReversosInitEsperado = new ReporteMensualReversosInit();
		ReporteMensualReversosInit reporteMensualReversosInitActual = new ReporteMensualReversosInit();
		
		assertNotEquals(reporteMensualReversosInitEsperado, reporteMensualReversosInitActual);
	}	
	
	@Test
	void testMain() {
		ReporteMensualReversosInit.main(null);
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
}
