/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.cntrl;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.unificacionalnova.helper.SolicitudesPortabilidadHelper;

/**
 * @author mlara
 *
 */
public class SolicitudesPortabilidadCntrl extends UnificacionPortabilidadCntrl {
	
	SolicitudesPortabilidadHelper solicitudesPortabilidadBazHelper;
	
	/**
	 * Constructor de clase
	 */
	public SolicitudesPortabilidadCntrl() {
		solicitudesPortabilidadBazHelper = new SolicitudesPortabilidadHelper();
	}
	
	/**
	 * 
	 * @return
	 */
	public String unificarArchivosSolicitudesPortabilidad() {
		
		String tipoArchivos = "solicitudes";
		String opcionArchivoAlnovaOriginal = "solicitudesAlnovaBazOriginal";
		String opcionArchivoAlnovaUnificado = "solicitudesAlnovaBazUnificado";
		
		String opcionArchivoFinacleCifrado = "archivoCifradoSolicitudesFinacle";
		String opcionArchivoFinacleDesCifrado = "archivoDescifradoSolicitudesFinacle";
		int longitudUsoFuturoSumario = ConstantesCommons.DOS_CINCO_CINCO;
		
		return unificarArchivosPortabilidadNomina(tipoArchivos, opcionArchivoAlnovaOriginal, 
				opcionArchivoAlnovaUnificado, opcionArchivoFinacleCifrado, 
				opcionArchivoFinacleDesCifrado, longitudUsoFuturoSumario);
	}

	/**
	 * 
	 */
	@Override 
	public String crearLineaAlnova(String lineaFileFinacle, String numeroDeSecuencia) {
		return solicitudesPortabilidadBazHelper.crearLineaAlnova(lineaFileFinacle, numeroDeSecuencia);
	}
}
