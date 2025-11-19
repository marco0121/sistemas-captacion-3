/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.main;

import com.baz.captacion.jobs.commons.helper.PortabilidadMainInitHelper;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.unificacionalnova.cntrl.DecifradoPortabilidadCntrl;

/**
 * 
 */
public class DecifradoRespuestasPortabilidadInit {
	/**
	 * Metodo principal para generar el archivo unificado BAZE40127.20.F1aammdd
	 * de las solicitudes de portabilidad que se generan desde BAZ.
	 * 
	 * @param args sin argumentos enviados
	 */
	public static void main(String[] args) {
		// Mensaje para idicar que se ha iniciado el proceso
		String mensaje = "*****Iniciando proceso de decifrado de archivos respuesta para portabilidad "
				+ "de nomina generadas desde BAZ*****";
		//
		PortabilidadMainInitHelper portabilidadMainInitHelper = new PortabilidadMainInitHelper();
		//
		portabilidadMainInitHelper.cambiarDirectorioLogs(mensaje);
		//
		DecifradoPortabilidadCntrl decifradoPortabilidadCntrl = new DecifradoPortabilidadCntrl();
		//
		decifradoPortabilidadCntrl.decifradoPortabilidadControl("respuestaDecifrado");
		//
		mensaje = "*****Fin de proceso de decifrado de archivos respuesta para portabilidad "
				+ "de nomina generadas desde BAZ*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}

}
