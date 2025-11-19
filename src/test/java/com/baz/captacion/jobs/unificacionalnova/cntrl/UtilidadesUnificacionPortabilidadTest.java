package com.baz.captacion.jobs.unificacionalnova.cntrl;

import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.unificacionalnova.utilidades.UtilidadesUnificacionPortabilidad;

public class UtilidadesUnificacionPortabilidadTest {

	private UtilidadesUnificacionPortabilidad utilidadesUnificacionPortabilidad;
	@BeforeEach
	public void setUp () { 
		utilidadesUnificacionPortabilidad = new UtilidadesUnificacionPortabilidad();		
	}
	
	@Test
	public void obtenerNombreArchivoAlnovaTest() {
		String tipoArchivo = "";
		tipoArchivo = "solicitudesAlnovaBazUnificado";  
		utilidadesUnificacionPortabilidad.obtenerNombreArchivoAlnova(tipoArchivo);
		
		tipoArchivo = "cancelacionesAlnovaBazUnificado";
		utilidadesUnificacionPortabilidad.obtenerNombreArchivoAlnova(tipoArchivo); 
		
		tipoArchivo = "respuestasAlnovaBazUnificado";
		utilidadesUnificacionPortabilidad.obtenerNombreArchivoAlnova(tipoArchivo);
	}
	
	@Test
	public void obtenerNombreArchivoAlnovaTest2() {
		String tipoArchivo = "respuestasAlnovaBazUnificado";
		utilidadesUnificacionPortabilidad.crearArchivoTemp(tipoArchivo);
	}
	
	@Test
	public void obtenerNombreArchivoAlnovaTest3() {
		String lineaRegistroSumario = "salida.txt";
		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		OutputStreamWriter outputStreamWriterUnificado = new OutputStreamWriter(byteArrayOutputStream);
		utilidadesUnificacionPortabilidad.escribirRegistroSumario(outputStreamWriterUnificado, lineaRegistroSumario);
	}
	
	@Test
	public void obtenerNombreArchivoAlnovaTest4() {
		String tipoArchivo = "respuestasAlnovaBazUnificado";
		utilidadesUnificacionPortabilidad.obtenerNombreArchivoUnificado(tipoArchivo);
	}
}
