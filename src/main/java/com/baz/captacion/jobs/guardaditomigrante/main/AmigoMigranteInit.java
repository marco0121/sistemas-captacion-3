package com.baz.captacion.jobs.guardaditomigrante.main;

import java.io.FileNotFoundException;

import com.baz.captacion.jobs.commons.helper.PortabilidadMainInitHelper;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.guardaditomigrante.cntrl.AperturaAmigoMigranteCtrl;
/**
 * @author Javier Mendoza Leon.
 * 
 */
public class AmigoMigranteInit {
	//Clase para probar el job en osf.
	public static void main(String[] args) {
		String mensaje = "*****Iniciando proceso de AperturaAmigoMigrante *****";  
		
		PortabilidadMainInitHelper portabilidadMainInitHelper = new PortabilidadMainInitHelper();
		portabilidadMainInitHelper.cambiarDirectorioLogs(mensaje);
		
		// Comienza proceso de AperturaAmigoMigrante. 
		int prueba = 1; 
		try {
			AperturaAmigoMigranteCtrl.procesarArchivo(prueba);
		} 
		catch (FileNotFoundException e) {
			String msgExcepcion = UtilidadesCommons.getMessageException(e);
			UtilidadesCommons.escribirMensajeEnLog("Ocurrio un problema al procesar el archivo: " 
				+ msgExcepcion);
		} 
		// Mensaje para idicar que se ha finalizado el proceso
		mensaje = "*****Fin del proceso de AperturaAmigoMigrante*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje); 
	}
}
