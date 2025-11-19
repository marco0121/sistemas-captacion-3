/**
 * 
 */
package com.baz.captacion.jobs.commons.helper;

import java.io.BufferedReader;
import java.io.BufferedWriter; 
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;

import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;

/**
 * @author mlara
 *
 */
public class UtilidadesFileHelper { 

	private static final String ANSI = "windows-1252";
	/**
	 * Constructor por defecto sin parametros
	 */
	public UtilidadesFileHelper() {
		// Constructor por defecto sin parametros
	}

	/**
	 * Metodo para cargar en BufferedReader un archivo
	 * 
	 * @param nombreArchivo
	 * @return
	 */
	public BufferedReader leerArchivo(String nombreArchivo) {

		// Escribir mensaje en el log
		String mensajeInicio = "Leyendo archivo: " + nombreArchivo;
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);

		// Inicializar instancia de BufferedReader
		BufferedReader bufferedReader = null;

		try {
			// Crear instancia de BufferedReader
			bufferedReader = new BufferedReader(
					new InputStreamReader(new FileInputStream(nombreArchivo), ANSI));
		} 
		catch (IOException ioex) {
			// Mensaje de la excepcion
			String msgException = UtilidadesCommons.getMessageException(ioex);
			// Mensaje a escribir en el log
			String mensaje = "Ocurrio un problema al cargar el archivo en un BufferedReader, " + nombreArchivo + ", "
					+ msgException;
			// Escribir mensaje en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}

		// Devolver instancia de BufferedReader
		return bufferedReader;
	}

	/**
	 * Metodo para cerrar BufferedWriter
	 * 
	 * @param bufferedWriter
	 */
	public void cerrarOutputStreamWriter(OutputStreamWriter outputStreamWriter) {

		// Escribir mensaje en el log
		String mensajeInicio = "Cerrando buffered writer";
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);

