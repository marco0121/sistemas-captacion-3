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
public class CifradoSolicitudesPortabilidadInit {
	/**
	 * Metodo principal para generar el archivo unificado BAZE40127.20.F1aammdd de
	 * las solicitudes de portabilidad que se generan desde BAZ.
	 * 
	 * @param args sin argumentos enviados
	 */
	public static void main(String[] args) {
		// Mensaje para idicar que se ha iniciado el proceso
		String mensaje = "*****Iniciando proceso de cifrado de archivos solicitud para portabilidad "
				+ "de nomina generadas desde BAZ*****";
		// Cresr objeto portabilidad
		PortabilidadMainInitHelper portabilidadMainInitHelper = new PortabilidadMainInitHelper();
		// Cambiar directorio de logs
		portabilidadMainInitHelper.cambiarDirectorioLogs(mensaje);
		// Crear objeto Cntrl
		CifradoPortabilidadCntrl cifradoPortabilidadCntrl = new CifradoPortabilidadCntrl();
		// Obtener valor de properties
		String estatus = cifradoPortabilidadCntrl.obtenerEstatus("archivos.cifrado");
		// mensaje de estatus
		UtilidadesCommons.escribirMensajeEnLog("Estatus proceso cifrado " + estatus);
		// Validar valor (Desarrollo momentaneo)
		if ("1".equals(estatus)) {
			// Realizar proceso cifrado
			cifradoPortabilidadCntrl.cifradoPortabilidadControl("solicitudCifrado");
		}
		// Mensaje de finalizacion
		mensaje = "*****Fin de proceso de cifrado de archivos solicitud para portabilidad "
				+ "de nomina generadas desde BAZ*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}

}
