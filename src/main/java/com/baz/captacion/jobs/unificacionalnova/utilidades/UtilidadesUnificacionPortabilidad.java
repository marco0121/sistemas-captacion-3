/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.utilidades;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.bancoazteca.captacion.encryptdecrypt.files.utilidades.EncryptDecrypt;
import com.bancoazteca.captacion.log.cntrl.LogueoDetalle;
import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.helper.UtilidadesFileHelper;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.unificacionalnova.helper.SolicitudesPortabilidadHelper;

/**
 * @author mlara
 *
 */ 
public class UtilidadesUnificacionPortabilidad {
	
	private static final String ARCHIVO_ENCONTRADO = "ARCHIVO_ENCONTRADO";
	private static final String RESULTADO_COPIA = "RESULTADO_COPIA";
	private static final String ARCHIVO_COPIADO = "ARCHIVO_COPIADO";
	private static final String PREFIJO_PORTABILIDAD_NOMINA_BAZ = "portabilidad.nomina.baz";
	private static final String CARPETA_ENTRADA = "ENTRADA";
	private static final String SOLICITUDES_ALNOVA_BAZ_UNIFICADO = "solicitudesAlnovaBazUnificado";
	private static final String ARCHIVO_SOLICITUDES_ALNOVA_UNIFICADO = "archivo.solicitudes.alnova.unificado";
	private static final String CANCELACIONES_ALNOVA_BAZ_UNIFICADO = "cancelacionesAlnovaBazUnificado";
	private static final String ARCHIVO_CANCELACIONES_ALNOVA_UNIFICADO= "archivo.cancelaciones.alnova.unificado";
	private static final String RESPUESTAS_ALNOVA_BAZ_UNIFICADO= "respuestasAlnovaBazUnificado";
	private static final String ARCHIVO_RESPUESTAS_ALNOVA_UNIFICADO = "archivo.respuestas.alnova.unificado";
	private static final String ALNOVA = "Alnova";
	
	UtilidadesFileHelper utilidadesFileHelper;
	SolicitudesPortabilidadHelper solicitudesPortabilidadHelper;
	
	/**
	 * 
	 */
	public UtilidadesUnificacionPortabilidad() {
		utilidadesFileHelper = new UtilidadesFileHelper();
	}
	
	/**
	 * 
	 * @param contadorSolicitudesFinacle
	 * @param numeroLineasArchivoFinacle
	 * @param lineaFileFinacle
	 * @return
	 */
	public boolean validarLineaEncabezadoSumario(Long contadorSolicitudesFinacle, Long numeroLineasArchivoFinacle, 
			String lineaFileFinacle) {
		
		// Escribir mensaje en el log
		String mensajeInicio = "Validando linea encabezado del sumario.";
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);
				
		String mensaje = null;
		boolean flagEsEncabezadoSumario = false;  
		// Ignorar el registro de encabezado
		if(contadorSolicitudesFinacle.equals(1L)) {
			mensaje = "Ignorando registro encabezado de archivo Finacle: " + lineaFileFinacle;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			flagEsEncabezadoSumario = true;
		}
		
		// Ignorar el registro de sumario
		if(contadorSolicitudesFinacle.equals(numeroLineasArchivoFinacle)) {
			mensaje = "Ignorando registro sumario de archivo Finacle: " + lineaFileFinacle;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			flagEsEncabezadoSumario = true;
		}
		
