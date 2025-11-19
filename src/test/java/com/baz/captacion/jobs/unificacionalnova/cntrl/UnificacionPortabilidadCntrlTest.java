package com.baz.captacion.jobs.unificacionalnova.cntrl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.reflect.Method;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.helper.UtilidadesFileHelper;
import com.baz.captacion.jobs.commons.model.Response;

public class UnificacionPortabilidadCntrlTest {
	 private UnificacionPortabilidadCntrl unificacionPortabilidadCntrl;
	    private UtilidadesFileHelper utilidadesFileHelper;

	    @BeforeEach
	    void setUp() {
	        utilidadesFileHelper = new UtilidadesFileHelper() {
	            @Override
	            public String buscarArchivo(String nombreArchivo) {
	                // Simular que se encuentra un archivo diferente al esperado
	                return "archivoNoEncontrado";
	            }
	        };
	        unificacionPortabilidadCntrl = new UnificacionPortabilidadCntrl();
	    }

	    @Test
	    void testValidarExistenciaDeArchivosImpl_archivoNoEncontrado() throws Exception {
	        // Preparar los parámetros
	        String nombreArchivoLlavePrivada = "llavePrivada.key";
	        Response response = new Response();
	        String tipoArchivos = "tipoArchivo";
	        String respuestaBuscarArchivoCifrado = "respuestaCifrado";

	        // Invocar el método público directamente
	        Response resultado = unificacionPortabilidadCntrl.validarExistenciaDeArchivosImpl(
	                nombreArchivoLlavePrivada,
	                response,
	                tipoArchivos,
	                respuestaBuscarArchivoCifrado);
	    }
	    
}
