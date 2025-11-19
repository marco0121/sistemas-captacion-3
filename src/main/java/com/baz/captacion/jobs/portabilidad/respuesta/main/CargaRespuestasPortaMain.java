package com.baz.captacion.jobs.portabilidad.respuesta.main;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.portabilidad.respuesta.ctrl.CargaRespuestasPortaCtrl;
import com.baz.captacion.jobs.portabilidad.respuesta.utils.Constantes;
import com.baz.captacion.jobs.portabilidad.respuesta.utils.EntResponse;
import com.baz.captacion.jobs.portabilidad.respuesta.utils.EntResponseBD;
import com.baz.captacion.jobs.portabilidad.respuesta.utils.Response;

public class CargaRespuestasPortaMain {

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
		Response responseTruncar = CargaRespuestasPortaCtrl.truncarTabla(Constantes.SP_00001);
		UtilidadesCommons.escribirMensajeEnLog("Codigo operacion : " + responseTruncar.getCodigoOperacion());
		UtilidadesCommons.escribirMensajeEnLog("Codigo mensaje: " + responseTruncar.getMensaje());

		UtilidadesCommons.escribirMensajeEnLog("CARGAR TABLA TEMPORAL");
		EntResponse responseCargaTT = CargaRespuestasPortaCtrl.consumer("BAZ.CBS.CAPTACION.PF.OPFIN.PORTARECEPCION");
		UtilidadesCommons.escribirMensajeEnLog("Codigo operacion: " + responseCargaTT.getCodigoOperacion());
		UtilidadesCommons.escribirMensajeEnLog("Tipo mensaje: " + responseCargaTT.getTipoMensaje());
		UtilidadesCommons.escribirMensajeEnLog("Mensaje: " + responseCargaTT.getMensaje());
		UtilidadesCommons.escribirMensajeEnLog("Detalle mensaje: " + responseCargaTT.getDetalleMensaje());

		UtilidadesCommons.escribirMensajeEnLog("REALIZAR UPDATE DE TT A TA");
		EntResponseBD responseMerge = CargaRespuestasPortaCtrl.realizarMergeTabla(Constantes.SP_00005);
		UtilidadesCommons.escribirMensajeEnLog("Codigo operacion: " + responseMerge.getCodigoOperacion());
		UtilidadesCommons.escribirMensajeEnLog("Codigo mensaje: " + responseMerge.getMensaje());
		UtilidadesCommons.escribirMensajeEnLog("Registros actualizados: " + responseMerge.getConteoUno());
		
		if(responseCargaTT.getCodigoOperacion() == Constantes.CERO) {
			UtilidadesCommons.escribirMensajeEnLog("ENVIANDO EMAIL ...");
			CargaRespuestasPortaCtrl.enviarEmail(responseCargaTT.getMensaje(), responseTruncar, responseCargaTT, responseMerge);
		}
		else {
			UtilidadesCommons.escribirMensajeEnLog("ENVIANDO EMAIL ...");
			CargaRespuestasPortaCtrl.enviarEmail(null, responseTruncar, responseCargaTT, responseMerge);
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
