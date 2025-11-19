/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.main;

import com.baz.captacion.jobs.commons.helper.PortabilidadMainInitHelper;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.unificacionalnova.cntrl.RespuestasPortabilidadCntrl;

/**
 * @author mlara
 *
 */
public class RespuestasPortabilidadInit {

	/**
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		// Mensaje para idicar que se ha iniciado el proceso
		String mensaje = "*****Iniciando proceso de unificacion de archivos de respuesta de solicitudes de portabilidad "
				+ " de nómina*****";
		//
		PortabilidadMainInitHelper portabilidadMainInitHelper = new PortabilidadMainInitHelper();
		//
		portabilidadMainInitHelper.cambiarDirectorioLogs(mensaje);
		//
		RespuestasPortabilidadCntrl respuestasPortabilidadCntrl = new RespuestasPortabilidadCntrl();
		//
		String resultadoFinal = respuestasPortabilidadCntrl.unificarArchivosRespuestasPortabilidad();
		
		mensaje = "Resultado final proceso de unificacion de archivos de respuesta de solicitudes de portabilidad "
				+ "de nomina: " + resultadoFinal;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
		mensaje = "*****Fin de proceso de unificacion de archivos de respuesta de solicitudes de portabilidad "
				+ "de nomina*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}
}