		return flagEsEncabezadoSumario;
	}
	
	/**
	 * 
	 * @param cadena
	 * @param size
	 * @return
	 */
	public String rellenarCadena(String cadena, int size) {
		return StringUtils.rightPad(cadena, size, "");
	}
	
	/**
	 * 
	 * @param cadena
	 * @param size
	 * @return
	 */
	public String rellenarNumero(String cadena, int size) {
		return StringUtils.leftPad(cadena, size, "0");
	}
	
	/**
	 * 
	 * @param rutaCompletaArchivoDescifradoFinacle
	 * @return
	 */
	public String crearNombreRutaAuxDescifradoFinacle() {
		//
		StringBuilder archivoFinacleEnLog = new StringBuilder();
		archivoFinacleEnLog.append(System.getProperty(ConstantesCommons.DIR_CONFIG_BASE));
		//
		return archivoFinacleEnLog.toString();
	}
	
	/**
	 * 
	 * @param tipoArchivo
	 * @return
	 */
	public String obtenerNombreArchivoFinacle(String tipoArchivo) {
		// Escribir mensaje en el log
		String mensajeInicio = "Obteniendo nombre del archivo finacle opcion:" + tipoArchivo;
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);
				
		String prefijoArchivoCancelacionesFinacle = null;
		String prefijoArchivoSolicitudesFinacle = null;
		String carpetaCompartidaReporteria = obtenerPropiedadPortabilidadBaz(
				PREFIJO_PORTABILIDAD_NOMINA_BAZ, "carpeta.entrada.reporteria.alnova");		
		String fechaArchivoFinacle = crearFechaArchivo("Finacle");
		// Ruta completa del archivo de Finacle
		StringBuilder archivoFinacle = new StringBuilder();
		archivoFinacle.append(System.getProperty(ConstantesCommons.DIR_CONFIG_BASE)) //.append(File.separatorChar)
				.append(carpetaCompartidaReporteria);
		
		switch (tipoArchivo) {
		case "archivoCifradoSolicitudesFinacle":
			  prefijoArchivoSolicitudesFinacle = obtenerPropiedadPortabilidadBaz(PREFIJO_PORTABILIDAD_NOMINA_BAZ,
					"archivo.solicitudes.finacle");
			  archivoFinacle.append(File.separator).append(CARPETA_ENTRADA).append(File.separator)
					.append(prefijoArchivoSolicitudesFinacle).append(fechaArchivoFinacle).append(".enc");
			  break;
		case "archivoCifradoCancelacionesFinacle":
			  prefijoArchivoCancelacionesFinacle = obtenerPropiedadPortabilidadBaz(PREFIJO_PORTABILIDAD_NOMINA_BAZ,
					"archivo.cancelaciones.finacle");
			  archivoFinacle.append(File.separator).append(CARPETA_ENTRADA).append(File.separator)
					.append(prefijoArchivoCancelacionesFinacle).append(fechaArchivoFinacle).append(".enc");
			  break;
		case "archivoCifradoRespuestasFinacle":
			  prefijoArchivoCancelacionesFinacle = obtenerPropiedadPortabilidadBaz(PREFIJO_PORTABILIDAD_NOMINA_BAZ,
					"archivo.respuestas.finacle");
			  archivoFinacle.append(File.separator).append(CARPETA_ENTRADA).append(File.separator)
					.append(prefijoArchivoCancelacionesFinacle).append(fechaArchivoFinacle).append(".enc");
			  break;
		default:
			  break;
		}
		return StringUtils.replace(
						archivoFinacle.toString(), "/", File.separator);
	}
	
	/**
	 * 
	 * @param prefijo
	 * @param nombrePropiedad
	 * @return
	 */
	public String obtenerPropiedadPortabilidadBaz(String prefijo, String nombrePropiedad) {
		// Escribir mensaje en el log
		String mensajeInicio = "Obteniendo propiedad: " + prefijo + "." + nombrePropiedad;
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);
				
		// Cargar el archivo de properties
		Propiedades properties = new Propiedades();				
		String cadenaPropiedad = prefijo + "." + nombrePropiedad;
		String valorPropiedad = "";		
		
		try {
			valorPropiedad = String
					.valueOf(properties.obtenValorParametro(prefijo, nombrePropiedad));
		} 
		catch (IllegalArgumentException e) {
			String mensajeEx = UtilidadesCommons.getMessageException(e);
			String mensaje = "Ocurrió un problema al obtener la propiedad " + cadenaPropiedad + ", " + mensajeEx;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}
		
		return valorPropiedad;
	}
	
	/**
	 * 
	 * @param tipoArchivo
	 * @return
	 */
	public String crearFechaArchivo(String tipoArchivo) {

		// Escribir mensaje en el log
		String mensajeInicio = "Creando fecha del archivo, tipo: " + tipoArchivo;
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);
		
		DateTimeFormatter formatoFecha = null;

		if ("Finacle".equals(tipoArchivo)) {
			// Crear formato de fecha para el nombre del archivo de Finacle
			formatoFecha = DateTimeFormatter.ofPattern("ddMMyy");
		} 
		else {
			// Crear formato de fecha para el nombre del archivo de Alnova
			formatoFecha = DateTimeFormatter.ofPattern("yyMMdd");
		}

		// Obtener la fecha actual
		LocalDate fechaActual = LocalDate.now();
		// Formatear la fecha actual
		return fechaActual.format(formatoFecha);
	}
	
	/**
	 * 
	 * @param totalSolicitudesAlnova
	 * @param contadorSolicitudesFinacle
	 * @param numeroSecuencia
	 * @param tipoSolicitud
	 */
	public void escribirTotalesEnLog(Long totalSolicitudesAlnova, Long contadorSolicitudesFinacle, Long numeroSecuencia,
			String tipoSolicitud) {
		String inicioMnesaje = "Total de ";
		String mensaje = inicioMnesaje + tipoSolicitud + " de portabilidad de nómina en Alnova: "
				+ totalSolicitudesAlnova;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		mensaje = inicioMnesaje + tipoSolicitud + " de portabilidad de nómina en Finacle: "
				+ (contadorSolicitudesFinacle - ConstantesCommons.NUMERO.DOS);
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		mensaje = inicioMnesaje + tipoSolicitud + " de portabilidad de nómina en Alnova Unificado: "
				+ (numeroSecuencia - ConstantesCommons.NUMERO.DOS);
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}
	
	/**
	 * 
	 * @return
	 */
	public String obtenerNombreArchivoLlave() {

		// Escribir mensaje en el log
		String mensajeInicio = "Obteniendo propiedades de los archivos llave.";
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);

		// Nombre de la carpeta donde se encuentra la llave privada
		String carpetaRelativaLlaves = obtenerPropiedadPortabilidadBaz(
				PREFIJO_PORTABILIDAD_NOMINA_BAZ, "carpeta.llaves.finacle");

		// Ruta completa de la carpeta que contiene las llaves
		StringBuilder rutaCarpetaLlaves = new StringBuilder();
		rutaCarpetaLlaves.append(System.getProperty(ConstantesCommons.DIR_CONFIG_BASE));
		rutaCarpetaLlaves.append(carpetaRelativaLlaves);
		
		// Ruta completa del archivo de llave
		return StringUtils.replace(rutaCarpetaLlaves.toString(), "/", File.separator);
	}
	
	/**
	 * 
	 * @param nombreArchivoCifradoFinacle
	 * @param rutaCompletaLLavePrivada
	 * @param nombreArchivoDescifradoEnLog
	 */
	public void decifrar(String nombreArchivoCifradoFinacle,
			String rutaCompletaLLavePrivada, String nombreArchivoDescifradoEnLog) {

		// Escribir mensaje en el log
		String mensajeInicio = "Inicia descifrado del archivo " + nombreArchivoCifradoFinacle
				+ " con llave privada " + rutaCompletaLLavePrivada;
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);
		
		EncryptDecrypt encryptDecrypt = new EncryptDecrypt();
		encryptDecrypt.procesoDecifrado(rutaCompletaLLavePrivada, nombreArchivoCifradoFinacle, nombreArchivoDescifradoEnLog);
	}
	
	/**
	 * 
	 * @param tipoArchivo
	 * @return
	 */
	public String obtenerNombreArchivoAlnova(String tipoArchivo) {
		
		// Escribir mensaje en el log
		String mensajeInicio = "Obteniendo nombre del archivo alnova, tipo: " + tipoArchivo;
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);
				
		String prefijoArchivoAlnova = ""; 
		
		switch (tipoArchivo) {
			case "solicitudesAlnovaBazOriginal":
				// Prefijo por default del nombre del archivo de Alnova.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(
						PREFIJO_PORTABILIDAD_NOMINA_BAZ, "archivo.solicitudes.alnova");
				break;
	
			case SOLICITUDES_ALNOVA_BAZ_UNIFICADO:
				// Prefijo del nombre del archivo de alnova unificado.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(PREFIJO_PORTABILIDAD_NOMINA_BAZ,
						ARCHIVO_SOLICITUDES_ALNOVA_UNIFICADO);
				break;
			case "cancelacionesAlnovaBazOriginal":
				// Prefijo por default del nombre del archivo de Alnova.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(
						PREFIJO_PORTABILIDAD_NOMINA_BAZ, "archivo.cancelaciones.alnova");
				break;
			case CANCELACIONES_ALNOVA_BAZ_UNIFICADO:
				// Prefijo del nombre del archivo de alnova unificado.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(
						PREFIJO_PORTABILIDAD_NOMINA_BAZ, ARCHIVO_CANCELACIONES_ALNOVA_UNIFICADO);
				break;
			case "respuestasAlnovaBazOriginal":
				// Prefijo por default del nombre del archivo de Alnova.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(
						PREFIJO_PORTABILIDAD_NOMINA_BAZ, "archivo.respuestas.alnova");
				break;
			case RESPUESTAS_ALNOVA_BAZ_UNIFICADO:
				// Prefijo del nombre del archivo de alnova unificado.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(
						PREFIJO_PORTABILIDAD_NOMINA_BAZ, ARCHIVO_RESPUESTAS_ALNOVA_UNIFICADO);
				break;
			default:
				break;
		}
		
		String carpetaCompartidaReporteria = obtenerPropiedadPortabilidadBaz(
				PREFIJO_PORTABILIDAD_NOMINA_BAZ, "carpeta.entrada.reporteria.alnova");
		String fechaArchivo = crearFechaArchivo(ALNOVA);		
		
		// Ruta completa del archivo de Alnova
		StringBuilder nombreArchivoAlnova = new StringBuilder();
		nombreArchivoAlnova.append(System.getProperty(ConstantesCommons.DIR_CONFIG_BASE))
				.append(carpetaCompartidaReporteria)
				.append(File.separator)
				.append(CARPETA_ENTRADA)
				.append(File.separator).append(prefijoArchivoAlnova)
				.append(fechaArchivo);

		return StringUtils.replace(
				nombreArchivoAlnova.toString(), "/", File.separator);
	}
	
	
	
	
	
	public String crearArchivoTemp(String tipoArchivo) {
		
		// Escribir mensaje en el log
		String mensajeInicio = "Crear archivo temporal, tipo: " + tipoArchivo;
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);
				
		String prefijoArchivoAlnova = ""; 
		
		switch (tipoArchivo) {
			case SOLICITUDES_ALNOVA_BAZ_UNIFICADO:
				// Prefijo del nombre del archivo de alnova unificado.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(PREFIJO_PORTABILIDAD_NOMINA_BAZ,
						ARCHIVO_SOLICITUDES_ALNOVA_UNIFICADO);
				break;
			case CANCELACIONES_ALNOVA_BAZ_UNIFICADO:
				// Prefijo del nombre del archivo de alnova unificado.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(
						PREFIJO_PORTABILIDAD_NOMINA_BAZ, ARCHIVO_CANCELACIONES_ALNOVA_UNIFICADO);
				break;
			case RESPUESTAS_ALNOVA_BAZ_UNIFICADO:
				// Prefijo del nombre del archivo de alnova unificado.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(
						PREFIJO_PORTABILIDAD_NOMINA_BAZ, ARCHIVO_RESPUESTAS_ALNOVA_UNIFICADO);
				break;
			default:
				break;
		}
		
		String carpetaCompartidaReporteria = obtenerPropiedadPortabilidadBaz(
				PREFIJO_PORTABILIDAD_NOMINA_BAZ, "carpeta.temporal.archivos.unificados");
		String fechaArchivo = crearFechaArchivo(ALNOVA);		
		
		// Ruta completa del archivo de Alnova
		StringBuilder nombreArchivoAlnova = new StringBuilder();
		nombreArchivoAlnova.append(System.getProperty(ConstantesCommons.DIR_CONFIG_BASE))
				.append(carpetaCompartidaReporteria)
				.append(File.separator)
				.append(prefijoArchivoAlnova)
				.append(fechaArchivo);

		return StringUtils.replace(
				nombreArchivoAlnova.toString(), "/", File.separator);
	}
	
	
	public String obtenerNombreArchivoUnificado(String tipoArchivo) {
		
		// Escribir mensaje en el log
		String mensajeInicio = "Crear archivo temporal, tipo: " + tipoArchivo;
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);
				
		String prefijoArchivoAlnova = ""; 
		
		switch (tipoArchivo) {
			case SOLICITUDES_ALNOVA_BAZ_UNIFICADO:
				// Prefijo del nombre del archivo de alnova unificado.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(PREFIJO_PORTABILIDAD_NOMINA_BAZ,
						ARCHIVO_SOLICITUDES_ALNOVA_UNIFICADO);
				break;
			case CANCELACIONES_ALNOVA_BAZ_UNIFICADO:
				// Prefijo del nombre del archivo de alnova unificado.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(
						PREFIJO_PORTABILIDAD_NOMINA_BAZ, ARCHIVO_CANCELACIONES_ALNOVA_UNIFICADO);
				break;
			case RESPUESTAS_ALNOVA_BAZ_UNIFICADO:
				// Prefijo del nombre del archivo de alnova unificado.
				prefijoArchivoAlnova = obtenerPropiedadPortabilidadBaz(
						PREFIJO_PORTABILIDAD_NOMINA_BAZ, ARCHIVO_RESPUESTAS_ALNOVA_UNIFICADO);
				break;
			default:
				break;
		}
		String fechaArchivo = crearFechaArchivo(ALNOVA);		
		
		// Ruta completa del archivo de Alnova
		StringBuilder nombreArchivoAlnova = new StringBuilder();
		nombreArchivoAlnova.append(File.separatorChar).append(prefijoArchivoAlnova).append(fechaArchivo);
		return nombreArchivoAlnova.toString();
	}

	/**
	 * 
	 * @param secuencia
	 * @param lineaRegistroSumario
	 * @param longitudUsoFuturoSumario
	 * @return
	 */
	public String crearRegistroSumario(Long secuencia, String lineaRegistroSumario, int longitudUsoFuturoSumario) {
		// Escribir mensaje en el log
		String mensajeInicio = "Creando registro sumario.";
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);
				
		String cadenaSecuencia = "" + secuencia;
	
		String tipoRegistro = StringUtils.substring(lineaRegistroSumario, 0, 
				ConstantesCommons.NUMERO.DOS);
	
		cadenaSecuencia = rellenarNumero(cadenaSecuencia, 
				ConstantesCommons.NUMERO.SIETE);
	
		String codigoOperacion = StringUtils.substring(lineaRegistroSumario, 
				ConstantesCommons.NUMERO.NUEVE, 
				ConstantesCommons.ONCE);
	
		String totalRegistros = "" + (secuencia - ConstantesCommons.NUMERO.DOS);
		totalRegistros = rellenarNumero(totalRegistros, ConstantesCommons.NUMERO.SIETE);
	
		// Se crea la linea de uso futuro, se crea con la logitud menos 1 para agregar un punto al final
		String usoFuturo = rellenarCadena("", longitudUsoFuturoSumario - 1);
	
		StringBuilder lineaSumarioUnificado = new StringBuilder();
		lineaSumarioUnificado
		// 01
		.append(tipoRegistro)
		// 02
		.append(cadenaSecuencia)
		// 03
		.append(codigoOperacion)
		// 04
		.append(totalRegistros)
		// 05
		.append(usoFuturo).append(".");
	
		return lineaSumarioUnificado.toString();
	}
	
	/**
	 * 
	 * @param nombreArchivoOrigen
	 * @param nombreArchivoUnificado
	 * @return
	 */
	public Map<String, Object> crearCopiaArchivoUnificado(String nombreArchivoOrigen, String nombreArchivoUnificado) {
		
		// Escribir mensaje en el log
		String mensajeInicio = "Creando copia de archivo " + nombreArchivoOrigen
				+ " a unificado " + nombreArchivoUnificado;
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);
				
		// Map con el resultado de generar una copia del archivo
		Map<String, Object> mapResultCopia = new HashMap<>();
		String mensaje = "";
		// Contabilizar el numero de lineas.
		Long numeroTotalLineasArchivoOrigen = utilidadesFileHelper.obtenerNumeroDeLineas(nombreArchivoOrigen);
		mensaje = "Número total de lineas en el archivo origen de Alnova: " + numeroTotalLineasArchivoOrigen;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		// Cargar contenido del archivo original en un BufferedReader
		BufferedReader bufferedReader = utilidadesFileHelper.leerArchivo(nombreArchivoOrigen);
		// Variable que almacena la linea del archivo que se esta leyendo.
		String lineaFileOrigin = null;
		// Crear buffer writer para escribir contenido de archivo original en archivo
		// copia
		OutputStreamWriter outputStreamWriter = utilidadesFileHelper.crearOutputStreamWriterTrue(nombreArchivoUnificado);
		UtilidadesCommons.escribirMensajeEnLog("NOMBRE ARCHIVO: " + nombreArchivoUnificado); 
		// Contador de lineas leidas en el archivo origen
		Long contadorLineas = 1L;
		// Variable que almacena la linea sumario del archivo
		String lineaRegistroSumario = "";

		// Validar si buffer writter y buffer reader no son null

		try {
			// Leer linea por linea el contenido del archivo
			while ((lineaFileOrigin = bufferedReader.readLine()) != null) {
				// Guardar la linea
				lineaRegistroSumario = lineaFileOrigin;
				// Validar si la linea no es la ultima del archivo, ya que este corresponde al
				// registro sumario.
				if (!contadorLineas.equals(numeroTotalLineasArchivoOrigen)) {
					mensaje = "Escribiendo linea: " + lineaFileOrigin;
					// Escribir linea al final del archivo copia
					outputStreamWriter.write(lineaFileOrigin);
					// Escribir el separador de lineas
					outputStreamWriter.write(System.lineSeparator());
					// Incrementar el contador de lineas escritas en el archivo copia
					contadorLineas += 1;
				}
			}

			// Resultado de la copia realizada
			mapResultCopia.put(RESULTADO_COPIA, ARCHIVO_COPIADO);
			// Numero de lineas copiadas en el archivo
			mapResultCopia.put("NUMERO_LINEAS_COPIADAS", (contadorLineas - 1));
			// Linea que corresponde al registro usmario, esta linea no es copiada en el
			// archivo
			mapResultCopia.put("REGISTRO_SUMARIO", lineaRegistroSumario);
		} 
		catch (IOException e) {
			// Obtener el mensaje de la excepcion
			String mensajeEx = UtilidadesCommons.getMessageException(e);
			String mensajeErr = "Ocurrio un problema al realizar la copia del archivo " + nombreArchivoOrigen + " a "
					+ nombreArchivoUnificado + ", " + mensajeEx;
			// Agregar al map el mensaje de error
			mapResultCopia.put(RESULTADO_COPIA, mensajeErr);
			UtilidadesCommons.escribirMensajeEnLog(mensaje);

			// Eliminar archivo copia si es que existe
			utilidadesFileHelper.eliminarArchivo(nombreArchivoUnificado);
		} 
		finally {
			// Siempre cerrar los buffered reader y writer
			utilidadesFileHelper.cerrarBufferedReader(bufferedReader);
			utilidadesFileHelper.cerrarOutputStreamWriter(outputStreamWriter);
			// Validar si existen los dos archivos, entonces hay que borrar el original	
		}
		return mapResultCopia;
	}
	
	/**
	 * 
	 * @param nombreArchivoOrigen
	 * @param nombreArchivoUnificado
	 */
	public void eliminarArchivoOriginalAlnova(String nombreArchivoOrigen, String nombreArchivoUnificado) {
		
		// Buscar el archivo unificado	
		String respuestaBuscarArchivoUnificado = utilidadesFileHelper.buscarArchivo(nombreArchivoUnificado);
			
		// Validar que el archivo unificado exista, si existe entonces se puede borrar el original.
		if (!StringUtils.equals(ARCHIVO_ENCONTRADO, respuestaBuscarArchivoUnificado)) {
			utilidadesFileHelper.eliminarArchivo(nombreArchivoOrigen);
		}				
	}
	
	/**
	 * 
	 * @param bufferedWriterUnificado
	 * @param lineaRegistroSumario
	 * @return
	 */
	public String escribirRegistroSumario(OutputStreamWriter outputStreamWriterUnificado, String lineaRegistroSumario) {
		
		// Escribir mensaje en el log
		String mensajeInicio = "Escribiendo registro sumario.";
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);
				
		// Mensaje de exito
		String mensaje = "SUMARIO_AGREGADO";
		try {
			// Escribir el registro sumario al final del archivo de unificado
			outputStreamWriterUnificado.write(lineaRegistroSumario);
		} 
		catch (IOException e) {
			// Mensaje de la excepcion
			String mensajeEx = UtilidadesCommons.getMessageException(e);
			// Mensaje para el log
			mensaje = "Ocurrió un problema al escribir el registro sumario en el archivo de alnova unificado, "
					+ "por lo tanto dicho archivo será eliminado, " + mensajeEx;
			// Escribir mensaje en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		} 
		finally {
			// Siempre se cierra el OutputStream Writer
			utilidadesFileHelper.cerrarOutputStreamWriter(outputStreamWriterUnificado);
		}
		return mensaje;
	}
	
	/**
	 * 
	 * @return
	 */
	public static String getIP() {
	  String ipLocal = "0.0.0.0";
	  try {
	    InetAddress ip = InetAddress.getLocalHost();
	    ipLocal = ip.getHostAddress();
	  }
	  catch (UnknownHostException e) {
	    LogueoDetalle.logExcepcion("Ocurrio un error al obtener la ip del sevidor", 
	    		  "getIP", UtilidadesUnificacionPortabilidad.class, e);
	    LogueoDetalle.logInfo("Ocurrio un error al obtener la ip del sevidor : " 
	    		  + e.getMessage());
	    return "0.0.0.0";
	  }
	  return ipLocal;
	}
}
