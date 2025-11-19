/**
 * 
 */
package com.baz.captacion.jobs.reversocaja.dao;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * @author Marco Antonio Lara de la Cruz
 * @version 0.0.1
 *
 */
class ReporteReversosDaoTest {
	
	@Test
	void testCrearObjectoDao() {
		ReporteReversosDao daoEsperado = new ReporteReversosDao();
		ReporteReversosDao daoActual = new ReporteReversosDao();
		
		assertNotEquals(daoEsperado, daoActual);
	}	

}
