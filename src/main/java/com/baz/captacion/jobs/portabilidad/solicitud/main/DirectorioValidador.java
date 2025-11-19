package com.baz.captacion.jobs.portabilidad.solicitud.main;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.apache.kafka.common.PartitionInfo;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.clients.consumer.KafkaConsumer;

import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.portabilidad.solicitud.utils.Constantes;
import com.baz.captacion.jobs.portabilidad.solicitud.utils.UtilidadesBD;
import com.baz.captacion.jobs.portabilidad.solicitud.ctrl.CargaSolicitudesPortaCtrl;
import com.baz.captacion.jobs.portabilidad.solicitud.dao.CargaSolicitudesPortaDao;

public class DirectorioValidador {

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

		// Crear una instancia de Propiedades
		Propiedades properties = new Propiedades();

		Connection conexion = null;
		String cadenaConexionBD = null;
		String usuarioBD = null;
		String contraseniaBD = null;
		UtilidadesCommons.escribirMensajeEnLog("PRUEBA DE CONEXION A BD PARA TABLA DE PORTABILIDAD");
		try {
			cadenaConexionBD = properties.obtenValorParametro(
					Constantes.PROPERTIES_SECCION_BASE_DATOS, 
					Constantes.CONEXIONBD);
			usuarioBD = properties.obtenValorParametro(
					Constantes.PROPERTIES_SECCION_BASE_DATOS, 
					Constantes.USUARIOBD);
			contraseniaBD = properties.obtenValorParametro(
					Constantes.PROPERTIES_SECCION_BASE_DATOS, 
					Constantes.CONTRASENIABD);
		} 
		catch (IllegalArgumentException e) {
			String mensajeError = "Ocurrió un problema al obtener propiedades de conexion: " + e.getMessage();
			UtilidadesCommons.escribirMensajeEnLog(mensajeError);
		}

		try {
			conexion = DriverManager.getConnection(cadenaConexionBD, usuarioBD, contraseniaBD);
			if(!conexion.isClosed()) {
				UtilidadesCommons.escribirMensajeEnLog("Conexion establecida con exito");
			} 
			else {
				UtilidadesCommons.escribirMensajeEnLog("No se pudo establecer la conexión: " + conexion.toString());
			}
		} 
		catch (SQLException e) {
			UtilidadesCommons.escribirMensajeEnLog("Error al intentar conectar: " + e.getMessage());
		} 
		finally {
			if (conexion != null) {
				UtilidadesBD.cerrarConexionBd(conexion, null);
			}
		}

		UtilidadesCommons.escribirMensajeEnLog("PRUEBA DE CONEXION A BD PARA TABLA DE PARAMETROS");
		try {
			cadenaConexionBD = properties.obtenValorParametro(
					Constantes.PROPERTIES_SECCION_BASE_DATOS, 
					Constantes.CONEXIONBD_PARAMETROS);
			usuarioBD = properties.obtenValorParametro(
					Constantes.PROPERTIES_SECCION_BASE_DATOS, 
					Constantes.USUARIOBD_PARAMETROS);
			contraseniaBD = properties.obtenValorParametro(
					Constantes.PROPERTIES_SECCION_BASE_DATOS, 
					Constantes.CONTRASENIABD_PARAMETROS);
		} 
		catch (IllegalArgumentException e) {
			String mensajeError = "Ocurrió un problema al obtener propiedades de conexion: " + e.getMessage();
			UtilidadesCommons.escribirMensajeEnLog(mensajeError);
		}

		try {
			conexion = DriverManager.getConnection(cadenaConexionBD, usuarioBD, contraseniaBD);
			if(!conexion.isClosed()) {
				UtilidadesCommons.escribirMensajeEnLog("Conexion establecida con exito");
			} 
			else {
				UtilidadesCommons.escribirMensajeEnLog("No se pudo establecer la conexión: " + conexion.toString());
			}
		} 
		catch (SQLException e) {
			UtilidadesCommons.escribirMensajeEnLog("Error al intentar conectar: " + e.getMessage());
		} 
		finally {
			if (conexion != null) {
				UtilidadesBD.cerrarConexionBd(conexion, null);
			}
		}
		
		UtilidadesCommons.escribirMensajeEnLog("PRUEBA DE CONEXION A TOPICOS");
		listarTopicosDisponibles();

		mensaje = "***** Fin del proceso *****";	
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		long tiempoFin = System.currentTimeMillis();
		long tiempoEjecucionMillis = tiempoFin - tiempoInicio;
		double tiempoEjecucionSegundos = tiempoEjecucionMillis / Constantes.MIL;
		UtilidadesCommons.escribirMensajeEnLog("Tiempo de ejecución: " + tiempoEjecucionSegundos + " segundos");
	}
	
	public static void listarTopicosDisponibles() {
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
			brokers = CargaSolicitudesPortaDao.realizarConsultaParametros("FQDN_BROKERS_KAFKA_PORTABILIDAD").get(0);
			clientId = CargaSolicitudesPortaDao.realizarConsultaParametros("CLIENT_ID_PORTABILIDAD").get(0);
			groupId = CargaSolicitudesPortaDao.realizarConsultaParametros("GROUP_ID_PORTABILIDAD").get(0);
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

        try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)) {
            Map<String, List<PartitionInfo>> topics = consumer.listTopics();
            UtilidadesCommons.escribirMensajeEnLog("Tópicos disponibles en el clúster:");
            for (String topic : topics.keySet()) {
            	UtilidadesCommons.escribirMensajeEnLog("- " + topic);
            }
            UtilidadesCommons.escribirMensajeEnLog("Iniciando consumo del topico: BAZ.CBS.CAPTACION.PF.OPFIN.PORTASOLICITUD");
            List<String> lista = CargaSolicitudesPortaCtrl.consumirMensaje(consumer, "BAZ.CBS.CAPTACION.PF.OPFIN.PORTASOLICITUD");
            if(lista.isEmpty()) {
            	UtilidadesCommons.escribirMensajeEnLog("No hay mensajes en el topico o no se tiene acceso");
            }
            else {
            	UtilidadesCommons.escribirMensajeEnLog("Numero de mensajes recividos: " + lista.size());
            }
        } catch (Exception e) {
        	UtilidadesCommons.escribirMensajeEnLog("Error al listar los tópicos: " + e.getMessage());
        }
    }

}
