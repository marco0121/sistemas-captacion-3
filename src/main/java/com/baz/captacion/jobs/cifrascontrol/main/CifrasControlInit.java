package com.baz.captacion.jobs.cifrascontrol.main;

import com.baz.captacion.jobs.cifrascontrol.cntrl.CifrasControlCntrl;
import com.baz.captacion.jobs.cifrascontrol.utilidades.ConstantesCifrasControl;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;

/**
 * 
 * @author Alexis Alan Martinez Crespo
 *
 */
public final class CifrasControlInit {

	/**
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		// Logs cambio de directorio
		String userDir = System.getProperty("user.dir");
		String mensaje = "***** Directorio del usuario: " + userDir;
		// Validar ruta en que se esta ejecutando el jar
		userDir = UtilidadesCommons.obtenerUserDir(userDir);
		// Setear en jboss.server.base.dir el directorio base de ejecucion
		System.setProperty(ConstantesCommons.DIR_CONFIG_BASE, userDir);
		// Log de verificacion de directorio cambiado
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		mensaje = "***** Directorio modificado: *****" + userDir;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Inicia proceso
		mensaje = "*****Iniciando proceso de generacion de reporte mensual " + "de folios de cifras control*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Procesar reporte
		CifrasControlCntrl.consultarReporteCifrasControl(ConstantesCifrasControl.CLAVESSP.SP_00004);
		// Mensaje fin proceso
		mensaje = "*****Fin del proceso de reporte mensual de folios de cifras control*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}
}
