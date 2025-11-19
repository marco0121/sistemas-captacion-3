/**
 * 
 */
package com.baz.captacion.jobs.reversocaja.main;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.reversocaja.cntrl.ReporteReversosCntrl;
import com.baz.captacion.jobs.reversocaja.utilidades.ConstantesReversos;

/**
 * Clase ReporteDiarioReversosInit
 * 
 * Clase principal para generar el reporte diario de reversos de caja
 * 
 * @author Marco Antonio Lara de la Cruz
 * @version 0.0.1
 *
 */
public class ReporteDiarioReversosInit {
	
	/**
	 * Metodo principal para generar el reporte diario de reversos de caja
	 * @param args argumentos enviados desde la linea de comandos
	 */
	public static void main(String[] args) {

		String userDir = System.getProperty("user.dir");
		String msgDirUsuario = "***** Directorio del usuario: " + userDir;
		
		// Validar ruta en que se esta ejecutando el jar
		userDir = UtilidadesCommons.obtenerUserDir(userDir);
				
		// Setear en jboss.server.base.dir el directorio base de ejecucion
		System.setProperty(ConstantesCommons.DIR_CONFIG_BASE, userDir);
		
		String mensaje = "***** Directorio modificado: *****" + userDir;
		UtilidadesCommons.escribirMensajeEnLog(msgDirUsuario + "  " + mensaje);
		
		// Mensaje para idicar que se ha iniciado el proceso
		mensaje = "*****Iniciando proceso de generacion de reporte diario " + "de folios de reverso de caja*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Tipo de reporte
		String tipoReporte = "reporte.diario";
		ReporteReversosCntrl.consultarReporteReversos(tipoReporte, ConstantesReversos.CLAVESSP.SP_00001);
		// Mensaje para idicar que se ha finalizado el proceso
		mensaje = "*****Fin del proceso de reporte diario de folios de reverso de caja*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}

}
