/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.main;

import com.baz.captacion.jobs.commons.helper.PortabilidadMainInitHelper;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.unificacionalnova.cntrl.CancelacionesPortabilidadCntrl;

/**
 * @author mlara
 *
 */
public class CancelacionesPortabilidadInit {
	
	/**
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		//
		String mensaje = "*****Iniciando proceso de cifrado de archivos solicitud para portabilidad "
				+ "de nomina generadas desde BAZ*****";
		//
		PortabilidadMainInitHelper portabilidadMainInitHelper = new PortabilidadMainInitHelper();
		//
		portabilidadMainInitHelper.cambiarDirectorioLogs(mensaje);
		//
		CancelacionesPortabilidadCntrl cancelacionesPortabilidadBazCntrl = 
				new CancelacionesPortabilidadCntrl();
		//
		String resultadoFinal = cancelacionesPortabilidadBazCntrl.unificarArchivosCancelacionesPortabilidad();
		
		mensaje = "Resultado final proceso de unificacion de cancelaciones de portabilidad de nómina: " + resultadoFinal;
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		mensaje = "*****Fin proceso de unificacion de cancelaciones de portabilidad de nómina*****";
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}

}
