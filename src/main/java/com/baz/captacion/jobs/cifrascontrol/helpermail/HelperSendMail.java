package com.baz.captacion.jobs.cifrascontrol.helpermail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Properties;

import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.reversocaja.helper.ReporteReversosHelper;

import jakarta.activation.DataHandler;
import jakarta.activation.DataSource;
import jakarta.mail.Message;
import jakarta.mail.Multipart;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;
import jakarta.mail.internet.MimeUtility;
import jakarta.mail.util.ByteArrayDataSource;

/**
 * @author Alexis Alan Martinez Crespo
 *
 */
public final class HelperSendMail {
	// Propiedad que guarda los destinatarios
	private static final String SECCION_MAIL_REVERSOCAJA = "campanias.mail";
	private static final String TXT_MES = "_MES_";
	private static final String PROP_BODY_CON_REPORTE_ADJUNTO = "reporte.body.conadjunto.";
	private static final String PROP_REPORTE_SUBJECT = "reporte.subject";

	/**
	 * Constructor vacio
	 */
	private HelperSendMail() {
		// Metodo con fines de sonar
	}

	/**
	 * Metodo para preparar el correo a enviar
	 * 
	 * @param byteArrayOutputS
	 * @param mes
	 * @param propiedadDestinatarios
	 */
	public static void sendMail(ByteArrayOutputStream byteArrayOutputS, String mes, String propiedadDestinatarios) {
		// varibale para mensaje de log
		String mensaje = "Entrando a senMail...";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// try -catch
		try {
			// Carga de archivo properties
			Propiedades propertiesArchivo = new Propiedades();
			// parametros para enviar correo
			Map<String, Object> maParametrosCorreo = UtilidadesCommons.obtenerParametrosCorreo(SECCION_MAIL_REVERSOCAJA,
					ConstantesCommons.KEY_FROM, ConstantesCommons.CARACTERES.VACIO, ConstantesCommons.CARACTERES.VACIO,
					propiedadDestinatarios);
			// Variable para concatenar cadenas
			StringBuilder propiedad = new StringBuilder();
			// agregar cadena 
			propiedad.append(PROP_REPORTE_SUBJECT).append(ConstantesCommons.CARACTERES.PUNTO).append("mensual");
			// subject de correo
			String subject = String
					.valueOf(propertiesArchivo.obtenValorParametro(SECCION_MAIL_REVERSOCAJA, propiedad.toString()));
			// reemaplzar variable para subject
			subject = subject.replace(TXT_MES, mes.trim());
			// Se obtienen los destinatarios
			String dataDestinatarios = maParametrosCorreo.get(ConstantesCommons.KEY_DESTINATARIOS).toString();
			//
			mensaje = "Destinatarios: " + dataDestinatarios;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Se transforman los destinatarios a un arreglo
			StringBuilder propiedadBody = new StringBuilder();
			// agregar cadena
			propiedadBody.append(PROP_BODY_CON_REPORTE_ADJUNTO).append("mensual");
			// crear body de correo
			String bodyCorreo = String
					.valueOf(propertiesArchivo.obtenValorParametro(SECCION_MAIL_REVERSOCAJA, propiedadBody.toString()));
			// reemplazar variabel en body de correo
			bodyCorreo = bodyCorreo.replace(TXT_MES, mes.trim());
			//
			mensaje = "Body del correo antes de agregar plantilla: " + bodyCorreo;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Crear el body con la plantilla HTML
			String nombrePlantillaReportes = "plantilla_reporte_reversoscaja.html";
			// agregar plantilla al body de correo
			bodyCorreo = ReporteReversosHelper.crearBodyCorreoConPlantillaHtml(subject, bodyCorreo,
					nombrePlantillaReportes);
			// Propiedades que guardan la config del servidor de correo
			Properties propsMail = prepareSendMail(propertiesArchivo);
			/*
			 * Crear una instancia de Session en donde almacenar la configuración del
			 * servidor de correo
			 */
			Session session = Session.getInstance(propsMail);
			MimeMessage message = new MimeMessage(session);
			// remitentes de correo
			String remitente = maParametrosCorreo.get(ConstantesCommons.KEY_FROM).toString();
			// Se transforman los destinatarios a un arreglo
			String[] destinatarios = dataDestinatarios.split(",");
			// agregar acento a subject
			String subjectReplace = subject.replace("validaci&oacute;n", "validación");
			// acento en utf8
			byte[] bytes = subjectReplace.getBytes(StandardCharsets.UTF_8);
			String utf8EncodedString = new String(bytes, StandardCharsets.UTF_8);
			// agreagra subject con acento
			message.setSubject(utf8EncodedString);
			// agregar los remitentes
			message.setFrom(new InternetAddress(remitente));
			// revision de destinatarios
			for (String correo : destinatarios) {
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(correo));
			}
			// mensaje a log
			mensaje = " ****** Enviando correo ******* ";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// variable mulitpart
			Multipart multipart = new MimeMultipart();
			// Agregando archivo adjunto
			MimeBodyPart attachBody = new MimeBodyPart();
			// variable messageBody
			MimeBodyPart messageBody = new MimeBodyPart();
			// agregar plantilla al mensaje de correo
			messageBody.setContent(bodyCorreo, "text/html");
			// agregar archivo
			multipart.addBodyPart(messageBody);
			// agregar file
			multipart.addBodyPart(attachBody);
			// obtener excel antes crado
			InputStream archivoAdjunto = new ByteArrayInputStream(byteArrayOutputS.toByteArray());
			// Tipo MIME del archivo adjunto
			DataSource source = new ByteArrayDataSource(archivoAdjunto, "application/octet-stream");
			attachBody.setDataHandler(new DataHandler(source));
			// Nombre del archivo adjunto
			attachBody.setFileName(MimeUtility.encodeText("ReporteFolios" + mes.trim() + ".xlsx"));
			// agregar al content
			message.setContent(multipart);
			// guardar cambios del mensaje a envier
			message.saveChanges();
			// enviar correo
			Transport transport = session.getTransport("smtp");
			transport.connect(propsMail.getProperty(ConstantesCommons.MAILHOST), 
					Integer.valueOf(propsMail.getProperty(ConstantesCommons.MAILPORT)), 
					ConstantesCommons.CARACTERES.VACIO,
					ConstantesCommons.CARACTERES.VACIO);
			transport.sendMessage(message, message.getAllRecipients());
			transport.close();
			// mensaje a log
			mensaje = "**** Correo enviado !!! ******";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		} 
		catch (Exception e) {
			// Se obtiene el toString de la excepcion generada
			String msgExcepcion = UtilidadesCommons.getMessageException(e);
			mensaje = "Ocurrio un error al enviar el correo electronico: " + msgExcepcion;
			// Se escribe el error en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}
	}

