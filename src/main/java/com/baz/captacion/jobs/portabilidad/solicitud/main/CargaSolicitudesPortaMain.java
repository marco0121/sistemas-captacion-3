package com.baz.captacion.jobs.portabilidad.solicitud.main;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.portabilidad.solicitud.ctrl.CargaSolicitudesPortaCtrl;
import com.baz.captacion.jobs.portabilidad.solicitud.utils.Constantes;
import com.baz.captacion.jobs.portabilidad.solicitud.utils.EntResponse;
import com.baz.captacion.jobs.portabilidad.solicitud.utils.EntResponseBD;
import com.baz.captacion.jobs.portabilidad.solicitud.utils.Response;

public class CargaSolicitudesPortaMain {

	/**
	 * Descripcion del metodo: Metodo main
	 */
	public static void main(String[] args ) {

		long tiempoInicio = System.currentTimeMillis();

		// Logs cambio de directorio
		String userDir = System.getProperty("user.dir"); 
		String mensaje = "***** Directorio del usuario: " + userDir + " *****";   
		// Validar ruta en que se esta ejecutando el jar
		userDir = UtilidadesCommons.obtenerUserDir(userDir);
		// Setear en jboss.server.base.dir el directorio base de ejecucion
		System.setProperty(ConstantesCommons.DIR_CONFIG_BASE, userDir);
		// Log de verificacion de directorio cambiado
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		mensaje = "***** Directorio modificado: " + userDir + " *****" ;  
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		// Inicia proceso
		mensaje = "***** INICIANDO PROCESO *****";  
		UtilidadesCommons.escribirMensajeEnLog(mensaje); 

		mensaje = "________________________________________________________";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		UtilidadesCommons.escribirMensajeEnLog("TRUNCAR TABLA TEMPORAL");
		Response responseTruncar = CargaSolicitudesPortaCtrl.truncarTabla(Constantes.SP_00001);
		UtilidadesCommons.escribirMensajeEnLog("Codigo operacion : " + responseTruncar.getCodigoOperacion());
		UtilidadesCommons.escribirMensajeEnLog("Codigo mensaje: " + responseTruncar.getMensaje());

		UtilidadesCommons.escribirMensajeEnLog("CARGAR TABLA TEMPORAL");
		EntResponse responseCargaTT = CargaSolicitudesPortaCtrl.consumer("BAZ.CBS.CAPTACION.PF.OPFIN.PORTASOLICITUD");
		UtilidadesCommons.escribirMensajeEnLog("Codigo operacion: " + responseCargaTT.getCodigoOperacion());
		UtilidadesCommons.escribirMensajeEnLog("Tipo mensaje: " + responseCargaTT.getTipoMensaje());
		UtilidadesCommons.escribirMensajeEnLog("Mensaje: " + responseCargaTT.getMensaje());
		UtilidadesCommons.escribirMensajeEnLog("Detalle mensaje: " + responseCargaTT.getDetalleMensaje());

		UtilidadesCommons.escribirMensajeEnLog("REALIZAR MERGE DE TT A TA");
		EntResponseBD responseMerge = CargaSolicitudesPortaCtrl.realizarMergeTabla(Constantes.SP_00003);
		UtilidadesCommons.escribirMensajeEnLog("Codigo operacion: " + responseMerge.getCodigoOperacion());
		UtilidadesCommons.escribirMensajeEnLog("Codigo mensaje: " + responseMerge.getMensaje());
		UtilidadesCommons.escribirMensajeEnLog("Registros insertados: " + responseMerge.getConteoUno());
		UtilidadesCommons.escribirMensajeEnLog("Registros no insertados: " + responseMerge.getConteoDos());
		
		if(responseCargaTT.getCodigoOperacion() == Constantes.CERO) {
			UtilidadesCommons.escribirMensajeEnLog("ENVIANDO EMAIL ...");
			CargaSolicitudesPortaCtrl.enviarEmail(responseCargaTT.getMensaje(), responseTruncar, responseCargaTT, responseMerge);
		}
		else {
			UtilidadesCommons.escribirMensajeEnLog("ENVIANDO EMAIL ...");
			CargaSolicitudesPortaCtrl.enviarEmail(null, responseTruncar, responseCargaTT, responseMerge);
		}

		mensaje = "________________________________________________________";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		mensaje = "***** Fin del proceso *****";	
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		long tiempoFin = System.currentTimeMillis();
		long tiempoEjecucionMillis = tiempoFin - tiempoInicio;
		double tiempoEjecucionSegundos = tiempoEjecucionMillis / Constantes.MIL;
		UtilidadesCommons.escribirMensajeEnLog("Tiempo de ejecución: " + tiempoEjecucionSegundos + " segundos");
	}

}
