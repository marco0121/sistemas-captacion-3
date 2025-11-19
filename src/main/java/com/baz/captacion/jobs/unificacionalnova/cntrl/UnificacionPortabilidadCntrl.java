/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.cntrl;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.baz.captacion.jobs.cifrascontrol.utilidades.ConstantesCifrasControl;
import com.baz.captacion.jobs.commons.helper.MailHelper;
import com.baz.captacion.jobs.commons.helper.UtilidadesFileHelper;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.unificacionalnova.utilidades.UtilidadesUnificacionPortabilidad;

/**
 * @author mlara
 *
 */
public class UnificacionPortabilidadCntrl implements IUnificacionPortabilidadCntrl {

	UtilidadesFileHelper utilidadesFileHelper;
	UtilidadesUnificacionPortabilidad utilidadesUnificacionPortabilidad;
	
	private String archivoEncontrado = "ARCHIVO_ENCONTRADO";
	private String resultadoCopia = "RESULTADO_COPIA";
	private String archivoCopiado = "ARCHIVO_COPIADO";
	private String notificacionesSc = "notificaciones.sistemas.centrales";
	private String asunto = "[Jobs Portabilidad de nomina] Unificacion Solicitudes Alnova-Finacle";
	// Mensaje del correo
	private String mensajeInicial = "Ocurrio el siguiente problema en el Job de unificacion de "
			+ "archivos de portabilidad de nomina Alnova-Finacle: ";
	// Mensaje Finacle
	private String masgPortabilidadFinacle = " de portabilidad Finacle: ";
	// Mensaje Alnova
	private String msgPortabilidadAlnova = " de portabilidad Alnova: ";
	//
	private String prefijoPortabilidadNominaBaz = "portabilidad.nomina.baz";
	//
	private String carpetaEntrada = "ENTRADA";
	//
	private String rutaTemporalArchivoUnificado= "";
	//
	private String rutaOriginalArchivo = "";
	
	/**
	 * 
	 */
	public UnificacionPortabilidadCntrl() {
		utilidadesFileHelper = new UtilidadesFileHelper();
		utilidadesUnificacionPortabilidad = new UtilidadesUnificacionPortabilidad();
	}
	
	@Override
	public String unificarArchivosPortabilidadNomina(String tipoArchivos, 
			String opcionArchivoAlnovaOriginal, String opcionArchivoAlnovaUnificado, 
			String opcionArchivoFinacleCifrado,	String opcionArchivoFinacleDesCifrado, 
			int longitudUsoFuturoSumario) {
		//
		String mensaje = "";
		// Obtener nombre del archivo cifrado de finacle
		String nombreArchivoCifradoFinacle = 
				utilidadesUnificacionPortabilidad.obtenerNombreArchivoFinacle(
						opcionArchivoFinacleCifrado);
		mensaje = "Nombre del archivo cifrado de " + tipoArchivos + masgPortabilidadFinacle 
				+ nombreArchivoCifradoFinacle;
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Obtener nombre del archivo original de Alnova
		String nombreArchivoAlnovaOriginal = utilidadesUnificacionPortabilidad.obtenerNombreArchivoAlnova(
				opcionArchivoAlnovaOriginal);
		mensaje = "Nombre del archivo original de " + tipoArchivos + msgPortabilidadAlnova + nombreArchivoAlnovaOriginal;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Obtener nombre del archivo de llave privada
		String nombreArchivoLlavePrivada = 
				utilidadesUnificacionPortabilidad.obtenerNombreArchivoLlave() +
						utilidadesUnificacionPortabilidad.obtenerPropiedadPortabilidadBaz(
								prefijoPortabilidadNominaBaz, "archivo.llave.privada.finacle");
		
		//
		mensaje = "Nombre del archivo de llave privada " + tipoArchivos + msgPortabilidadAlnova + nombreArchivoLlavePrivada;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
		// Validar que el archivo de Alnova, archivo cifrado finacle y llave privada existan.
		Response responseValidacion = validarExistenciaDeArchivos(
				nombreArchivoAlnovaOriginal, nombreArchivoCifradoFinacle,
				nombreArchivoLlavePrivada, tipoArchivos);
		if(responseValidacion.getCodigoOperacion() == 0) {
			// Si no existe cualquiera de los tres archivos, no se continua con el proceso.
			return responseValidacion.toString();
		}
		//
		return unificarArchivosPortabilidadNominaImpl(nombreArchivoCifradoFinacle, nombreArchivoLlavePrivada,
				opcionArchivoAlnovaUnificado, nombreArchivoAlnovaOriginal, tipoArchivos, longitudUsoFuturoSumario);
	}
	
