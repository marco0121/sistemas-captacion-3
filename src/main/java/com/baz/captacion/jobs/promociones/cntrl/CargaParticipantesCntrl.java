/**
 * 
 */
package com.baz.captacion.jobs.promociones.cntrl;

import org.apache.commons.lang3.StringUtils;

import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.helper.MailHelper;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.promociones.dao.CargaParticipantesDao;
import com.baz.captacion.jobs.promociones.util.ConstantesPromociones;
/**
 * Clase que contiene los metodos necesarios ejecutar un SP y enviar notificacion de ejecucion por email.
 * @author 10050796
 * @version 0.0.1
 */
public class CargaParticipantesCntrl {

	/** 
	 * Metodo constructor vacio 
	 */
	CargaParticipantesCntrl() {
		// Metodo con fines de sonar.
	}
	
	/**
	 * Metodo que crea un CallableStatement para ejecutar un SP.
	 * @author 10050796
	 * @return responsive generado por el servicio.
	 */
	public static Response dispararSp(String sp) {
		String mensaje = "";
		mensaje = "**Entrando a dispararSp**";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		Response response = CargaParticipantesDao.ejecutarSp(sp);
		// Agregar mensaje a log en consola con el codigo del SP 
		mensaje = "Regresando de ejecutar SP con codigo de operacion: " + response.getCodigoOperacion();
		UtilidadesCommons.escribirMensajeEnLog(mensaje); 
		UtilidadesCommons.escribirMensajeEnLog("" + response);  
		// Se manda un correo si fue exito o error.
		enviarEmail(response); 
        // Mensaje de response generado
		mensaje = "****** Fin de ejecucion de SP ******\n";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		return response;
	}
	
	/**
	 * Descripcion del metodo: Metodo que envia un correo, llama commons.helper.MailHelper
	 * 
	 * @param bodyCodigo : int 
	 * @param bodyMensaje : string
	 * 
	 * @author 10050796
	 * @return void
	 * 
	 */
	public static void enviarEmail(Response response) {
		String mensajeCorreo = null; 
		Propiedades propiedades= new Propiedades();
		//Si el proceso es exitoso.
		mensajeCorreo = "Finaliza proceso Carga de Participantes. "  + "<br><br>" + "Codigo de operacion: " + 
				response.getCodigoOperacion() + "<br>" + "Mensaje: " + response.getMensaje() ; 		
		String asunto =  ConstantesPromociones.ASUNTO_CORREO + ConstantesPromociones.COMPLEMENTO_ASUNTO_CORREO; 
		String remitente = propiedades.obtenValorParametro(ConstantesCommons.CORREO_GENERICO, 
				ConstantesCommons.REMITENTE_GENERICO);
		String cadenaDestinatarios = propiedades.obtenValorParametro(ConstantesCommons.CORREO_GENERICO, 
				ConstantesCommons.DESTINATARIO_GENERICO);
		// Cadena con los correos de los destinatarios
		String[] destinatarios = StringUtils.split(cadenaDestinatarios, ",");
		
		MailHelper.sendMail( asunto, remitente,	destinatarios, mensajeCorreo , null, null);  
	}

}
