package com.baz.captacion.jobs.cuentasnomina.helper;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.helper.MailHelper;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.cuentasnomina.entity.ResponseReporte;
import com.baz.captacion.jobs.cuentasnomina.utilidades.ConstantesNomina;
import com.baz.captacion.jobs.unificacionalnova.utilidades.UtilidadesUnificacionPortabilidad;

import jakarta.activation.DataHandler;
import jakarta.activation.DataSource;
import jakarta.mail.Multipart;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.internet.MimeUtility;
import jakarta.mail.util.ByteArrayDataSource;

public final class EnvioCorreoHelper {

	static UtilidadesUnificacionPortabilidad utilidadesUnificacionPortabilidad;

	private static final String ENVIO_CORREO_CN = "cuentas.nomina.mail";
	private static final String ENVIO_CORREO_AM = "amigo.migrante.mail";
	private static final String ASUNTO_CN = "[Jobs Cuentas Nomina] Registro de Cuentas";
	private static final String ASUNTO_AM = "Reporte Aperturas Guardadito Migrante ";
	private static final String ASUNTO_REPORTE_CN = "Reporte Beneficio Redimido Cuentas de Nómina "; 
	private static final String ENVIO_CORREO_GENERICO = "notificaciones.sistemas.centrales.generico";
	private static final String DESTINATARIOS_CORREO_GENERICO = "DESTINATARIO";
	// Variable para destinatarios
	private static final String PROP_REPORTE_DESTINATARIOS = "destinatarios.reporte";
	
	// Variable para destinatarios de prueba
	private static final String DESTINATARIOS_PRUEBA = "destinatarios.prueba";
	private static final String EMAIL_PRUEBA = "envio.mail"; 
	

	private EnvioCorreoHelper() {

	}

	/**
	 * Metodo para envio de correos
	 * 
	 * @param mensajeCorreo
	 * @param tipoCorreo
	 * @param estatusEnvio
	 */
	public static void enviarCorreo(String mensajeCorreo, int tipoCorreo, String estatusEnvio,
			InputStream archivoAdjunto, Map<String, String> metadatosArchivoAdjunto, int prueba) {
		String encabezado = "";
		String estatusCorreo = "";
		Propiedades properties = new Propiedades();
		// Exito Clientes Nomina
		if (tipoCorreo == ConstantesCommons.NUMERO.UNO) {
			encabezado = "<b>Estimados usuarios, se comparte el resultado del proceso de: <br>"
					+ "\"Lectura del archivo de marca clientes de nómina\"</b><br><br>";

			estatusCorreo = properties.obtenValorParametro(ENVIO_CORREO_CN, estatusEnvio);
			mensajeCorreo = properties.obtenValorParametro(ConstantesNomina.SECCION_EMAIL_CN,
					ConstantesNomina.BODY_INSERCION_EXITOSA_CN) + mensajeCorreo;
			UtilidadesCommons.escribirMensajeEnLog("Estatus envío del correo: " + estatusCorreo);

			if ("1".equals(estatusCorreo)) {
				// Remitente para las notificaciones
				String remitente = properties.obtenValorParametro(ENVIO_CORREO_CN, ConstantesNomina.REMITENTE);
				// Destinatarios de las notificaciones
				String cadenaDestinatarios = properties.obtenValorParametro(ENVIO_CORREO_CN,
						ConstantesNomina.DESTINATARIOS);
				// Cadena con los correos de los destinatarios
				String[] destinatarios = StringUtils.split(cadenaDestinatarios, ",");

				// Enviar correo.
				MailHelper.sendMail(ASUNTO_CN, remitente, destinatarios, encabezado + mensajeCorreo, null, null);
			}
		}
		// Error.Clientes Nomina
		if (tipoCorreo == ConstantesCommons.NUMERO.DOS) {
			encabezado = "<b>Estimados usuarios, se comparte el resultado del proceso de: <br>"
					+ "\"Lectura del archivo de marca clientes de nómina\"</b><br><br>";

			estatusCorreo = properties.obtenValorParametro(ENVIO_CORREO_CN, estatusEnvio);
			mensajeCorreo = properties.obtenValorParametro(ConstantesNomina.SECCION_EMAIL_CN,
					ConstantesNomina.BODY_INSERCION_FALLIDA_CN) + mensajeCorreo;
			UtilidadesCommons.escribirMensajeEnLog("Estatus envío de correo: " + estatusCorreo);

			if ("1".equals(estatusCorreo)) {
				// Remitente para las notificaciones
				String remitente = properties.obtenValorParametro(ENVIO_CORREO_CN, ConstantesNomina.REMITENTE);
				// Destinatarios de las notificaciones
				String cadenaDestinatarios = properties.obtenValorParametro(ENVIO_CORREO_CN,
						ConstantesNomina.DESTINATARIOS);
				// Cadena con los correos de los destinatarios
				String[] destinatarios = StringUtils.split(cadenaDestinatarios, ",");

				// Enviar correo.
				MailHelper.sendMail(ASUNTO_CN, remitente, destinatarios, encabezado + mensajeCorreo, null, null);
			}
		}

		if (tipoCorreo == ConstantesCommons.NUMERO.TRES) {
			encabezado = mensajeCorreo;
			String cadenaDestinatarios;
			estatusCorreo = properties.obtenValorParametro(ENVIO_CORREO_AM, estatusEnvio);
			//
			UtilidadesCommons.escribirMensajeEnLog("Estatus envío de correo: " + estatusCorreo);

			if ("1".equals(estatusCorreo)) {
				// Remitente para las notificaciones
				String remitente = properties.obtenValorParametro(ENVIO_CORREO_AM, ConstantesNomina.REMITENTE);
				if (prueba == ConstantesCommons.NUMERO.UNO) {
					// Destinatarios de las notificaciones
					cadenaDestinatarios = properties.obtenValorParametro(EMAIL_PRUEBA, DESTINATARIOS_PRUEBA);
				} 
				else {
					// Destinatarios de las notificaciones
					cadenaDestinatarios = properties.obtenValorParametro(ENVIO_CORREO_AM,
							ConstantesNomina.DESTINATARIOS);
				}
				// Cadena con los correos de los destinatarios
				String[] destinatarios = StringUtils.split(cadenaDestinatarios, ",");

				// Enviar correo.
				MailHelper.sendMail(ASUNTO_AM, remitente, destinatarios, encabezado, archivoAdjunto,
						metadatosArchivoAdjunto);
			}
		}
	}