	/**
	 * 
	 * @param nombreArchivoCifradoFinacle
	 * @param nombreArchivoLlavePrivada
	 * @param opcionArchivoAlnovaUnificado
	 * @param nombreArchivoAlnovaOriginal
	 * @param tipoArchivos
	 * @param longitudUsoFuturoSumario
	 * @return
	 */
	private String unificarArchivosPortabilidadNominaImpl(String nombreArchivoCifradoFinacle, 
			String nombreArchivoLlavePrivada, String opcionArchivoAlnovaUnificado, 
			String nombreArchivoAlnovaOriginal, String tipoArchivos,
			int longitudUsoFuturoSumario) {
		/**
		 * Hasta este punto existen los archivos: Alnova, cifrado de finacle 
		 * y llave privada
		 */
		//
		String carpetaCompartidaReporteria = utilidadesUnificacionPortabilidad
				.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz, "carpeta.entrada.reporteria.alnova");
		// El archivo descifrado se tiene que copiar a la carpeta de logs
		String nombreArchivoDescifradoEnLog = utilidadesUnificacionPortabilidad.crearNombreRutaAuxDescifradoFinacle()
				+ carpetaCompartidaReporteria;
		//
		nombreArchivoDescifradoEnLog = StringUtils.replace(nombreArchivoDescifradoEnLog, "/", File.separator);
		//
		rutaOriginalArchivo = nombreArchivoDescifradoEnLog + File.separator + carpetaEntrada + 
				utilidadesUnificacionPortabilidad.obtenerNombreArchivoUnificado(opcionArchivoAlnovaUnificado);
		//
		utilidadesUnificacionPortabilidad.decifrar(nombreArchivoCifradoFinacle, 
				nombreArchivoLlavePrivada, nombreArchivoDescifradoEnLog + File.separator + carpetaEntrada);
		// Nombre del archivo alnova unificado.
		rutaTemporalArchivoUnificado = utilidadesUnificacionPortabilidad.crearArchivoTemp(
				opcionArchivoAlnovaUnificado);
		//
		String mensaje = "Nombre del archivo unificado de " + tipoArchivos + msgPortabilidadAlnova
				+ rutaTemporalArchivoUnificado;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
		// Realizar copia del archivo original de alnova a un nuevo archivo que sera el unificado
		Map<String, Object> mapResultCopiaArchivoUnificado = utilidadesUnificacionPortabilidad.crearCopiaArchivoUnificado(
				nombreArchivoAlnovaOriginal, rutaTemporalArchivoUnificado);
		
		// Respuesta de realizar la copia
		String respuestaRealizarCopiaArchivo = (String)mapResultCopiaArchivoUnificado.get(resultadoCopia);
		if (!StringUtils.equals(archivoCopiado, respuestaRealizarCopiaArchivo)) {
			// Enviar correo.
			enviarCorreoDeNotificacion( tipoArchivos, mensajeInicial + respuestaRealizarCopiaArchivo);
			//
			return respuestaRealizarCopiaArchivo;
		}
		// Numero de lineas copiadas en el archivo unificado
		Long numeroSecuencia = (Long)mapResultCopiaArchivoUnificado.get("NUMERO_LINEAS_COPIADAS");
		Long totalSolicitudesAlnova = numeroSecuencia - 1;
		// Linea que corresponde al registro sumario, esta linea no es copiada en el archivo unificado
		String lineaRegistroSumario = (String) mapResultCopiaArchivoUnificado.get("REGISTRO_SUMARIO");
		mensaje = "Numero total de lineas copiadas en el archivo unificado de " + tipoArchivos + " de portabilidad: " 
		+ numeroSecuencia;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
		// Crear buffer writer para escribir al archivo de unificado
		OutputStreamWriter outputStreamWriterUnificado = utilidadesFileHelper
				.crearOutputStreamWriterFalse(rutaTemporalArchivoUnificado);

