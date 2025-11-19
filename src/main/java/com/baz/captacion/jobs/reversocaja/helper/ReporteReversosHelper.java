/**
 * 
 */
package com.baz.captacion.jobs.reversocaja.helper;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.helper.MailHelper;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.opencsv.CSVWriter;

/**
 * Clase ReporteReversosHelper
 * 
 * Clase que contiene los metodos de ayuda necesarios
 * para generar el reporte csv
 * 
 * @author Marco Antonio Lara de la Cruz
 * @version 0.0.1
 *
 */
public class ReporteReversosHelper {
	
	// Propiedad que guarda los destinatarios
	private static final String PROP_REPORTE_DESTINATARIOS = "reporte.destinatarios";
	// Propiedad que almacena el asunto del correo
	private static final String PROP_REPORTE_SUBJECT = "reporte.subject";
	// Propiedad del mensaje con reporte adjunto
	private static final String PROP_BODY_CON_REPORTE_ADJUNTO = 
			"reporte.body.conadjunto.";
	// Propiedad que almacena el mensaje cuando no hay datos
	private static final String PROP_BODY_SIN_OPERACION = 
			"reporte.body.sinoperacion.";
	// Propiedad que guarda el nombre del reporte adjunto
	private static final String PROP_NOMBRE_ADJUNTO = "reporte.nombre.adjunto.";
	// Propiedad que almacena el body del correo
	private static final String BODY = "body";
	private static final String NOMBRE_ADJUNTO = "nombre_adjunto";
	private static final String SUBJECT = "subject";
	private static final String SECCION_MAIL_REVERSOCAJA = "reversocaja.mail";
	private static final String TXT_DIA = "_DIA_";
	private static final String TXT_MES = "_MES_";
	private static final String DIARIO = "diario";

	/**
	 * Constructor por defecto sin parametros
	 */
	ReporteReversosHelper() {
		// Constructor por defecto sin parametros
	}
	
	/**
	 * Metodo que crea la ruta absoluta del archivo CSV temporal.
	 *
	 * @return Devuelve una cadena que contiene la ruta absoluta y nombre
	 * del archivo CSV.
	 */
	public static String crearRutaAbsolutaReporte(
			String tipoReporte, String extensionReporte){
		LocalDate fechaActual = LocalDate.now();
		// Crear nombre dinamico del reporte
		StringBuilder nombreReporteTmp = new StringBuilder()
				.append(tipoReporte).append("_").append(fechaActual)
				.append(extensionReporte);
		// Crear la ruta absoluta del archivo
		String rutaCarpetaLog = System.getProperty(ConstantesCommons.DIR_CONFIG_BASE) +
				File.separator + ConstantesCommons.CARPETA_LOG;
		
		return new StringBuilder()
		.append(rutaCarpetaLog).append(File.separator)
		.append(nombreReporteTmp).toString();
	}
	
	/**
	 * Metodo que escribe los datos de una lista en el archivo CSV temporal.
	 * 
	 * @param rutaAbsolutaReporteCsvTmp Cadena con la ruta absoluta del archivo CSV temporal
	 * @param listaConDatos Lista con los datos que se van a escribir al archivo.
	 * @return Devuelve un objeto de EntResponse que contiene el resultado de escribir 
	 * los datos en el archivo 
	 */
	public static Response escribirDatosEnArchivoCsv(String rutaAbsolutaReporteCsvTmp, 
			List<String[]> listaConDatos){
		
		Response response = null;
		String msgUsuario = "";
		
		try (
				// Crear un CSVWriter
				CSVWriter writer = new CSVWriter(
						new BufferedWriter(
								new OutputStreamWriter(
										new FileOutputStream(
												rutaAbsolutaReporteCsvTmp), StandardCharsets.UTF_8.name())))
			){
			// Escribir el contenido de la lista en el archivo csv
			writer.writeAll(listaConDatos);
			// Mensaje de respuesta exitosa
			msgUsuario = "Reporte csv creado correctamente.";
			// Crear response de exito
			response = new Response(
					ConstantesCommons.NUMERO.UNO, ConstantesCommons.TIPO_MENSAJE_EXITO, 
					msgUsuario, "---", null);
		}
		catch (IOException ioex) {
			String msgExcepcion = UtilidadesCommons.getMessageException(ioex);
			msgUsuario = "No fue posible crear el reporte csv. ";
			// Crear response con el error generado
			response = new Response(
					ConstantesCommons.NUMERO.CERO, ConstantesCommons.TIPO_MENSAJE_ERROR, 
					msgUsuario, msgExcepcion, null);
			
			msgUsuario = msgUsuario + msgExcepcion;
			// Escribir error generado en el log
			UtilidadesCommons.escribirMensajeEnLog(msgUsuario);
		}		

		return response;
	}
	
