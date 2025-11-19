package com.baz.captacion.jobs.portabilidad.respuesta.ctrl;

import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.sql.Array;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Struct;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.KafkaException;
import org.apache.kafka.common.errors.AuthenticationException;
import org.apache.kafka.common.serialization.StringDeserializer;

import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.helper.MailHelper;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.portabilidad.respuesta.dao.CargaRespuestasPortaDao;
import com.baz.captacion.jobs.portabilidad.respuesta.entity.Portabilidad;
import com.baz.captacion.jobs.portabilidad.respuesta.helper.ProcesarMensajesHelper;
import com.baz.captacion.jobs.portabilidad.respuesta.utils.Constantes;
import com.baz.captacion.jobs.portabilidad.respuesta.utils.EntResponse;
import com.baz.captacion.jobs.portabilidad.respuesta.utils.EntResponseBD;
import com.baz.captacion.jobs.portabilidad.respuesta.utils.Response;
import com.baz.captacion.jobs.portabilidad.respuesta.utils.ResponseKafka;
import com.baz.captacion.jobs.portabilidad.respuesta.utils.UtilidadesBD;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CargaRespuestasPortaCtrl {

	private static final Logger LOGGER = Logger.getLogger(CargaRespuestasPortaCtrl.class.getName());
	private static Map<String, String> exceptionsKafka = inicializaExceptions();
	private static String mensajeError = null;
	private static final String MSG_ERR_USUARIO = "Ocurrió un problema al cargar el archivo.";

	private CargaRespuestasPortaCtrl() {
		super();
	}

	/**
	 * 
	 * Descripcion del metodo: Ejecuta y muestra logs para truncar tabla temporal.
	 * 
	 * @author 10050796
	 * 
	 * @param claveSp : String
	 * 
	 * @return void
	 * 
	 */
	public static Response truncarTabla(String claveSp) {
		String mensaje = "";
		// Truncar la tabla temporal
		Response responseTruncarTabla = CargaRespuestasPortaDao.truncarTabla(claveSp);
		// Agregar mensaje a log en consola con el codigo del SP de truncar tabla temporal
		mensaje = "Codigo de operacion: " + responseTruncarTabla.getCodigoOperacion();
		UtilidadesCommons.escribirMensajeEnLog(mensaje); 
		mensaje = "Mensaje de truncado: " + responseTruncarTabla.getMensaje();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Verificar que responda el sp con exito
		if (responseTruncarTabla.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			mensaje = "Tabla truncada exitosamente.";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		} 
		else {
			mensaje = "Error al truncar la tabla. ";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}
		return responseTruncarTabla;
	}

	/**
	 * 
	 * Descripcion del metodo: Metodo que ejecuta SP PROCEDURE SP_REPORTE_PORTA 
	 * 
	 * @author 10050796
	 * 
	 * @param claveSp : String
	 * 
	 * @return Response : commons.model.Response
	 * 
	 */
	public static EntResponseBD realizarMergeTabla(String claveSp) {
		String mensaje = "";
		EntResponseBD responseEnviarTablaTemporal = CargaRespuestasPortaDao.realizarMerge(claveSp);
		// Agregar mensaje a log en consola con el codigo del SP 
		mensaje = "Regresando de ejecutar SP con codigo de operacion: " + responseEnviarTablaTemporal.getCodigoOperacion();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);  
		mensaje = "Mensaje de merge: " + responseEnviarTablaTemporal.getMensaje();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		mensaje = "Registros actualizados: " + responseEnviarTablaTemporal.getConteoUno();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Verificar que responda el sp con exito
		if (responseEnviarTablaTemporal.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			mensaje = "SP ejecutado con exito.";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		} 
		else {
			mensaje = "Error al ejecutar SP: " + claveSp;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}
		return responseEnviarTablaTemporal;
	}

	/**
	 * Consume mensajes de un topico en especifico.
	 * 
	 * nombreTopico: nombre del topico del cual se consumen los mensajes.
	 * 
	 * @param nombreTopico 
	 * 
	 * @return EntResponse()
	 */
	public static EntResponse consumer(String nombreTopico) {

		String mensaje = null;
		Consumer<String, String> consumer = null;
		List<String> mensajesRecibidos = new ArrayList<>();
		List<String> camposTabla = new ArrayList<>();
		ResponseKafka responseKafka = null;
		int numMensajesRecibidos = 0;
		mensajeError = "";
		EntResponseBD responseEnviarTablaTemporal = new EntResponseBD();
		try { 
			// Configurar consumidor de Kafka
			consumer = configurarConsumidor();
			mensaje = "INICIANDO CONSUMO DE MENSAJES DEL TOPICO: " + nombreTopico;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);

			// Consumir mensajes
			mensajesRecibidos = consumirMensaje(consumer, nombreTopico);
			numMensajesRecibidos = mensajesRecibidos.size();

			if (numMensajesRecibidos > 0) {
				mensaje = "INFORMACIÓN RECIBIDA EXITOSAMENTE DESDE EL TOPICO DE KAFKA";
				responseKafka = new ResponseKafka(mensaje, true, nombreTopico, numMensajesRecibidos, 0);
				mostrarResponseKafka(responseKafka);
				camposTabla = crearListaRegistros(mensajesRecibidos);
				// Enviar registros a la tabla temporal
				responseEnviarTablaTemporal = enviarRegistrosTabla(camposTabla, responseEnviarTablaTemporal);
				// Confirmar lectura si el SP retorna código de operación 1
				if (responseEnviarTablaTemporal.getCodigoOperacion() == Constantes.UNO) {
					// Realizar commit manual de offsets
					// consumer.commitSync();
					UtilidadesCommons.escribirMensajeEnLog("Offsets confirmados exitosamente.");
				} else {
					UtilidadesCommons.escribirMensajeEnLog("No se confirmaron los offsets ya que ocurrio un error al cargar los registros en la TT.");
				}
			} 
			else {
				mensaje = "NO SE RECIBIERON MENSAJES DESDE EL TOPICO DE KAFKA";
				responseEnviarTablaTemporal.setCodigoOperacion(Constantes.UNO);
				if(!mensajeError.equals("")) {
					mensaje = mensaje + " | " + mensajeError;
				}
				responseKafka = new ResponseKafka(mensaje, false, nombreTopico, numMensajesRecibidos, 0);
				mostrarResponseKafka(responseKafka);
			}
			UtilidadesCommons.escribirMensajeEnLog(responseKafka.toString());
		} 
		catch (AuthenticationException e) {
			mensaje = "ERROR DE AUTENTICACIÓN: Fallo al validar certificados o credenciales. Detalles: " + e.getMessage() + " | " + mensajeError;
			e.printStackTrace();
			responseKafka = new ResponseKafka(mensaje, false, nombreTopico, numMensajesRecibidos, 0);
			mostrarResponseKafka(responseKafka);
		} 
		catch (KafkaException e) {
			mensaje = "ERROR DE KAFKA: Problemas al consumir mensajes del tópico. Detalles: " + e.getMessage() + " | " + mensajeError;
			e.printStackTrace();
			responseKafka = new ResponseKafka(mensaje, false, nombreTopico, numMensajesRecibidos, 0);
			mostrarResponseKafka(responseKafka);
		} 
		catch (Exception e) {
			mensaje = "ERROR GENERAL AL RECIBIR INFORMACIÓN DEL TÓPICO DE KAFKA: " + e.getMessage() + " | " + mensajeError;
			e.printStackTrace();
			responseKafka = new ResponseKafka(mensaje, false, nombreTopico, numMensajesRecibidos, 0);
			mostrarResponseKafka(responseKafka);
		} 
		finally {
			cerrarConsumidor(consumer);
		}

		// Retornar respuesta
		EntResponse response;
		if(Boolean.TRUE.equals(responseKafka.getEstatus()) && responseEnviarTablaTemporal.getCodigoOperacion() == 1) {
			response = new EntResponse(
					1, 
					"Exito", 
					"Proceso ejecutado con exito", 
					"Mensajes recibidos de kafka: " + camposTabla.size() + " | " + "Mensajes enviados a TT: " + responseEnviarTablaTemporal.getConteoUno(),
					null);
		} else {
			response = new EntResponse(
					0, 
					"Error", 
					"Ocurrio un error inesperado: " + responseKafka.getMensaje() + " | " + responseEnviarTablaTemporal.getMensaje(), 
					"Mensajes recibidos de kafka: " + camposTabla.size() + " | " + "Mensajes enviados a TT: " + responseEnviarTablaTemporal.getConteoUno(),
					null);
		}
		return response;
	}

	private static EntResponseBD enviarRegistrosTabla(List<String> registrosConsumer, EntResponseBD responseInsertarArray) {
		int tamArregloObject = Constantes.ONCE;
		Connection conexionBd = null;
		Struct[] arregloStructObject = new Struct[registrosConsumer.size()];
		int contadorStruct = 0;
		Array sqlArray = null;

		try {
			Map<String, String> mapaPropiedadesBd = ProcesarMensajesHelper.obtenerPropiedadesBd(
					Constantes.SECCION_PROYECTO_REPORTE,
					Constantes.DESCRIPCION_OBJETO, 
					Constantes.DESCRIPCION_TABLA, 
					Constantes.SP_00002,
					Constantes.PROPERTIES_SECCION_BASE_DATOS);

			conexionBd = UtilidadesBD.obtenerConexionBd(
					mapaPropiedadesBd.get(Constantes.CONEXIONBD),
					mapaPropiedadesBd.get(Constantes.USUARIOBD),
					mapaPropiedadesBd.get(Constantes.CONTRASENIABD));

			for (String linea : registrosConsumer) {
				Object[] arregloDeObjectos = ProcesarMensajesHelper.crearArregloDeObjetosConsumer(linea, tamArregloObject);
				try {
					Struct structObject = conexionBd.createStruct(
							mapaPropiedadesBd.get(Constantes.DESCRIPCION_OBJETO),
							arregloDeObjectos);
					arregloStructObject[contadorStruct++] = structObject;
				} 
				catch (SQLException e) {
					UtilidadesBD.cerrarConexionBd(conexionBd, MSG_ERR_USUARIO);
					UtilidadesCommons.escribirMensajeEnLog("Error al crear Struct: " + getMessageException(e));
					LOGGER.log(Level.SEVERE, Constantes.TIPO_ESTATUS_ERROR, e);
					return responseInsertarArray;
				}
			}

			UtilidadesCommons.escribirMensajeEnLog("Creando SQL Array con " + contadorStruct + " Objetos");
			sqlArray = UtilidadesBD.crearSqlArray(conexionBd, arregloStructObject,
					mapaPropiedadesBd.get(Constantes.DESCRIPCION_TABLA));

			UtilidadesCommons.escribirMensajeEnLog("SQL Array creado correctamente.");
			UtilidadesCommons.escribirMensajeEnLog("Iniciando inserción de SQL Array en el SP");

			responseInsertarArray = CargaRespuestasPortaDao.insertarArraySql(
					sqlArray,
					conexionBd,
					mapaPropiedadesBd.get(Constantes.DEFINICION_SP),
					"Registros de consumidor");

			UtilidadesCommons.escribirMensajeEnLog("Finalizando inserción de SQL Array en el SP");
			logdetalleResponse(responseInsertarArray);

		} 
		catch (SQLException e) {
			UtilidadesBD.cerrarConexionBd(conexionBd, MSG_ERR_USUARIO);
			UtilidadesCommons.escribirMensajeEnLog("Error general SQL: " + getMessageException(e));
			LOGGER.log(Level.SEVERE, Constantes.TIPO_ESTATUS_ERROR, e);
		}
		return responseInsertarArray;
	}

	private static List<String> crearListaRegistros(List<String> mensajesConsumer) {
		List<Portabilidad> datos = new ArrayList<>();
		Map<String, String> catalogo = inicializaCatalogo();
		for (String msn : mensajesConsumer) {
			try {
				Portabilidad portabilidad = new Portabilidad();
				ObjectMapper mapper = new ObjectMapper();
				JsonNode root = mapper.readTree(msn);
				JsonNode detalle = root.path("detalle");
				JsonNode porta = detalle.path("portabilidad");
				if (root.has("encabezado") && detalle.has("cabecero") && detalle.has("portabilidad") && detalle.has("resumen") && porta.has("rfc")) {
					portabilidad.setIdSucursal("");
					portabilidad.setIdEmpleado("");
					portabilidad.setFolioSolicitud(asignarCampo(porta, "folioSolicitud"));
					portabilidad.setNombreNominado(asignarCampo(porta, "nombreNominado"));
					portabilidad.setCurp(asignarCampo(porta, "curp"));
					portabilidad.setRfc(asignarCampo(porta, "rfc"));
					portabilidad.setFechaRegistro(asignarCampo(porta, "fechaRegistro"));
					portabilidad.setClaveAceptacionRechazo(asignarCampo(porta, "claveAceptacionRechazo"));
					portabilidad.setFechaAceptacionRechazo(asignarCampo(porta, "fechaAceptacionRechazo"));
					portabilidad.setCanalOrigen("");
					for (Map.Entry<String, String> entry : catalogo.entrySet()) {
						if (portabilidad.getClaveAceptacionRechazo().equals(entry.getKey())) {
							portabilidad.setCanalOperacion(entry.getValue());
							break;
						}
					}
					datos.add(portabilidad);
				}
			} 
			catch (Exception e) {
				UtilidadesCommons.escribirMensajeEnLog("Error procesando mensaje: " + e.getMessage());
			}
		}
		List<String> listaRegistros = new ArrayList<>();
		for (Portabilidad porta : datos) {
			String registro = porta.getIdSucursal() + "|" +
					porta.getIdEmpleado() + "|" +
					porta.getFolioSolicitud() + "|" +
					porta.getNombreNominado() + "|" +
					porta.getCurp() + "|" +
					porta.getRfc() + "|" +
					porta.getFechaRegistro() + "|" +
					porta.getClaveAceptacionRechazo() + "|" +
					porta.getFechaAceptacionRechazo() + "|" +
					porta.getCanalOrigen() + "|" +
					porta.getCanalOperacion();
			listaRegistros.add(registro);
		}
		return listaRegistros;
	}

	private static String asignarCampo(JsonNode nodo, String campo) {
		if (nodo.has(campo)) {
			return nodo.path(campo).asText();
		} 
		else {
			UtilidadesCommons.escribirMensajeEnLog("Campo '" + campo + "' no encontrado en el mensaje");
			return null;
		}
	}

	/**
	 * Inicializa un Map con las claves de aceptacion
	 * @return Map
	 */
	private static Map<String, String> inicializaCatalogo() {
		Map<String, String> catalogo = new HashMap<>();
		catalogo.put("00", "SOLICITUD ACEPTADA");
		catalogo.put("01", "CUENTA INEXISTENTE");
		catalogo.put("02", "CUENTA CANCELADA");
		catalogo.put("03", "FECHA DE NACIMIENTO INCORRECTA");
		catalogo.put("04", "CUENTA A LA VISTA NO RECIBE DEPOSITOS DE NOMINA");
		catalogo.put("05", "CUENTA CON BLOQUEO JUDICIAL");
		catalogo.put("06", "CUENTA ORDENANTE CON PORTABILIDAD ACTIVA");
		catalogo.put("07", "INHABILITACION POR ACLARACION");
		catalogo.put("08", "CUENTA CON BLOQUEO ADMINISTRATIVO");
		catalogo.put("09", "LA CUENTA NO PERTENECE A PERSONA FISICA");
		return catalogo;
	}

	/**
	 * Obtiene la configuración del consumidor
	 * 
	 * @return Consumer<String, String>
	 */
	private static Consumer<String, String> configurarConsumidor() throws KafkaException {

		Properties props = new Properties();
		Propiedades properties = new Propiedades();
		// Obtener la carpeta superior del directorio base
		String basePath = System.getProperty(Constantes.DIR_CONFIG_BASE);
		File baseDir = new File(basePath);
		String parentPath = baseDir + "/config/resources/";
		parentPath = parentPath.replace("/", File.separator);

		String brokers = null;
		String clientId = null;
		String groupId = null;
		boolean banderaProperties = false;

		try {
			brokers = CargaRespuestasPortaDao.realizarConsultaParametros("FQDN_BROKERS_KAFKA_PORTABILIDAD").get(0);
			clientId = CargaRespuestasPortaDao.realizarConsultaParametros("CLIENT_ID_PORTABILIDAD").get(0);
			groupId = CargaRespuestasPortaDao.realizarConsultaParametros("GROUP_ID_PORTABILIDAD").get(0);
		}
		catch(IndexOutOfBoundsException e) {
			UtilidadesCommons.escribirMensajeEnLog("No se encontro informacion en la tabla de parametros");
			banderaProperties = true;
		}

		if(brokers == null) {
			brokers = properties.obtenValorParametro(
					Constantes.SECCION_KAFKA, 
					Constantes.BROKERS);
		}
		if(clientId == null) {
			clientId = properties.obtenValorParametro(
					Constantes.SECCION_KAFKA, 
					Constantes.CLIENTID);
		}
		if(groupId == null) {
			groupId = properties.obtenValorParametro(
					Constantes.SECCION_KAFKA, 
					Constantes.GROUPID);
		}

		if(banderaProperties) {
			UtilidadesCommons.escribirMensajeEnLog("Datos de configuracion kafka properties: ");
			UtilidadesCommons.escribirMensajeEnLog(brokers);
			UtilidadesCommons.escribirMensajeEnLog(clientId);
			UtilidadesCommons.escribirMensajeEnLog(groupId);
		}

		props.put("bootstrap.servers", brokers);
		props.put("key.deserializer", StringDeserializer.class.getName());
		props.put("value.deserializer", StringDeserializer.class.getName());
		props.put("group.id", groupId);
		props.put("auto.offset.reset", "earliest");
		props.put("enable.auto.commit", "false");
		props.put("security.protocol", "SSL");
		props.put("sasl.mechanism", "SASL_SSL");
		props.put("ssl.truststore.location", parentPath + "SISTEMASCENTRALES.truststore.jks");
		props.put("ssl.truststore.password", "SISTEMASCENTRALES");
		props.put("ssl.keystore.location", parentPath + "SISTEMASCENTRALES.keystore.jks");
		props.put("ssl.keystore.password", "SISTEMASCENTRALESkey");
		props.put("ssl.key.password", "SISTEMASCENTRALESkey");
		props.put("ssl.endpoint.identification.algorithm", "");
		props.put("client.id", clientId);

		UtilidadesCommons.escribirMensajeEnLog("CONFIGURACIÓN DEL CONSUMIDOR DE KAFKA COMPLETADA CON ÉXITO");
		return new KafkaConsumer<>(props);
	}

	/**
	 * Consume mensajes como consumidor de Kafka
	 * 
	 * Configuracion del consumidor
	 * Nombre del topico
	 * 
	 * @param consumer
	 * @param nombreTopico
	 * 
	 * @return Lista de mensajes en formato JSON
	 */
	public static List<String> consumirMensaje(Consumer<String, String> consumer, String nombreTopico) {
		List<String> mensajesJson = new ArrayList<>();
		consumer.subscribe(Collections.singletonList(nombreTopico));
		try {
			ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(5000));
			for (ConsumerRecord<String, String> mensajeKafka : records) {
				mensajesJson.add(mensajeKafka.value());
				UtilidadesCommons.escribirMensajeEnLog("MENSAJE CONSUMIDO DE PARTICIÓN " + mensajeKafka.partition() + " CON OFFSET " + mensajeKafka.offset());
				UtilidadesCommons.escribirMensajeEnLog("MENSAJE: " + mensajeKafka.value());
			}
		} 
		catch (Exception exception) {
			mensajeError = manejarError(exception);
			UtilidadesCommons.escribirMensajeEnLog(mensajeError);
		}
		return mensajesJson;
	}

	/**
	 * Maneja los errores del consumidor Kafka
	 * @param e Excepción
	 * @return Descripción del error
	 */
	private static String manejarError(Exception e) {
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		e.printStackTrace(pw);
		String stackTraceAsString = sw.toString();

		// Se obtiene el posible error basado en las excepciones registradas
		String mensaje = obtenerException(stackTraceAsString);
		UtilidadesCommons.escribirMensajeEnLog(mensajeError);
		return mensaje;
	}

	/**
	 * Obtiene la descripción del error basado en el stack trace
	 * @param stackTrace Stack trace de la excepción
	 * @return Descripción del error
	 */
	private static String obtenerException(String stackTrace) {
		String error = "Error desconocido... ";
		for (Map.Entry<String, String> entry : exceptionsKafka.entrySet()) {
			if (stackTrace.contains(entry.getKey())) {
				error = entry.getValue();
				break;
			}
		}
		return error;
	}

	/**
	 * Cierra consumidor de Kafka
	 */
	private static void cerrarConsumidor(Consumer<String, String> consumer) {
		if (consumer != null) {
			consumer.close();
		}
	}

	/**
	 * Inicializa un Map con las posibles excepciones de un consumidor Kafka
	 * @return Map
	 */
	private static Map<String, String> inicializaExceptions() {
		Map<String, String> mapException = new HashMap<>();

		// Excepciones relacionadas con seguridad y autenticación
		mapException.put("SSLHandshakeException", "Error en certificados, verifica el truststore y keystore.");
		mapException.put("SSLException", "Error en SSL, verifica que las contraseñas sean correctas.");
		mapException.put("AuthenticationException", "Error de autenticación, verifica usuario y contraseña en SASL.");
		mapException.put("CertificateExpiredException", "Certificado expirado, actualiza los certificados SSL/TLS.");
		mapException.put("NoSuchAlgorithmException", "Error en el algoritmo de cifrado, puede haber un problema con la configuración de seguridad.");

		// Errores de permisos y autorización
		mapException.put("TopicAuthorizationException", "Error de permisos, no tienes acceso al tópico.");
		mapException.put("GroupAuthorizationException", "Error de permisos, no tienes acceso al grupo de consumidores.");
		mapException.put("ClusterAuthorizationException", "Error de permisos, no tienes acceso al clúster.");

		// Errores relacionados con consumo de mensajes
		mapException.put("WakeupException", "El consumidor fue despertado prematuramente.");
		mapException.put("CommitFailedException", "Error al confirmar el desplazamiento, verifica la configuración.");
		mapException.put("NoOffsetForPartitionException", "No hay desplazamiento registrado para la partición.");
		mapException.put("InvalidOffsetException", "El desplazamiento es inválido o inconsistente.");

		// Errores relacionados con tópicos y particiones
		mapException.put("UnknownTopicOrPartitionException", "Error de tópico inexistente o problema con las particiones.");
		mapException.put("NotLeaderForPartitionException", "Error, no hay líder disponible para la partición.");

		// Errores de conexión y disponibilidad
		mapException.put("TimeoutException", "Error de conexión, Kafka no responde.");
		mapException.put("NetworkException", "Error de red, el broker está sobrecargado o hay problemas de conectividad.");
		mapException.put("DisconnectedException", "El consumidor perdió conexión con el broker.");
		mapException.put("TransportException", "Error de transporte al comunicar con el broker.");

		// Errores de procesamiento de mensajes
		mapException.put("RecordDeserializationException", "Error al deserializar el mensaje, revisa el formato.");
		mapException.put("CorruptRecordException", "El mensaje está corrupto y no puede ser procesado.");
		mapException.put("OffsetOutOfRangeException", "El desplazamiento solicitado está fuera de rango.");
		mapException.put("UnsupportedForMessageFormatException", "El formato del mensaje no es compatible con la versión del broker.");

		// Errores de recursos y almacenamiento
		mapException.put("QuotaViolationException", "El consumidor ha excedido su cuota asignada.");
		mapException.put("UnknownServerException", "Error desconocido en el servidor.");
		mapException.put("OperationNotAttemptedException", "La operación no fue intentada debido a condiciones previas.");

		return mapException;
	}

	private static void mostrarResponseKafka(ResponseKafka responseKafka) {
		UtilidadesCommons.escribirMensajeEnLog("Mensaje: " + responseKafka.getMensaje());
		UtilidadesCommons.escribirMensajeEnLog("Estatus: " + responseKafka.getEstatus());
		UtilidadesCommons.escribirMensajeEnLog("Topico: " + responseKafka.getTopico());
		UtilidadesCommons.escribirMensajeEnLog("Registros consumidos: " + responseKafka.getNumRegistros());
		UtilidadesCommons.escribirMensajeEnLog("Mensaje error: " + mensajeError);
	}

	/**
	 * 
	 * Descripcion del metodo: Muestra los detalles del response creado al insertar datos sql
	 * 
	 * @author 10050796
	 * 
	 * @param response : EntResponseBD
	 * @param mensajeSp : StringBuilder
	 * @param detalleMensajeSp : StringBuilder
	 * 
	 * @return tipo de metodo : void (sin retorno)
	 * @throws SQLException, SQLException
	 * 
	 */
	private static void logdetalleResponse(EntResponseBD response) {

		String mensaje = "Mensaje: " + response.getMensaje();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		mensaje = "Total de inserciones: " + response.getConteoUno();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		mensaje = "Registros fallidos: " + response.getConteoDos();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

	}

	/**
	 * 
	 * Descripcion del metodo: Recibe una exception y regresa el toString() de la exception.
	 * 
	 * @author 10050796
	 * 
	 * @param e : Exception
	 * 
	 * @return e.toString, null : String
	 * 
	 */
	private static String getMessageException(Exception e) {
		if(e != null) {
			return e.toString();
		}
		else {
			return "LA EXCEPCION ES NULL";
		}
	}

	public static void enviarEmail(String mensaje, Response responseTruncar, EntResponse responseCargaTT, EntResponseBD responseMerge) {

		Propiedades propiedades = new Propiedades();
		String seccion = "notificaciones.sistemas.centrales.portabilidad";
		String tripeSaltoLinea = "<br><br><br>";
		String bodyInformativo = "Este es un mensaje informativo, favor de no responderlo.";
		String body = "<b>Estimados usuarios, se comparte el resultado de carga dashboard respuestas de portabilidad:</b>";
		String dobleSaltoLinea = "<br><br>";

		String bodyTruncarTabla = "Resultado de truncar tabla temporal: <br>" + 
				"<br> Código de operación: " + responseTruncar.getCodigoOperacion() + 
				"<br> Mensaje: " + responseTruncar.getMensaje() + "<br>";
		String bodyEnviarTablaTemporal = "<br> Resultado de update entre tabla temporal (TT) y tabla transaccional (TA): " + 
				"<br> Código de operación: " + responseMerge.getCodigoOperacion() +
				"<br> Mensaje: " + responseMerge.getMensaje() + 
				"<br> Registros actualizados: " + responseMerge.getConteoUno();
		if(mensaje == null) {
			String bodyProcesarArchivo = "<br> Resultado de la carga de mensajes de respuestas de portabilidad a tabla temporal: <br><br>" + 
					"<div class=\"containertwo\">"
					+ "        <p>"
					+ "            <br><b> &emsp;Nombre del topico: " + "BAZ.CBS.CAPTACION.PF.OPFIN.PORTARECEPCION" + "</b><br>"
					+ "            <br>&emsp;&emsp;&emsp; Código de operación: " + responseCargaTT.getCodigoOperacion()
					+ "            <br>&emsp;&emsp;&emsp; Mensaje: " + responseCargaTT.getMensaje()
					+ "            <br>&emsp;&emsp;&emsp; Detalle mensaje: " + responseCargaTT.getDetalleMensaje()
					+ "        </p>"
					+ "</div>";
			MailHelper.sendMailV2(propiedades.obtenValorParametro(seccion + ".respuestas", "ASUNTO"),
					propiedades.obtenValorParametro(seccion, "REMITENTE"),
					propiedades.obtenValorParametro(seccion, "DESTINATARIO").split(","), 
					body + dobleSaltoLinea + bodyTruncarTabla + bodyProcesarArchivo + 
					bodyEnviarTablaTemporal + tripeSaltoLinea + bodyInformativo,
					null,
					null);
		}
		else {
			String mensajeBody = "<br> Resultado de la carga de mensajes de kafka de respuestas de portabilidad a tabla temporal: <br>" + 
					"<div class=\"containertwo\">"
					+ "        <p>"
					+ "            <br><b> &emsp;Nombre del topico: " + "BAZ.CBS.CAPTACION.PF.OPFIN.PORTARECEPCION" + "</b><br>"
					+ "            <b>&emsp;&emsp;" +  mensaje
					+ "        </p>"
					+ "</div>";
			MailHelper.sendMailV2(propiedades.obtenValorParametro(seccion + ".respuestas", "ASUNTO"),
					propiedades.obtenValorParametro(seccion, "REMITENTE"),
					propiedades.obtenValorParametro(seccion, "DESTINATARIO").split(","), 
					body + dobleSaltoLinea + bodyTruncarTabla + mensajeBody + 
					bodyEnviarTablaTemporal + tripeSaltoLinea + bodyInformativo,
					null,
					null);
		}
	}

}