	public static void enviarCorreoReporte(ByteArrayOutputStream byteArrayOutputS, 
			ResponseReporte response, String mensajeCorreo, int prueba ) {
		String msgExcepcion ;
		String mensaje;
		String encabezado = "Estimados usuarios, se comparte el reporte Beneficio "
				+ "Redimido Cuentas de Nómina " ;
		String cadenaDestinatarios = "";
		Propiedades properties = new Propiedades();
		try {
			// Remitente para las notificaciones
			String remitente = properties.obtenValorParametro(ENVIO_CORREO_CN, ConstantesNomina.REMITENTE);
			// Es un correo de prueba, se envia a los destinatarios de des.
			if(prueba == ConstantesCommons.NUMERO.UNO) {
				// Destinatarios de las notificaciones
				cadenaDestinatarios = properties.obtenValorParametro(EMAIL_PRUEBA,
						DESTINATARIOS_PRUEBA);
				mensajeCorreo = mensajeCorreo + " PRUEBA";
			}
			// No es un correo de prueba, se envia a los destinatarios de prod.
			if(prueba == ConstantesCommons.NUMERO.CERO) {
				if(response.getCodigoOperacion() == ConstantesCommons.NUMERO.CERO) {
				// Destinatarios de las notificaciones
				cadenaDestinatarios = properties.obtenValorParametro(ENVIO_CORREO_GENERICO,
						DESTINATARIOS_CORREO_GENERICO); 
				// Cadena con los correos de los destinatarios
				String[] destinatarios = StringUtils.split(cadenaDestinatarios, ",");
				MailHelper.sendMail(ASUNTO_REPORTE_CN, remitente, destinatarios,mensajeCorreo, null, 
						null);
				return;
				}
				else {
					// Destinatarios de las notificaciones
					cadenaDestinatarios = properties.obtenValorParametro(ENVIO_CORREO_CN,
							PROP_REPORTE_DESTINATARIOS); 
				} 
			}
			// Cadena con los correos de los destinatarios
			String[] destinatarios = StringUtils.split(cadenaDestinatarios, ",");

			if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
				// obtener excel antes crado
				InputStream archivoAdjunto = new ByteArrayInputStream(byteArrayOutputS.toByteArray());
				Map<String, String> metadatosArchivoAdjunto = new HashMap<>();
				metadatosArchivoAdjunto.put("tipoDeMime", "application/octet-stream");
				metadatosArchivoAdjunto.put("nombreArchivoAdjunto", "Beneficio Redimido Cuentas de Nómina.xlsx");

				// Enviar correo.
				MailHelper.sendMail(ASUNTO_REPORTE_CN, remitente, destinatarios, encabezado + mensajeCorreo, archivoAdjunto,
						metadatosArchivoAdjunto);
			}
			
			if (response.getCodigoOperacion()==ConstantesCommons.NUMERO.DOS) {
				// Enviar correo no se encontraaron dattos,
				MailHelper.sendMail(ASUNTO_REPORTE_CN, remitente, destinatarios, mensajeCorreo, null,
						null);
			}
		}
		catch (Exception e){
			msgExcepcion = UtilidadesCommons.getMessageException(e); 
			mensaje = "Error enviar Correo:  " + msgExcepcion;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}
	} 
}
