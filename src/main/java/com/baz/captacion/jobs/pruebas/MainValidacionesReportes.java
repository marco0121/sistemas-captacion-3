/**
 * 
 */
package com.baz.captacion.jobs.pruebas;

import java.util.HashMap;
import java.util.Map;

import com.bancoazteca.captacion.log.cntrl.LogueoConsola;
import com.bancoazteca.captacion.log.cntrl.LogueoDetalle;
import com.baz.captacion.jobs.commons.helper.MailHelper;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.reversocaja.dao.ReporteReversosDao;
import com.baz.captacion.jobs.reversocaja.utilidades.ConstantesReversos;

/**
 * @author mlara
 *
 */
public class MainValidacionesReportes {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		String userDir = System.getProperty("user.dir");
		String mensajeDirOriginal = "***** Directorio actual del usuario: " + userDir;
		
		// Validar ruta en que se esta ejecutando el jar
		userDir = UtilidadesCommons.obtenerUserDir(userDir);
		
		// Setear en jboss.server.base.dir el directorio base de ejecucion
		System.setProperty(ConstantesCommons.DIR_CONFIG_BASE, userDir);

		//
		LogueoDetalle.logInfo(mensajeDirOriginal);
		LogueoConsola.logInfo(mensajeDirOriginal);
		//
		String mensaje = "***** Directorio de usuario modificado a: *****" + userDir;
		LogueoDetalle.logInfo(mensaje);
		LogueoConsola.logInfo(mensaje);
		
		// Mensaje para idicar que se ha iniciado el proceso
		mensaje = "*****Iniciando proceso de prueba*****";
		LogueoDetalle.logInfo(mensaje);
		LogueoConsola.logInfo(mensaje);
		String subject = "Prueba de envio de correo";
		String from = "notificacionCaptacion@bancoazteca.com.mx";
		String[] dataDestinatarios = {"marco.larac@elektra.com.mx"};
		String bodyCorreo = "Este mensaje es una prueba para validar funcionalidad de los jobs";
		Map<String, String> metadatosArchivoAdjunto = new HashMap<>();
		String nombreProperties = ConstantesReversos.PROPERTIES_REVERSO_CAJA;
		MailHelper.sendMail(subject, from, dataDestinatarios,
				bodyCorreo, null, metadatosArchivoAdjunto);
		
		mensaje = ":::::::::: FIN ENVIO DE CORREO ::::::::::";
		// Finaliza prueba de envio de correo
		
		// Agregar la prueba que llame al SP que ejecuta el reporte
		
		//
		mensaje = "INICIANDO REPORTE DIARIO :::::::::::::::::::::::::::::::::::::::::::::::::";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
		Response response = ReporteReversosDao.consultarFoliosReversoCaja(
				ConstantesReversos.CLAVESSP.SP_00001);
		
		int codigoOp = response.getCodigoOperacion();
		String mensajeAux = response.getMensaje();
		String detalleMensaje = response.getDetalleMensaje();
		String tipoMensaje = response.getTipoMensaje();
		
		String mensajeLog = "CODIGO OPERACION: " + codigoOp + " TIPO MENSAJE: " + tipoMensaje 
				+ " MENSAJE: " + mensajeAux 
				+ " DETALLE MENSAJE: " + detalleMensaje;
		UtilidadesCommons.escribirMensajeEnLog(mensajeLog);
		mensaje = "FIN REPORTE DIARIO.............................";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
		mensaje = "INICIANDO REPORTE MENSUAL :::::::::::::::::::::::::::::::::::::::::::::::::";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
		response = ReporteReversosDao.consultarFoliosReversoCaja(
				ConstantesReversos.CLAVESSP.SP_00002);
		codigoOp = response.getCodigoOperacion();
		mensajeAux = response.getMensaje();
		detalleMensaje = response.getDetalleMensaje();
		tipoMensaje = response.getTipoMensaje();
		
		mensajeLog = "CODIGO OPERACION: " + codigoOp + " TIPO MENSAJE: " + tipoMensaje 
				+ " MENSAJE: " + mensajeAux 
				+ " DETALLE MENSAJE: " + detalleMensaje;
		UtilidadesCommons.escribirMensajeEnLog(mensajeLog);
		mensaje = "FIN REPORTE MENSUAL.............................";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
	}

}