	/**
	 * preparar servidor para envio de correo
	 * @param propertiesArchivo
	 */
	private static Properties prepareSendMail(Propiedades propertiesArchivo) {
		//
		String mensaje = "Entrando a prepareSendMail...";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// IP del servidor de correo
		String host = propertiesArchivo.obtenValorParametro(ConstantesCommons.PROPERTIES_SECCION_SERVIDOR_CORREO,
				"host");
		// Puerto del servidor de correo
		String port = propertiesArchivo.obtenValorParametro(ConstantesCommons.PROPERTIES_SECCION_SERVIDOR_CORREO,
				"port");
		// Connection timeout
		String connectionTimeout = propertiesArchivo
				.obtenValorParametro(ConstantesCommons.PROPERTIES_SECCION_SERVIDOR_CORREO, "connectiontimeout");
		// timeout
		String timeout = propertiesArchivo.obtenValorParametro(ConstantesCommons.PROPERTIES_SECCION_SERVIDOR_CORREO,
				"timeout");
		//Mensaje en log
		mensaje = "Servidor de correo: " + host + ":" + port;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Propiedades que guardan la config del servidor de correo
		Properties propsMail = new Properties();
		// Setear el host del servidor de correo
		propsMail.setProperty(ConstantesCommons.MAILHOST, host);
		// Setear el puerto del servidor de correo
		propsMail.setProperty(ConstantesCommons.MAILPORT, port);
		// Setear el Connection timeout
		propsMail.setProperty(ConstantesCommons.MAILCONTIMEOUT, connectionTimeout);
		// Setear el timeout
		propsMail.setProperty(ConstantesCommons.MAILTIMETOUT, timeout);
		// return
		return propsMail;
	}

}