		if (outputStreamWriter != null) {
			try {
				// Cerrar BufferedReader
				outputStreamWriter.close();
			} 
			catch (IOException e) {
				// Mensaje de la excepcion
				String msgException = UtilidadesCommons.getMessageException(e);
				// Mensaje a escribir en el log
				String mensaje = "Ocurrio un problema al cerrar el OutputStreamWriter, " + msgException;
				// Escribir mensaje en el log
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			}
		}
	}
	
	/**
	 * Metodo para cerrar BufferedReader
	 * 
	 * @param bufferedReader
	 */
	public void cerrarBufferedReader(BufferedReader bufferedReader) {

		// Escribir mensaje en el log
		String mensajeInicio = "Cerrando buffered reader";
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);

		if (bufferedReader != null) {
			try {
				// Cerrar BufferedReader
				bufferedReader.close();
			} 
			catch (IOException e) {
				// Mensaje de la excepcion
				String msgException = UtilidadesCommons.getMessageException(e);
				// Mensaje a escribir en el log
				String mensaje = "Ocurrio un problema al cerrar el BufferedReader, " + msgException;
				// Escribir mensaje en el log
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			}
		}
	}

	/**
	 * Metodo para cerrar BufferedWriter
	 * 
	 * @param bufferedWriter
	 */
	public void cerrarBufferedWriter(BufferedWriter bufferedWriter) {

		// Escribir mensaje en el log
		String mensajeInicio = "Cerrando buffered writer";
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);

		if (bufferedWriter != null) {
			try {
				// Cerrar BufferedReader
				bufferedWriter.close();
			} 
			catch (IOException e) {
				// Mensaje de la excepcion
				String msgException = UtilidadesCommons.getMessageException(e);
				// Mensaje a escribir en el log
				String mensaje = "Ocurrio un problema al cerrar el BufferedWriter, " + msgException;
				// Escribir mensaje en el log
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			}
		}
	}

	/**
	 * Metodo que obtiene el numero de lineas que tiene el archivo cargado.
	 * 
	 * @param nombreArchivo
	 * @return
	 */
	public Long obtenerNumeroDeLineas(String nombreArchivo) {
		// Escribir mensaje en el log
		String mensajeInicio = "Contabilizando lineas del archivo: " + nombreArchivo;
		UtilidadesCommons.escribirMensajeEnLog(mensajeInicio);

		// Inicializar el número de lineas del archivo en 0
		Long numeroDeLineas = 0L;
		try (BufferedReader bufferedReader = new BufferedReader(
				new InputStreamReader(new FileInputStream(nombreArchivo), ANSI))) {
			// Numero de lineas del archivo
			numeroDeLineas = bufferedReader.lines().count();
		} 
		catch (IOException e) {
			// Mensaje de la excepcion
			String msgException = UtilidadesCommons.getMessageException(e);
			// Mensaje a escribir en el log
			String mensaje = "Ocurrio un problema al obtener el numero de lineas del archivo " + nombreArchivo + ", "
					+ msgException;
			// Escribir mensaje en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}

		// Devolver numero de lineas
		return numeroDeLineas;
	}

	/**
	 * Metodo para cargar en BufferedReader un archivo
	 * 
	 * @param nombreArchivo
	 * @return
	 */
	public OutputStreamWriter crearOutputStreamWriterFalse(String nombreArchivo) {

		// El archivo ya se encuentra creado, aqui se crea el buffer writer
		String mensaje = "Creando buffered writer para el archivo: " + nombreArchivo;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		// Instancia de BufferedWriter
		OutputStreamWriter outputStreamWriter = null;
		// Instancia de File para el archivo
		File file = new File(nombreArchivo);
		// flag true, indica adjuntar información al archivo.
		try {
			outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file, true), ANSI);
			
		} 
		catch (IOException e) {
			// Mensaje de la excepcion
			String msgException = UtilidadesCommons.getMessageException(e);
			// Mensaje a escribir en el log
			mensaje = "Ocurrio un problema al crear el OutputStreamWriter, " + msgException;
			// Escribir mensaje en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}

		return outputStreamWriter;
	}

	/**
	 * 
	 * @param nombreArchivo
	 * @return
	 */
	public OutputStreamWriter crearOutputStreamWriterTrue(String nombreArchivo) {

		// El archivo ya se encuentra creado, aqui se crea el buffer writer
		String mensaje = "Creando OutputStreamWriter para el archivo: " + nombreArchivo;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		// Instancia de BufferedWriter
		OutputStreamWriter outputStreamWriter = null;
		// Instancia de File para el archivo
		File file = new File(nombreArchivo);

		// Se crea el archivo cuando el flag llega en true
		try {
			if (file.createNewFile()) {
				mensaje = "Archivo " + nombreArchivo + " creado correctamente";
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			} 
			else {
				mensaje = "No fue posible crear el archivo " + nombreArchivo;
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				return outputStreamWriter;
			}
		} 
		catch (IOException e) {
			// Mensaje de la excepcion
			String msgException = UtilidadesCommons.getMessageException(e);
			// Mensaje a escribir en el log
			mensaje = "Ocurrio un problema al crear el archivo " + nombreArchivo + ", " + msgException;
			// Escribir mensaje en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			return outputStreamWriter;
		}
		// flag true, indica adjuntar información al archivo.
		try {
			outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file, true), ANSI);
			
		} 
		catch (IOException e) {
			// Mensaje de la excepcion
			String msgException = UtilidadesCommons.getMessageException(e);
			// Mensaje a escribir en el log
			mensaje = "Ocurrio un problema al crear el OutputStreamWriter, " + msgException;
			// Escribir mensaje en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}

		return outputStreamWriter;
	}

	/**
	 * Metodo para eliminar un archivo en base a la ruta absoluta que se pasa como
	 * parametro.
	 * 
	 * @param pathFile
	 */
	public void eliminarArchivo(String pathFile) {

		String mensaje = "Eliminando archivo: " + pathFile;
		// Escribir mensaje en el log
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		try {
			// Instancia de FileSystem
			FileSystem fileSys = FileSystems.getDefault();
			// Se crea el Path
			Path path = fileSys.getPath(pathFile);
			// Se valida si existe archivo para poder eliminarlo
			if (Files.exists(path)) {
				// Se elimina archivo
				Files.delete(path);

				mensaje = "Archivo eliminado correctamente.";
				// Escribir mensaje en el log
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			} 
			else {
				mensaje = "Archivo a eliminar no existe.";
				// Escribir mensaje en el log
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			}
		} 
		catch (IOException ioex) {
			// Mensaje de la excepcion
			String msgException = UtilidadesCommons.getMessageException(ioex);
			// Mensaje a escribir en el log
			mensaje = "Ocurrio un problema al eliminar el archivo, " + msgException;
			// Escribir mensaje en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}
	}

	/**
	 * Metodo para validar la existencia de un archivo en la ruta especifica que se
	 * pasa como parametro.
	 * 
	 * @param pathFile Path absoluto del archivo
	 * @return
	 */
	public String buscarArchivo(String pathFile) {

		// Escribir mensaje en el log
		UtilidadesCommons.escribirMensajeEnLog("Buscando archivo: " + pathFile);
		// Mensaje de EXITO
		String mensaje = "ARCHIVO_ENCONTRADO";
		// Instancia de FileSystem
		FileSystem fileSys = FileSystems.getDefault();
		// Se crea el Path
		Path path = fileSys.getPath(pathFile);
		// Se valida si existe el archivo
		if (!Files.exists(path)) {
			// Mensaje cuando no existe el archivo
			mensaje = "Archivo no encontrado: " + pathFile;
		}
		return mensaje;
	}
	
	public Response renombrarArchivo(String pathRelative, String nameFile, String renameFile) {
		//
		Response response = new Response();
		//
		String pathFile = pathRelative + File.separator + nameFile;
		//
		String newPathFile = pathRelative + File.separator + renameFile;
		//
		String mensaje = "Renombrando archivo: " + pathFile+ "\n nuevo nombre: " + newPathFile;
		// Escribir mensaje en el log
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		try {
			// Instancia de FileSystem
			FileSystem fileSys = FileSystems.getDefault();
			// Se crea el Path
			Path path = fileSys.getPath(pathFile);
			// Se valida si existe archivo para poder eliminarlo
			if (Files.exists(path)) {
				//
				Path newPath = fileSys.getPath(newPathFile);
				//
				Files.move(path, newPath);
				//
				mensaje = "Archivo renombrado correctamente.";
				// Escribir mensaje en el log
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				//
				response = createResponse(ConstantesCommons.NUMERO.UNO, mensaje);
				//
				return response;
			} 
			else {
				mensaje = "Archivo a renombrar no existe.";
				// Escribir mensaje en el log
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				//
				response = createResponse(ConstantesCommons.NUMERO.CERO, mensaje);
				//
				return response;
			}
		} 
		catch (IOException ioex) {
			// Mensaje de la excepcion
			String msgException = UtilidadesCommons.getMessageException(ioex);
			// Mensaje a escribir en el log
			mensaje = "Ocurrio un problema al renombrar el archivo, " + msgException;
			// Escribir mensaje en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			//
			response = createResponse(ConstantesCommons.NUMERO.CERO, mensaje);
			//
			return response;
		}
	}
	
	/**
	 * 
	 * @param pathFile
	 * @return
	 */
	public Response revisarArchivo(String pathFile) {
		//
		String mensaje = "Revisando si existe archivo: " + pathFile;
		// Escribir mensaje en el log
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Instancia de FileSystem
		FileSystem fileSys = FileSystems.getDefault();
		// Se crea el Path
		Path path = fileSys.getPath(pathFile);
		// Se valida si existe archivo para poder eliminarlo
		if (Files.exists(path)) {
			//
			mensaje = "Archivo existente.";
			// Escribir mensaje en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			//
			return createResponse(ConstantesCommons.NUMERO.UNO, mensaje);
		} 
		else {
			mensaje = "Archivo no existe.";
			// Escribir mensaje en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			//
			return createResponse(ConstantesCommons.NUMERO.CERO, mensaje);
			
		}
	}
	
	/**
	 * 
	 * @param codigo
	 * @param mensaje
	 * @return
	 */
	private static Response createResponse(int codigo, String mensaje) {
		//
		Response response = new Response();
		//
		response.setCodigoOperacion(codigo);
		//
		response.setMensaje(mensaje);
		//
		return response;
	}
	
}