		// Obtener el nombre del archivo de Finacle
		StringBuilder nombreArchivoDecifradoFinacle = new StringBuilder();
		//
		nombreArchivoDecifradoFinacle.append(System.getProperty(ConstantesCommons.DIR_CONFIG_BASE))
				.append(carpetaCompartidaReporteria)
				.append(File.separator)
				.append(carpetaEntrada)
				.append(File.separator)
				.append(utilidadesUnificacionPortabilidad
						.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz, 
								"archivo." + tipoArchivos + ".finacle"))
				.append(utilidadesUnificacionPortabilidad.crearFechaArchivo("Finacle").trim());
		//
		String nombreDecifradoFinacleAux = StringUtils.replace(nombreArchivoDecifradoFinacle.toString(), "/", File.separator);
		// Buscar el archivo descifrado finacle en la ruta especificada		
		String respuestaBuscarArchivoFinacle = utilidadesFileHelper.buscarArchivo(nombreDecifradoFinacleAux);
		
		
		// Validar que el archivo de Finacle se encuentre en la ruta especificada
		if (!StringUtils.equals(archivoEncontrado, respuestaBuscarArchivoFinacle)) {//------------------------
			mensaje = "No se encontro el archivo descifrado de " + tipoArchivos + " de portabilidad Finacle, " 
		+ respuestaBuscarArchivoFinacle + " ";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Enviar correo.
			enviarCorreoDeNotificacion(tipoArchivos, mensajeInicial + mensaje);
			
			/* Hasta este punto ya se ha generado el archivo de alnova unificado sin el sumario
			 * Por lo tanto hay que escribir la linea de sumario en dicho archivo
			 */
			String resultEscribirSumario = utilidadesUnificacionPortabilidad.escribirRegistroSumario(
					outputStreamWriterUnificado, lineaRegistroSumario);
			if(!StringUtils.equals("SUMARIO_AGREGADO", resultEscribirSumario)) {
				/* El archivo de unificado no se creó correctamente porque le falta el registro sumario,
				 * por lo tanto hay que eliminarlo ya que está incompleto.
				 */
				mensaje += "No se creo el archivo unificado de " + tipoArchivos + " de portabilidad.";
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			}
			else {
				// Archivo unificado creado correctamente
				mensaje = "Archivo alnova unificado de " + tipoArchivos
						+ " de portabilidad creado correctamente sin la informacion de Finacle.";
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				mensaje = "Total de " + tipoArchivos + " de portabilidad de nomina en Alnova: " + totalSolicitudesAlnova;
				UtilidadesCommons.escribirMensajeEnLog(mensaje); 
			}
			
			return mensaje;
		}		
		//
		return unificarArchivosPortabilidadNominaImple(nombreDecifradoFinacleAux, numeroSecuencia,
				outputStreamWriterUnificado, totalSolicitudesAlnova, tipoArchivos, lineaRegistroSumario,
				longitudUsoFuturoSumario);	
	}
	
	/**
	 * 
	 * @param nombreDecifradoFinacleAux
	 * @param numeroSecuencia
	 * @param bufferedWriterUnificado
	 * @param totalSolicitudesAlnova
	 * @param tipoArchivos
	 * @param lineaRegistroSumario
	 * @param longitudUsoFuturoSumario
	 * @return
	 */
	private String unificarArchivosPortabilidadNominaImple(String nombreDecifradoFinacleAux, Long numeroSecuencia,
			OutputStreamWriter outputStreamWriterUnificado, Long totalSolicitudesAlnova, String tipoArchivos,
			String lineaRegistroSumario, int longitudUsoFuturoSumario) {
		//
		String mensaje = "";
		// Contabilizar número de lineas que tiene el archivo de Finacle
		Long numeroLineasArchivoFinacle = utilidadesFileHelper.obtenerNumeroDeLineas(nombreDecifradoFinacleAux);
		// Valor de lineas en finacle
		Long totalLineasFinacle = 0L;
		// Valor de lineas en alnova
		Long totalLineasAlnova = 0L;
		// Comparacion para Alnova
		if (numeroSecuencia > 1) {
			//
			totalLineasAlnova = numeroSecuencia - 1;
			// Comparacion para Finacle
		}
		if (numeroLineasArchivoFinacle > ConstantesCifrasControl.DOS) {
			//
			totalLineasFinacle = numeroLineasArchivoFinacle - ConstantesCifrasControl.DOS;
		}
		// Cargar contenido del archivo Finacle en un BufferedReader
		BufferedReader bufferedReaderFinacle = utilidadesFileHelper.leerArchivo(nombreDecifradoFinacleAux);
		// Validar si el buffer reader y buffer writer no son null
		String lineaFileFinacle = null;
		numeroSecuencia += 1;
		Long contadorSolicitudesFinacle = 0L;
		try {
			// Leer linea por linea el archivo de Finacle
			while ((lineaFileFinacle = bufferedReaderFinacle.readLine()) != null) {
				//
				contadorSolicitudesFinacle += 1;
				// Validar si la linea es un registro de encabezado o sumario
				boolean flagEsEncabezadoSumario = utilidadesUnificacionPortabilidad.validarLineaEncabezadoSumario(
						contadorSolicitudesFinacle, numeroLineasArchivoFinacle, lineaFileFinacle);
				// Validar si la linea es un registro de encabezado o sumario
				if (flagEsEncabezadoSumario) {
					continue;
				}
				// Escribir en el log la linea actual del archivo de finacle
				UtilidadesCommons.escribirMensajeEnLog("Linea Finacle -> " + lineaFileFinacle);
				// Crear linea en formato alnova
				String lineaAlnova = crearLineaAlnova(lineaFileFinacle, numeroSecuencia + "");
				// Escribir en el log la nueva linea en formato alnova.

				UtilidadesCommons.escribirMensajeEnLog("Linea Alnova -> " + lineaAlnova);
				// Escribir linea al final del archivo
				outputStreamWriterUnificado.write(lineaAlnova);
				outputStreamWriterUnificado.write(System.lineSeparator());

				numeroSecuencia += 1;
			}
			utilidadesUnificacionPortabilidad.escribirTotalesEnLog(totalSolicitudesAlnova, contadorSolicitudesFinacle,
					numeroSecuencia, tipoArchivos);
			// Al finalizar la escritura de los registros de detalle, hay que crear el
			// sumario.
			String lineaSumarioUnificado = utilidadesUnificacionPortabilidad.crearRegistroSumario(numeroSecuencia,
					lineaRegistroSumario, longitudUsoFuturoSumario);
			outputStreamWriterUnificado.write(lineaSumarioUnificado);
			// Agregar mensaje de fin en el log
			mensaje = "Archivos de " + tipoArchivos
					+ " de portabilidad de nomina Alnova y Finacle unificados correctamente, Cuentas Alnova: "
					+ totalLineasAlnova + " Cuentas Finacle: " + totalLineasFinacle;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Enviar notificacion de exito
			enviarCorreoDeNotificacion(tipoArchivos, mensaje);
		} 
		catch (IOException e) {
			String mensajeEx = UtilidadesCommons.getMessageException(e);
			mensaje = "Ocurrio un problema al unificar las " + tipoArchivos + " de portabilidad de nomina, "
					+ mensajeEx;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		} 
		finally {
			// Cerrar BufferedReader
			utilidadesFileHelper.cerrarBufferedReader(bufferedReaderFinacle); 
			utilidadesFileHelper.cerrarOutputStreamWriter(outputStreamWriterUnificado);

			//
			Path sourcePath = Paths.get(rutaTemporalArchivoUnificado);
			Path targetPath = Paths.get(rutaOriginalArchivo);
			//
			mensaje = "Ruta temporal donde se creó el archivo unificado " + rutaTemporalArchivoUnificado;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			//
			mensaje = "Ruta original donde se moverá el archivo unificado " + rutaOriginalArchivo;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			try {
				// Mover el archivo
				Files.move(sourcePath, targetPath);
				//
				mensaje = "El archivo unificado se movió a la ruta " + rutaOriginalArchivo + " de manera exitosa";
				//
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			} 
			catch (IOException e) {
				//
				mensaje = "El archivo unificado " + rutaOriginalArchivo + " no se pudo mover de ruta, Error: "
						+ e.getMessage();
				//
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			}
			//
			String estatusArchivo = utilidadesUnificacionPortabilidad.obtenerPropiedadPortabilidadBaz(notificacionesSc,
					"eliminar.archivos");
			//
			UtilidadesCommons.escribirMensajeEnLog("Estatus eliminación de archivos: " + estatusArchivo);
			//
			if ("1".equals(estatusArchivo)) {
				//
				utilidadesFileHelper.eliminarArchivo(nombreDecifradoFinacleAux);
			}
		}
		//
		return mensaje;
	}
	
	/**
	 * 
	 * @param nombreArchivoAlnovaOriginal
	 * @param nombreArchivoCifradoFinacle
	 * @param nombreArchivoLlavePrivada
	 * @param tipoArchivos
	 * @return
	 */
	public Response validarExistenciaDeArchivos(String nombreArchivoAlnovaOriginal, 
			String nombreArchivoCifradoFinacle, String nombreArchivoLlavePrivada, 
			String tipoArchivos) {		
		//
		String mensaje = null;
		Response response = new Response();
		response.setCodigoOperacion(1);
		
	    // Buscar archivo original de alnova
		String respuestaBuscarArchivoAlnova = utilidadesFileHelper.buscarArchivo(nombreArchivoAlnovaOriginal);
		//
		if(!StringUtils.equals(respuestaBuscarArchivoAlnova, archivoEncontrado)) {
			mensaje = "No se encontro el archivo de " + tipoArchivos +  msgPortabilidadAlnova + nombreArchivoAlnovaOriginal;
			//
			response.setCodigoOperacion(0);
			response.setMensaje(mensaje);
			response.setDetalleMensaje(respuestaBuscarArchivoAlnova);
			
			// Enviar correo.
			enviarCorreoDeNotificacion(tipoArchivos, mensajeInicial + mensaje);
						
			// Devolver response
			return response;
		}		
		// Buscar archivo cifrado de Finacle
		String respuestaBuscarArchivoCifrado = utilidadesFileHelper.buscarArchivo(nombreArchivoCifradoFinacle);
		
		if(!StringUtils.equals(respuestaBuscarArchivoCifrado, archivoEncontrado)) {
			mensaje = "No se encontro el archivo cifrado de " + tipoArchivos + masgPortabilidadFinacle 
					+ nombreArchivoCifradoFinacle;
			
			response.setCodigoOperacion(0);
			response.setMensaje(mensaje);
			response.setDetalleMensaje(respuestaBuscarArchivoCifrado);
			
			// Enviar correo.
			enviarCorreoDeNotificacion(tipoArchivos, mensajeInicial + mensaje);
						
			// Devolver response		
			return response;
		}		
		//		
		return validarExistenciaDeArchivosImpl(nombreArchivoLlavePrivada, response, tipoArchivos,
				respuestaBuscarArchivoCifrado);
	}

	/**
	 * 
	 * @param nombreArchivoLlavePrivada
	 * @param response
	 * @param tipoArchivos
	 * @param respuestaBuscarArchivoCifrado
	 * @return
	 */
	public Response validarExistenciaDeArchivosImpl(
			String nombreArchivoLlavePrivada, Response response,
			String tipoArchivos, String respuestaBuscarArchivoCifrado) {
		// Buscar llave privada para descifrar
		String respuestaBuscarArchivoLlave = utilidadesFileHelper.buscarArchivo(nombreArchivoLlavePrivada);
		//
		String mensaje = "";
		//
		if (!StringUtils.equals(respuestaBuscarArchivoLlave, archivoEncontrado)) {
			mensaje = "No se encontro la llave privada para descifrar el archivo de " + "" + tipoArchivos
					+ masgPortabilidadFinacle + nombreArchivoLlavePrivada;
			//
			response.setCodigoOperacion(0);
			response.setMensaje(mensaje);
			response.setDetalleMensaje(respuestaBuscarArchivoCifrado);
			// Enviar correo.
			enviarCorreoDeNotificacion(tipoArchivos, mensajeInicial + mensaje);
			//
			return response;
		}
		// Devolver response
		return response;
	}
	
	/**
	 * 
	 * @param mensaje
	 */
	public void enviarCorreoDeNotificacion(String tipoArchivos, String mensajeCorreo) {	
		//
		String encabezado = "<b>Estimados usuarios, se comparte el resultado del proceso de: <br>";
		//
		switch (tipoArchivos) {
		case "solicitudes":
			  encabezado += "\"Unificacion de solicitudes de portabilidad de "
					+ "nomina que se generan desde BAZ\"</b><br><br>";
			  break;
		case "respuestas":
			  encabezado += "\"Unificacion de respuestas de solicitudes de portabilidad "
					+ "de nomina de Otros Banco a BAZ\"</b><br><br>";
			  break;
		case "cancelaciones":
			  encabezado += "\"Unificacion de Cancelaciones de portabilidad "
					+ "de nomina\"</b><br><br>";
			  break;
		case "solicitudDecifrado":
			  encabezado += "\"Decifrado de solicitudes de portabilidad de nomina "
					+ "de Otros Banco a BAZ\"</b><br><br>";
			  break;
		case "respuestaDecifrado":
			  encabezado += "\"Decifrado de respuestas de solicitudes de portabilidad "
					+ "de nomina que se generan desde BAZ\"</b><br><br>";
			  break;
		case "solicitudCifrado":
			  encabezado += "\"Cifrado de solicitudes de portabilidad de nomina de Otros "
					+ "Banco a BAZ\"</b><br><br>";
			  break;
		case "respuestaCifrado":
			  encabezado += "\"Cifrado de respuestas de solicitudes de portabilidad de nomina "
					+ "que se generan desde BAZ\"</b><br><br>";
			  break;
		default:
			  break;
		}
		
		
		//
		String estatusCorreo = utilidadesUnificacionPortabilidad
		.obtenerPropiedadPortabilidadBaz(notificacionesSc, "email.status");
		//
		UtilidadesCommons.escribirMensajeEnLog("Estatus envío de correo: " + estatusCorreo);
		//
		if("1".equals(estatusCorreo)) {
			// Remitente para las notificaciones
			String remitente = utilidadesUnificacionPortabilidad
							.obtenerPropiedadPortabilidadBaz(notificacionesSc, "remitente");
			// Destinatarios de las notificaciones
			String cadenaDestinatarios = utilidadesUnificacionPortabilidad
							.obtenerPropiedadPortabilidadBaz(notificacionesSc, "destinatarios");
			// Cadena con los correos de los destinatarios
			String[] destinatarios = StringUtils.split(cadenaDestinatarios, ",");	
			
			// Enviar correo.
			MailHelper.sendMail(asunto, remitente, destinatarios, encabezado + "Detalle: " + mensajeCorreo, 
							null, null);
		}
	}

	@Override
	public String crearLineaAlnova(String lineaFileFinacle, String numeroDeSecuencia) {
		return null;
	}
}
