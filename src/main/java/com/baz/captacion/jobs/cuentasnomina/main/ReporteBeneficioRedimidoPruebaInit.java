package com.baz.captacion.jobs.cuentasnomina.main;

import java.sql.SQLException;

import com.baz.captacion.jobs.commons.helper.PortabilidadMainInitHelper;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.cuentasnomina.cntrl.ReporteBeneficioRedimidoCntrl;
import com.baz.captacion.jobs.cuentasnomina.utilidades.ConstantesNomina;

public class ReporteBeneficioRedimidoPruebaInit {
	
	/**
	 * @param args argumentos enviados desde la linea de comendos
	 * @throws SQLException
	 */
	public static void main(String[] args ) { 
		// Mensaje para idicar que se ha iniciado el proceso
		String mensaje = "*****Iniciando proceso de Reporte Beneficio Redimido  Prueba*****";  
		
		PortabilidadMainInitHelper portabilidadMainInitHelper = new PortabilidadMainInitHelper();
		portabilidadMainInitHelper.cambiarDirectorioLogs(mensaje);
		int prueba = 1;
		// Comienza proceso de Truncado de tabla. 
		ReporteBeneficioRedimidoCntrl.consultarReporteBeneficioRedimido(ConstantesNomina.CLAVESSP.SP_00007, prueba, 0);
		// Mensaje para idicar que se ha finalizado el proceso
		mensaje = "*****Fin del proceso de Reporte Beneficio  Redimido Prueba*****";	
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}


} 
