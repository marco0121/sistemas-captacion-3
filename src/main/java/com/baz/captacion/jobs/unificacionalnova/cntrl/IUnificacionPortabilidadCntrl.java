/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.cntrl;

/**
 * @author mlara
 *
 */
public interface IUnificacionPortabilidadCntrl {
	
	String unificarArchivosPortabilidadNomina(String tipoArchivos,  String opcionArchivoAlnovaOriginal, 
			String opcionArchivoAlnovaUnificado, String opcionArchivoFinacleCifrado, 
			String opcionArchivoFinacleDesCifrado, int longitudUsoFuturoSumario);
	
	String crearLineaAlnova(String lineaFileFinacle, String numeroDeSecuencia);	
}
