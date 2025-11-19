/**
 * 
 */
package com.baz.captacion.jobs.commons.helper;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.unificacionalnova.utilidades.UtilidadesUnificacionPortabilidad;

/**
 * 
 */
public class PortabilidadMainInitHelper {

	/**
	 * 
	 */
	public void cambiarDirectorioLogs(String mensajeClase) {
		// Propiedad que hace referencia al directorio actual del usuario.
		String userDir = System.getProperty("user.dir");
		//
		String msgDirUsuario = "***** Directorio del usuario: " + userDir;
		// Validar la ruta en donde se esta ejecutando el jar
		userDir = UtilidadesCommons.obtenerUserDir(userDir);
		// Setear en jboss.server.base.dir el directorio base de ejecucion
		System.setProperty(ConstantesCommons.DIR_CONFIG_BASE, userDir);
		//
		String mensaje = "***** Directorio modificado: *****" + userDir;
		//
		UtilidadesCommons.escribirMensajeEnLog(msgDirUsuario + "  " + mensaje);
		// Mensaje para idicar que se ha iniciado el proceso
		UtilidadesCommons.escribirMensajeEnLog(mensajeClase);
		//
		mensaje = "Ejecutando proceso en el nodo: " + UtilidadesUnificacionPortabilidad.getIP();
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

	}

}