	/**
	 * Metodo contiene la lógica necesaria para realizar el envio del correo
	 * 
	 * @param rutaAbsolutaReporteCsvTmp Ruta absoluta del archivo csv temporal
	 * @param periodicidad Periodicidad del reporte
	 * @param flagSinArchivo Bandera que indica si va un archivo adjunto
	 * @param mes Mes en que se genera el reporte, esto aplica para el
	 * reporte mensual.
	 */
	public static void enviarCorreo(
			String rutaAbsolutaReporteCsvTmp, String periodicidad, 
			boolean flagSinArchivo, String mes) {
		
		/* Se obtiene en el properties los principales parametros 
		 * que son necesarios para realizar el envio del correo
		 */
		Map<String, Object> maParametrosCorreo = 
				UtilidadesCommons.obtenerParametrosCorreo(SECCION_MAIL_REVERSOCAJA,
				ConstantesCommons.KEY_FROM, ConstantesCommons.CARACTERES.VACIO, 
				ConstantesCommons.CARACTERES.VACIO, PROP_REPORTE_DESTINATARIOS);
		// Se crear el mensaje con el asunto correspondiente
		String subject = formatearMensaje(periodicidad, !flagSinArchivo, 
				ConstantesCommons.KEY_SUBJECT, mes);
		subject = subject.replace("&iacute;", "í");
		// Se obtienen los destinatarios
		String destinatarios = 
				maParametrosCorreo.get(ConstantesCommons.KEY_DESTINATARIOS).toString();
		// Se transforman los destinatarios a un arreglo
		String[] dataDestinatarios = destinatarios.split(",");
		// Se crea el mensaje para el body
		String bodyCorreo = formatearMensaje(periodicidad, !flagSinArchivo, BODY, mes);
		
		// Crear el body con la plantilla HTML
		String nombrePlantillaReportes = "plantilla_reporte_reversoscaja.html";
		bodyCorreo = crearBodyCorreoConPlantillaHtml(subject, bodyCorreo, nombrePlantillaReportes);
		
		// Mapa para almacenar los metadatos del archivo
		Map<String, String> metadatosArchivoAdjunto = new HashMap<>();

		if (!flagSinArchivo) {
			// Crear el nombre del reporte
			String nombreReporteAdjunto = formatearMensaje(periodicidad, 
					!flagSinArchivo, NOMBRE_ADJUNTO, mes.trim());
			// Almacenar los metadatos del archivo.
			metadatosArchivoAdjunto.put("tipoDeMime", "text/csv");
			metadatosArchivoAdjunto.put("nombreArchivoAdjunto", 
					nombreReporteAdjunto.trim());
			
			InputStream inputStream = null;
			try {
				// Crear un objeto File 
				File fileAux = new File(rutaAbsolutaReporteCsvTmp);
				inputStream = new FileInputStream(fileAux);
				
				String mensaje = "Enviando correo a " + destinatarios;
				// Registrar el exito de envio de correo en el log
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				
				// Disparar el correo con archivo adjunto
				MailHelper.sendMail(subject, maParametrosCorreo.get(
						ConstantesCommons.KEY_FROM).toString(), dataDestinatarios,
						bodyCorreo, inputStream, metadatosArchivoAdjunto);
				
				// Cerrar el recurso que mantiene abierto el archivo csv
				cerrarRecurso(inputStream);
			} 
			catch (IOException e) {
				// Obtener el objeto IOException como una cadena
				String msgExcepcion = UtilidadesCommons.getMessageException(e);
				String msgErr = "No fue posible enviar el correo a " 
				+ destinatarios + " " + msgExcepcion;
				// Registrar en el log el error generado
				UtilidadesCommons.escribirMensajeEnLog(msgErr);
				
				// Cerrar el recurso que mantiene abierto el archivo csv
				cerrarRecurso(inputStream);
			}
		} 
		else {
			String mensaje = "Enviando correo a " + destinatarios;
			// Registrar el exito de envio de correo en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			
			// Enviar mensaje por correo sin archivo adjunto
			MailHelper.sendMail(subject, 
					maParametrosCorreo.get(ConstantesCommons.KEY_FROM).toString(), 
					dataDestinatarios, bodyCorreo, null, metadatosArchivoAdjunto);

		}
	}
	
