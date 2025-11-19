/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.cntrl;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.unificacionalnova.helper.CancelacionesPortabilidadHelper;

/**
 * @author mlara
 *
 */
public class CancelacionesPortabilidadCntrl extends UnificacionPortabilidadCntrl {
	
	CancelacionesPortabilidadHelper cancelacionesPortabilidadBazHelper;
	
	/**
	 * Constructor de clase
	 */
	public CancelacionesPortabilidadCntrl() {
		cancelacionesPortabilidadBazHelper = new CancelacionesPortabilidadHelper();
	}
	
	public String unificarArchivosCancelacionesPortabilidad() {
		
		String tipoArchivos = "cancelaciones";
		String opcionArchivoAlnovaOriginal = "cancelacionesAlnovaBazOriginal";
		String opcionArchivoAlnovaUnificado = "cancelacionesAlnovaBazUnificado";
		String opcionArchivoFinacleCifrado = "archivoCifradoCancelacionesFinacle";
		String opcionArchivoFinacleDesCifrado = "archivoDescifradoCancelacionesFinacle";
		int longitudUsoFuturoSumario = ConstantesCommons.DOS_OCHENTA_CINCO;
		
		return unificarArchivosPortabilidadNomina(tipoArchivos, opcionArchivoAlnovaOriginal, 
				opcionArchivoAlnovaUnificado, opcionArchivoFinacleCifrado, 
				opcionArchivoFinacleDesCifrado, longitudUsoFuturoSumario);
	}

	@Override 
	public String crearLineaAlnova(String lineaFileFinacle, String numeroDeSecuencia) {
		return cancelacionesPortabilidadBazHelper.crearLineaAlnova(lineaFileFinacle, numeroDeSecuencia);
	}
}
