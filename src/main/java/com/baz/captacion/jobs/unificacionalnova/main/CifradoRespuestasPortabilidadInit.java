/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.main;

import com.baz.captacion.jobs.commons.helper.PortabilidadMainInitHelper;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.unificacionalnova.cntrl.CifradoPortabilidadCntrl;

/**
 * 
 */
public class CifradoRespuestasPortabilidadInit {

	/**
	 * Metodo principal para generar el archivo unificado BAZE40127.20.F1aammdd de
	 * las solicitudes de portabilidad que se generan desde BAZ.
	 * 
	 * @param args sin argumentos enviados
	 */
	public static void main(String[] args) {
		// Mensaje para idicar que se ha iniciado el proceso
		String mensaje = "*****Iniciando proceso de cifrado de archivos respuesta para portabilidad "
				+ "de nomina generadas desde BAZ*****";
		//
		PortabilidadMainInitHelper portabilidadMainInitHelper = new PortabilidadMainInitHelper();
		//
		portabilidadMainInitHelper.cambiarDirectorioLogs(mensaje);
		// Crear objeto de cifradoCntrl
		CifradoPortabilidadCntrl cifradoPortabilidadCntrl = new CifradoPortabilidadCntrl();
		// Obtener valor
		String estatus = cifradoPortabilidadCntrl.obtenerEstatus("archivos.cifrado");
		//
		UtilidadesCommons.escribirMensajeEnLog("Estatus proceso cifrado " + estatus);
		// Validar valor (Desarrollo momentaneo)
		if ("1".equals(estatus)) {
			//
			cifradoPortabilidadCntrl.cifradoPortabilidadControl("respuestaCifrado");
		}
		//
		mensaje = "*****Fin de proceso de cifrado de respuestas de portabilidad  "
				+ "de nomina generadas desde BAZ*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}

}