	/**
	 * Metodo que cierra el recurso que mantiene abierto el archivo csv
	 * @param inputStream Recurso que mantiene abierto el archivo csv
	 */
	public static void cerrarRecurso(InputStream inputStream) {
		
		if(inputStream != null) {
			try {
				// Cerrar InputStream
				inputStream.close();
			} 
			catch (IOException e) {
				// Obtener el objeto IOException como una cadena
				String msgExcepcion = UtilidadesCommons.getMessageException(e);
				String mensaje = 
						"***** No fue posible cerrar el InputStream*****" 
						+ msgExcepcion;
				// Registrar en el log el error generado
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				
			}
		}
	}
	
	/**
	 * Metodo que crea la plantilla para el cuerpo del correo
	 * con los datos dinamicos
	 * 
	 * @param subject Asunto del correo
	 * @param bodyCorreo Body del correo
	 * @return Devuelve un String con la plnatilla HTML
	 * y los datos dinamicos
	 */
	public static String crearBodyCorreoConPlantillaHtml(
			String subject, String bodyCorreo, String nombrePlantillaReportes
			) {
		
		String htmlBody = "";
		Response response = leerPlantillaHtml(nombrePlantillaReportes);

		if(response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			htmlBody = response.getMensaje();
			
			return htmlBody.replace("_SUBJECT_", subject)
			.replace("_BODY_", bodyCorreo);			
		}
		else {
			// Escribir mensaje en el log
			return bodyCorreo;
		}
	}
	
	/**
	 * Metodo que lee desde una ruta absoluta la plantilla HTML y lo almacena en
	 * un buffer, a su vez llama al metodo crearCadenaPlantillaHtml, pasandole el
	 * contenido del buffer.
	 * 
	 * @param plantilla Nombre del archivo que contiene la plantilla HTML
	 * @param start Instante en que inicio el metodo principal
	 * @return regresa el objeto EntResponse que contiene la cadena HTML estatica
	 */
	public static Response leerPlantillaHtml(String plantilla) {
		
		Response response = new Response();
		response.setCodigoOperacion(1);
		String mensaje = "";
		
		String rutaAbsConfig = System.getProperty(ConstantesCommons.DIR_CONFIG_BASE) + File.separator
				+ ConstantesCommons.RUTA_CONFIG + File.separator;
		
		StringBuilder rutaAbsolutaPlantilla = new StringBuilder()
				.append(rutaAbsConfig)
				.append(plantilla);
		
		// 02-06-2023 Validar bien
		
		File file = new File(rutaAbsolutaPlantilla.toString());
		try(
				InputStream inputStream = new FileInputStream(file)
		){
			response = crearBufferReader(inputStream, rutaAbsolutaPlantilla.toString());
		}	
		catch (IOException fnfex) {
      String msgExcepcion = UtilidadesCommons.getMessageException(fnfex);
      mensaje = "No fue posible acceder a la plantilla " + rutaAbsolutaPlantilla.toString()
      + "  " + msgExcepcion;
      UtilidadesCommons.escribirMensajeEnLog(mensaje);
					
      response.setCodigoOperacion(0);
			
      return response;
      }
		
    return response;
	}
	
	public static Response crearBufferReader(InputStream inputStream, String rutaAbsolutaPlantilla) {
		Response response = new Response();
		response.setCodigoOperacion(1);
		// 02-06-2023 Validar bien esta funcion
		try {
			BufferedReader bufferedReader = new BufferedReader(
					new InputStreamReader(
							inputStream, StandardCharsets.UTF_8.name()));
			response = crearCadenaPlantillaHtml(bufferedReader);
		} 
		catch (UnsupportedEncodingException uex) {
			String msgExcepcion = UtilidadesCommons.getMessageException(uex);
      String mensaje = "No fue posible acceder a la plantilla " + rutaAbsolutaPlantilla
			+ "  " + msgExcepcion;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
					
			response.setCodigoOperacion(0);
			
			return response;
		}
		
		return response;
	}
	
	
	
