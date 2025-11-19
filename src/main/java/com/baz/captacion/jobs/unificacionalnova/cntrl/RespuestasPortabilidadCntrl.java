/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.cntrl;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.unificacionalnova.helper.RespuestasPortabilidadHelper;

/**
 * @author mlara
 *
 */
public class RespuestasPortabilidadCntrl extends UnificacionPortabilidadCntrl {
	
	RespuestasPortabilidadHelper respuestasPortabilidadHelper;
	
	/**
	 * Constructor de clase
	 */
	public RespuestasPortabilidadCntrl() {
		respuestasPortabilidadHelper = new RespuestasPortabilidadHelper();
	}
	
	public String unificarArchivosRespuestasPortabilidad() {
		
		String tipoArchivos = "respuestas";
		String opcionArchivoAlnovaOriginal = "respuestasAlnovaBazOriginal";
		String opcionArchivoAlnovaUnificado = "respuestasAlnovaBazUnificado";
		String opcionArchivoFinacleCifrado = "archivoCifradoRespuestasFinacle";
		String opcionArchivoFinacleDesCifrado = "archivoDescifradoRespuestasFinacle";
		int longitudUsoFuturoSumario = ConstantesCommons.DOS_CINCO_CINCO;
		
		return unificarArchivosPortabilidadNomina(tipoArchivos, opcionArchivoAlnovaOriginal, 
				opcionArchivoAlnovaUnificado, opcionArchivoFinacleCifrado, 
				opcionArchivoFinacleDesCifrado, longitudUsoFuturoSumario);
	}

	@Override 
	public String crearLineaAlnova(String lineaFileFinacle, String numeroDeSecuencia) {
		return respuestasPortabilidadHelper.crearLineaAlnova(lineaFileFinacle, numeroDeSecuencia);
	}
	
}
