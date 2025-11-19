/**
 * 
 */
package com.baz.captacion.jobs.commons.helper;

import org.junit.jupiter.api.Test;

/**
 * 
 */
class UtilidadesFileHelperTest {
	
	UtilidadesFileHelper utilidadesFileHelper;
	
	UtilidadesFileHelperTest() {
		utilidadesFileHelper = new UtilidadesFileHelper();
	}

	@Test
	void leerArchivoException() {
		utilidadesFileHelper.leerArchivo("test");
	}
	
	
	@Test
	void obtenerNumeroDeLineasException() {
		utilidadesFileHelper.obtenerNumeroDeLineas("");
	}
	
	@Test
	void eliminarArchivoTest() {
		utilidadesFileHelper.eliminarArchivo("");
	}
	
	@Test
	void buscarArchivoTest() {
		utilidadesFileHelper.buscarArchivo("test");
	}

}