	/**
	 * Metodo que crea una cadena HTML con el contenido del buffer.
	 * 
	 * @param bufferedReader Buffer en donde se almacena la plantilla HTML
	 * @param start Instante en que inicio el metodo principal
	 * @return Devuelve un objeto EntResponse y en la propiedad mensaje guarda
	 * la cadena HTML.
	 */
	public static Response crearCadenaPlantillaHtml(BufferedReader bufferedReader) {
		Response response = new Response();
		response.setCodigoOperacion(1);
		
		StringBuilder plantillaHtml = new StringBuilder(); 
		String lineaActual = null;
		
		try {
			while ((lineaActual = bufferedReader.readLine()) != null) {
				plantillaHtml.append(lineaActual);
			}
			response.setMensaje(plantillaHtml.toString());
		} 
		catch (IOException ioex) {
			String msgExcepcion = UtilidadesCommons.getMessageException(ioex);
			// Validar exception
			String mensaje = "Ocurrio un problema al leer la plantilla HTML " + msgExcepcion;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			
			response.setCodigoOperacion(0);
		}
		
		return response;
	}

	/**
	 * Metodo que permite formatear el texto para asunto, cuerpo, 
	 * nombre de reporte adjunto que va a ir en el correo
	 * 
	 * @param tipoReporte Tipo de reporte
	 * @param archivoAdjunto Flag para indicar si se va a adjuntar un archivo
	 * @param seccion Seccion en el properties
	 * @return
	 */
	public static String formatearMensaje(String tipoReporte, 
			boolean archivoAdjunto, String seccion, String mes) {
		StringBuilder propiedad = new StringBuilder();
		// Formato de las fechas
		DateTimeFormatter formatFecha = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		// Obtener el día actual
		String dia = LocalDate.now().format(formatFecha);

		String textoSinFormato = "";
		// Cargar el archivo de properties
		Propiedades properties = new Propiedades();

		try {
			if (seccion.equals(SUBJECT)) {
				propiedad.append(PROP_REPORTE_SUBJECT).append(
						ConstantesCommons.CARACTERES.PUNTO).append(tipoReporte);
				
				// Obtener texto del asunto
				textoSinFormato = String
						.valueOf(properties.obtenValorParametro(
								SECCION_MAIL_REVERSOCAJA, propiedad.toString()));

			} 
			else if (seccion.equals(BODY)) {
				if (archivoAdjunto) {
					propiedad.append(PROP_BODY_CON_REPORTE_ADJUNTO)
					.append(tipoReporte);
				} 
				else {
					propiedad.append(PROP_BODY_SIN_OPERACION).append(tipoReporte);
				}
				// Obtener texto del cuerpo del correo
				textoSinFormato = String
						.valueOf(properties.obtenValorParametro(
								SECCION_MAIL_REVERSOCAJA, propiedad.toString()));
			} 
			else {
				propiedad.append(PROP_NOMBRE_ADJUNTO).append(tipoReporte);
				// Obtener texto del nombre del reporte adjunto
				textoSinFormato = String
						.valueOf(properties.obtenValorParametro(
								SECCION_MAIL_REVERSOCAJA, propiedad.toString()));
			}
		} 
		catch (IllegalArgumentException e) {
			String msgExcepcion = UtilidadesCommons.getMessageException(e);
			String msgErr = "Ocurrio un error al obtener las propiedades "
					+ " en formatearMensaje " + msgExcepcion;
			// Registrar en el log el error generado
			UtilidadesCommons.escribirMensajeEnLog(msgErr);
		}

		// Validar tipo de reporte para reemplazar la periodicidad
		if (tipoReporte.equals(DIARIO)) {
			return textoSinFormato.replace(TXT_DIA, dia);
		} 
		else {
			return textoSinFormato.replace(TXT_MES, mes);
		}
	}
}
