/**
 * 
 */
package com.baz.captacion.jobs.reversocaja.main;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.reversocaja.cntrl.ReporteReversosCntrl;
import com.baz.captacion.jobs.reversocaja.utilidades.ConstantesReversos;

/**
 * Clase ReporteMensualReversosInit
 * 
 * Clase que principal que inicia la generación del reporte de
 * reversos de caja de manera mensual.
 * 
 * @author Marco Antonio Lara de la Cruz
 * @version 0.0.1
 *
 */
public class ReporteMensualReversosInit {
	
	/**
	 * @param args argumentos enviados desde la linea de comendos
	 */
	public static void main(String[] args) {
		
		String userDir = System.getProperty("user.dir");
		String msgDirUsuario = "***** Directorio del usuario: " + userDir;
		
		// Validar ruta en que se esta ejecutando el jar
		userDir = UtilidadesCommons.obtenerUserDir(userDir);
				
		// Setear en jboss.server.base.dir el directorio base de ejecucion
		System.setProperty(ConstantesCommons.DIR_CONFIG_BASE, userDir);
		
		UtilidadesCommons.escribirMensajeEnLog(msgDirUsuario);
		String mensaje = "***** Directorio modificado: *****" + userDir;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);		
		
		// Inicia proceso
		mensaje = "*****Iniciando proceso de generacion de reporte mensual " + "de folios de reverso de caja*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		// Tipo de reporte
		String tipoReporte = "reporte.mensual";
		ReporteReversosCntrl.consultarReporteReversos(tipoReporte, ConstantesReversos.CLAVESSP.SP_00002);
		
		// Mensaje fin proceso
		mensaje = "*****Fin del proceso de reporte mensual de folios de reverso de caja*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}

}
