package com.baz.captacion.jobs.commons.utilidades;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.bancoazteca.captacion.log.cntrl.LogueoConsola;
import com.bancoazteca.captacion.log.cntrl.LogueoDetalle;
import com.baz.adn.configuracion.Propiedades;

/**
 * @author Marco Antonio Lara de la Cruz
 * @version 0.0.1
 *
 */
public class UtilidadesCommons {
	
	/**
	 * Constructor por defecto sin parametros
	 */
	UtilidadesCommons() {
		// Constructor por defecto sin parametros
	}
	
	/**
	 * Convierte el objeto a una cadena
	 * 
	 * @param e Excepcion generada
	 * @return Devuelve la cadena del objeto
	 */
	public static String getMessageException(Exception e) {
		
		// Se valida si la excepcion es null
		if (e != null) {
			return e.toString();
		} 
		else {
			// Si la excepcion es null regresa un mensaje por defecto
			return "La excepcion es null";
		}
	}
	
	/**
	 * Metodo que elimina un archivo temporal
	 * 
	 * @param pathFile Ruta absoluta del archivo
	 */
	public static void eliminarArchivo(String pathFile) {
		String mensaje = "Eliminando archivo temporal " + pathFile;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
		try {
			FileSystem fileSys = FileSystems.getDefault();
			Path path = fileSys.getPath(pathFile);
			
			if(Files.exists(path)) {
				// Si existe el archivo entonces se procede a eliminarlo
				Files.delete(path);
				
				mensaje = "Archivo temporal ha sido eliminado.";
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			}
		} 
		catch (IOException ioex) {
			// Se escribe en el log el error generado
			String msgExcepcion = getMessageException(ioex);
			mensaje = "No fue posible eliminar el archivo temporal " + msgExcepcion;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}
	}
	
	/**
	 * Metodo que en base a una propiedad obtiene los datos del archivo
	 * de properties y genera un map con dicha información.
	 * 
	 * @seccion Seccion en el properties
	 * @param propFrom Propiedad reversocaja.mail.from
	 * @param propSubject Propiedad reversocaja.mail.subject
	 * @param propNombreArchivoAdjunto Propiedad nombre del archivo adjunto
	 * @param propDestinatarios Propiedad que contiene los destinatarios
	 * @nombreArchivoProperties Nombre del archivo de properties
	 * 
	 * @return Devuelve un map con los datos encontrados en el properties
	 */
	public static Map<String, Object> obtenerParametrosCorreo(
			String seccion, String propFrom, 
			String propSubject, String propNombreArchivoAdjunto, 
			String propDestinatarios) {
		
		// Cargar el archivo de properties
		Propiedades propiedades = new Propiedades();
		/* Mapa en donde se almacenaran los principales valores 
		 * para el envio del correo
		 */
		Map<String, Object> parametrosCorreo = new HashMap<>();
		
		/* Inicializar las principales variables para 
		 * el envio del correo
		 */
		String from = ConstantesCommons.CARACTERES.VACIO;
		String subject = ConstantesCommons.CARACTERES.VACIO;
		String nombreArchivoAdjunto = ConstantesCommons.CARACTERES.VACIO;
		String destinatarios = ConstantesCommons.CARACTERES.VACIO;
		
		// Obtener el from
		try {
			from = propiedades.obtenValorParametro(seccion, propFrom);
			// Obtener el subject
			if(!propSubject.isEmpty()) {
				subject = propiedades.obtenValorParametro(seccion, propSubject);
			}
			// Obtener el nombre del archivo adjunto
			if(!propNombreArchivoAdjunto.isEmpty()) {
				nombreArchivoAdjunto = propiedades.obtenValorParametro(
						seccion, propNombreArchivoAdjunto);
			}
			// Obtener los destinatarios
			if(!propDestinatarios.isEmpty()) {
				destinatarios = propiedades.obtenValorParametro(
						seccion, propDestinatarios);
			}
		}
		catch (IllegalArgumentException e) {
			// Se escribe en el log el error generado
			String msgExcepcion = getMessageException(e);
			String mensaje = "Ocurrio un error al obtener las propiedades " 
			+ msgExcepcion;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}
		
		// Se almacena en el map las principales variables de envio de correo
		parametrosCorreo.put(ConstantesCommons.KEY_FROM, from);
		parametrosCorreo.put(ConstantesCommons.KEY_SUBJECT, subject);
		parametrosCorreo.put(ConstantesCommons.KEY_NOM_ARCHIVO_ADJUNTO, nombreArchivoAdjunto);
		parametrosCorreo.put(ConstantesCommons.KEY_DESTINATARIOS, destinatarios);
		
		return parametrosCorreo;
	}
	
	/**
	 * 
	 * @param userDir
	 * @return
	 */
	public static String obtenerUserDir(String userDir) {
		String userDirAux = userDir;
		// Validar ruta en que se esta ejecutando el jar
		if ("/home/rcbatch".equals(userDir)) {
			userDirAux = userDir + File.separator + "scripts";
			
		}
		
		return userDirAux;
	}
	
	/**
	 * Metodo que valida el objeto de datosSalida
	 * @param datosSalida Objeto con los
	 * datos de salida
	 * @return Devuelve el objeto con los datos
	 * de salida
	 */
	public static Object validarDatosSalida(Object datosSalida) {
		
		// Se valida si es nul
		if (datosSalida != null) {
			return datosSalida;
		}
		else {
			// Se devuelve un array list
			datosSalida = new ArrayList<>();
		}
		// Se regresa el objeto
		return datosSalida;
	}
	
	/**
	 * Metodo que escribe en el log el mensaje
	 * que se pasa como parametro
	 * 
	 * @param mensaje Mensaje a escribir
	 */
	public static void escribirMensajeEnLog(String mensaje) {
		
		LogueoDetalle.logInfo(mensaje);
		LogueoConsola.logInfo(mensaje);
	}
	
}
