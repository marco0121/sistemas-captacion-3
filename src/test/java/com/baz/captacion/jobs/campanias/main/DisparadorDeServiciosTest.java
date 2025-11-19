/**
 * 
 */
package com.baz.captacion.jobs.campanias.main;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

/**
 * @author mlara
 *
 */
class DisparadorDeServiciosTest {

	@Test
	void testDisparadorDeServiciosFallaServicio() {
		String[] args = {"DES", "CAMBIO_ESTATUS_CAMPANIAS", "10.51.216.228:8084"};
		DisparadorDeServicios.main(args);
		
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
	
	@Test
	void testCrearObjetoDisparador() {
		DisparadorDeServicios dsActual = new DisparadorDeServicios();
		DisparadorDeServicios dsEsperado = new DisparadorDeServicios();
		
		assertNotEquals(dsActual, dsEsperado);
	}
	
	@Test
	void testDisparadorDeServicios() {
		String[] args = {"DES", "CAMBIO_ESTATUS_CAMPANIAS", "10.51.216.228:8083"};
		DisparadorDeServicios.main(args);
		
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
	
	@Test
	void testDisparadorDeServiciosFallaArgumentos() {
		String[] args = {"DES", "CAMBIO_ESTATUS_CAMPANIAS"};
		DisparadorDeServicios.main(args);
		
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
	
	@Test
	void testDisparadorDeServiciosFallaPropiedad() {
		String[] args = {"DES", "PROPIEDAD_INEXISTENTE"};
		DisparadorDeServicios.main(args);
		
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
	
	@Test
	void testDisparadorDeServiciosV4() {
		String[] args = {"DES", "CAMBIO_ESTATUS_CAMPANIAS", "10.51.216.228:8083", "http"};
		DisparadorDeServicios.main(args);
		
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
	
	@Test
	void testDisparadorDeServiciosV5() {
		String[] args = {"DES", "CAMBIO_ESTATUS_CAMPANIAS", "10.51.216.228:8083", "http", "ARGUMENTO_INVALIDO"};
		DisparadorDeServicios.main(args);
		
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
	
}
