package com.baz.captacion.jobs.promociones.main;

import com.baz.captacion.jobs.promociones.cntrl.CargaParticipantesCntrl;
import com.baz.captacion.jobs.promociones.util.ConstantesPromociones;
import com.baz.captacion.jobs.commons.helper.PortabilidadMainInitHelper;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;

public class CargaParticipantesInit {

    /**
     * Metodo que realiza lo siguiente:
     * Ejecuta un SP
     */
	public static void main(String[] args) {
		// Mensaje para idicar que se ha iniciado el proceso
		String mensaje = "*****Iniciando proceso de carga participantes  *****";
		
		PortabilidadMainInitHelper portabilidadMainInitHelper = new PortabilidadMainInitHelper();
		portabilidadMainInitHelper.cambiarDirectorioLogs(mensaje);
		
		CargaParticipantesCntrl.dispararSp(ConstantesPromociones.CLAVESSP.SP_00008);
		// Mensaje para idicar que se ha finalizado el proceso
		mensaje = "***** Fin del proceso de carga participantes*****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}
}
