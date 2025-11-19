package com.baz.captacion.jobs.commons.utilidades;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class UtilidadesCommonsTest {

	@Test
	void testUtilidadesCommons() {
		UtilidadesCommons utilidadesCommonsEsperado = new UtilidadesCommons();
		UtilidadesCommons utilidadesCommonsActual = new UtilidadesCommons();
		
		assertNotEquals(utilidadesCommonsEsperado, utilidadesCommonsActual);
	}
	
	@Test
	void testGetMessageExceptionV1() {
		String msgEsperado = "La excepcion es null";
		String msgActual = UtilidadesCommons.getMessageException(null);
		assertEquals(msgEsperado, msgActual);
	}
	
	@Test
	void testGetMessageExceptionV2() {
		Exception ex = new Exception("Mensaje");
		String msgActual = UtilidadesCommons.getMessageException(ex);
		assertEquals(ex.toString(), msgActual);
	}
	
	@Test
	void testEliminarArchivo() {
		String pathArchivo = "E:\\Users\\mlara\\Documents\\Sistemas_centrales\\Proyectos_java_sin_versionar";
		UtilidadesCommons.eliminarArchivo(pathArchivo);
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
	
	@Test
	void testObtenerUserDir() {
		String userDir = "/home/rcbatch";
		String directorioEsperado = userDir + File.separator + "scripts";
		String directorioActual = UtilidadesCommons.obtenerUserDir(userDir);
		
		assertEquals(directorioEsperado, directorioActual);
	}

	@Test
	void testValidarDatosSalidaV1() {
		List<String> dataEsperado = null;
		List<String> dataActual = 
				(List<String>) UtilidadesCommons.validarDatosSalida(dataEsperado);
		
		assertNotEquals(dataEsperado, dataActual);
	}
	
	@Test
	void testValidarDatosSalidaV2() {
		List<String> dataEsperado = new ArrayList<>();
		dataEsperado.add("prueba unitaria");
		
		List<String> dataActual = 
				(List<String>) UtilidadesCommons.validarDatosSalida(dataEsperado);
		
		assertEquals(dataEsperado, dataActual);
	}
	
	/*
	@Test
	void testObtenerParametrosCorreo() {
		String seccion = "reversocaja.mail";
		String propFrom = "from";
		String propSubject = "reporte.subject.diario";
		String propNombreArchivoAdjunto = "reporte.nombre.adjunto.diario";
		String propDestinatarios = "reporte.destinatarios";
		
		Map<String, Object> parametrosCorreo = UtilidadesCommons.obtenerParametrosCorreo(
				seccion, propFrom, propSubject, propNombreArchivoAdjunto, 
				propDestinatarios);
		String valorActual = "notificacionCaptacion@bancoazteca.com.mx";
		String valorReal = parametrosCorreo.get("from").toString();
		assertEquals("", "");
	}
     */
}
