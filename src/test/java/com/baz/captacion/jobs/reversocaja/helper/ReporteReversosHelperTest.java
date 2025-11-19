package com.baz.captacion.jobs.reversocaja.helper;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ReporteReversosHelperTest {

	@Test
	void testReporteReversosHelper() {
		ReporteReversosHelper reporteReversosHelperEsperado = new ReporteReversosHelper();
		ReporteReversosHelper reporteReversosHelperActual = new ReporteReversosHelper();
		
		assertNotEquals(reporteReversosHelperEsperado, reporteReversosHelperActual);
	}
	
	@Test
	void testCrearBodyCorreoConPlantillaHtml() {
		String bodyCorreoActual = ReporteReversosHelper.crearBodyCorreoConPlantillaHtml(
				"asunto", "texto correo", "plantilla_test.html");
		
		assertEquals( "texto correo", bodyCorreoActual);
	}
	
	/*
	@Test
	void testCrearCadenaPlantillaHtml() {
		BufferedReader bufferedReader = null;
		Response response = ReporteReversosHelper.crearCadenaPlantillaHtml(bufferedReader);
		int codigoEsperado = 0;
		int codigoActual = response.getCodigoOperacion();
		assertEquals(codigoEsperado, codigoActual);
		
	}
	*/
	
	/*
	@Test
	void testEscribirDatosEnArchivoCsv() {
		List<String[]> listaConDatos = new ArrayList<>();
		String[] fila = {"col1", "col2", "col3"};
		listaConDatos.add(fila);
		
		String rutaAbsolutaCsv = "E:\\Users\\mlara\\Documents\\Sistemas_centrales\\Proyectos_java_sin_versionar\\prueba.csv";
		Response response = ReporteReversosHelper.escribirDatosEnArchivoCsv(rutaAbsolutaCsv, listaConDatos);
		int codigoEsperado = 0;
		int codigoActual = response.getCodigoOperacion();
		assertEquals(codigoEsperado, codigoActual);
	}
	*/
	

}
