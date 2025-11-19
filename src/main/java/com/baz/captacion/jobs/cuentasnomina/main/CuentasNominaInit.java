package com.baz.captacion.jobs.cuentasnomina.main;

import java.sql.SQLException;

import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.cuentasnomina.cntrl.CuentasNominaController;
import com.baz.captacion.jobs.cuentasnomina.utilidades.ConstantesNomina;
import com.baz.captacion.jobs.commons.helper.PortabilidadMainInitHelper;

/**
 * Clase CuentasNominaInit
 * Clase principal para ejecutar el proceso de insercion de datos .
 * 
 * @author Javier Mendoza Leon
 * Fecha: 28/08/2024
 *
 */
public class CuentasNominaInit {
	
	/**
	 * @param args argumentos enviados desde la linea de comendos
	 * @throws SQLException
	 */
	public static void main(String[] args ) { 
		// Mensaje para idicar que se ha iniciado el proceso
		String mensaje = "*****Iniciando proceso de registros de nomina *****";  
		
		PortabilidadMainInitHelper portabilidadMainInitHelper = new PortabilidadMainInitHelper();
		portabilidadMainInitHelper.cambiarDirectorioLogs(mensaje);
		
		// Comienza proceso de Truncado de tabla. 
		CuentasNominaController.truncarTablaNomina(ConstantesNomina.CLAVESSP.SP_00005);
		// Comienza proceso de lectura de archivo, e insercion de datos. 
		CuentasNominaController.procesarArchivo(ConstantesNomina.CLAVESSP.SP_00006); 
		// Mensaje para idicar que se ha finalizado el proceso
		mensaje = "*****Fin del proceso de CuentasNomina*****";	
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}

}
