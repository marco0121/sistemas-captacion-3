package com.baz.captacion.jobs.guardaditomigrante.cntrl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.cuentasnomina.helper.EnvioCorreoHelper;
import com.baz.captacion.jobs.cuentasnomina.helper.ProcesarArchivoHelper;
import com.baz.captacion.jobs.cuentasnomina.utilidades.ConstantesNomina;

/**
 * 
 * @author Javier Mendoza Leon
 *
 */
public final class AperturaAmigoMigranteCtrl {

	private AperturaAmigoMigranteCtrl() {
		//Constructor con fines de sonar,
	}
	
	/**
	 * Se busca el archivo con la fecha actual, si se encuentra  
	 * se manda por correo y si no, se notifica por correo que no se encontro. 
	 * @throws FileNotFoundException
	 */
	public static void procesarArchivo(int prueba) throws FileNotFoundException {
		// Variables para envio de correo 
		String mensaje = "";
		String mensajeEmail =  ""; 
		int tipoCorreo = ConstantesCommons.NUMERO.TRES;
		String estatusEnvio = "";
		// Formato de la fecha que aparece en el nombre del archivo
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyMMdd");
		// Obtener la fecha actual
		String fechaActual = LocalDate.now().minusDays(1).format(dateFormatter); 
		// Carga del archivo de properties
		Propiedades properties = new Propiedades();
		String carpetaArchivo = properties.obtenValorParametro(ConstantesNomina.SECCION_PROYECTO_AMIGOMIG,
				ConstantesNomina.RUTA_CARPETA_AM);
		carpetaArchivo = carpetaArchivo.replace("/", File.separator);
		// Generar el nombre del archivo con la fecha actual
		String nombreArchivo = properties.obtenValorParametro(ConstantesNomina.SECCION_PROYECTO_AMIGOMIG,
				ConstantesNomina.NOMBRE_ARCHIVO_AM) + fechaActual + ".rar";
		// Path absoluto del archivo a buscar
		String rutaAbsolutaArchivo = System.getProperty(ConstantesCommons.DIR_CONFIG_BASE) + carpetaArchivo
				+ nombreArchivo;
		// Validar si el archivo existe
		if (ProcesarArchivoHelper.existeArchivo(rutaAbsolutaArchivo)) {
			mensaje = "Archivo encontado: " + nombreArchivo;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Envio de correo con archivo adjunto.
			mensajeEmail = properties.obtenValorParametro(ConstantesNomina.SECCION_EMAIL_AM, 
					ConstantesNomina.BODY_AM_ARCHIVO_ENCONTRADO) + ": " + LocalDate.now().minusDays(1) + "."; 			
			estatusEnvio = "email.status.encontrado";
			InputStream archivoAdjunto = new FileInputStream(new File(rutaAbsolutaArchivo)); 
			// Aquí llama al método enviarCorreo pasando el archivo adjunto
			Map<String, String> metadatosArchivoAdjunto = new HashMap<>();
			metadatosArchivoAdjunto.put("tipoDeMime", "application/x-rar-compressed");
			metadatosArchivoAdjunto.put("nombreArchivoAdjunto", nombreArchivo);
			EnvioCorreoHelper.enviarCorreo(mensajeEmail, tipoCorreo, estatusEnvio, archivoAdjunto,
					metadatosArchivoAdjunto, prueba); 
		} 
		
		else {
			//Si el archivo no se encuentra, envia correo de aviso.
			mensaje = "Archivo a procesar: " + nombreArchivo + " no encontrado. ";
			UtilidadesCommons.escribirMensajeEnLog(mensaje); 
			mensajeEmail = properties.obtenValorParametro(ConstantesNomina.SECCION_EMAIL_AM,
					ConstantesNomina.BODY_AM_ARCHIVO_NO_ENCONTRADO) + ": " + LocalDate.now().minusDays(1) + ".";
			estatusEnvio = "email.status.noencontrado";   
			EnvioCorreoHelper.enviarCorreo(mensajeEmail, tipoCorreo, estatusEnvio, null, null, prueba);			
		}
	} 
}
