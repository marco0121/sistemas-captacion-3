/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.main;

import com.baz.captacion.jobs.commons.helper.PortabilidadMainInitHelper;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.unificacionalnova.cntrl.SolicitudesPortabilidadCntrl;

/**
 * Clase SolicitudesPortabilidadBazInit
 * 
 * Clase de arranque del Job que genera el archivo unificado BAZE40127.20.F1aammdd.
 * Este se genera con los archivos de Alnova BAZE40127.20.1aammdd 
 * y el archivo de Finacle BSCAPPF.SOLICITUDPORTABILIDAD.ddmmyy.
 * 
 * El archivo de Finacle se encuentra cifrado y el archivo de Alnova viene en claro.
 * 
 * @author Marco Antonio Lara de la Cruz
 * @version 0.0.1
 *
 */
public class SolicitudesPortabilidadInit {

	/**
	 * Metodo principal para generar el archivo unificado BAZE40127.20.F1aammdd
	 * de las solicitudes de portabilidad que se generan desde BAZ.
	 * 
	 * @param args sin argumentos enviados
	 */
	public static void main(String[] args) {
		// Mensaje para idicar que se ha iniciado el proceso
		String mensaje = "*****Iniciando proceso de unificacion de archivos de las solicitudes de portabilidad "
				+ "de nomina generadas desde BAZ*****";
		//
		PortabilidadMainInitHelper portabilidadMainInitHelper = new PortabilidadMainInitHelper();
		//
		portabilidadMainInitHelper.cambiarDirectorioLogs(mensaje);
		//
		SolicitudesPortabilidadCntrl solicitudesPortabilidadBazCntrl = 
				new SolicitudesPortabilidadCntrl();
		//
		String resultadoFinal = solicitudesPortabilidadBazCntrl.unificarArchivosSolicitudesPortabilidad();
		//
		mensaje = "Resultado final proceso de unificacion de archivos de las solicitudes de portabilidad "
				+ "de nomina generadas desde BAZ: " + resultadoFinal;
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		mensaje = "*****Fin de proceso de unificacion de archivos de las solicitudes de portabilidad "
				+ "de nomina generadas desde BAZ*****";
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}
}
