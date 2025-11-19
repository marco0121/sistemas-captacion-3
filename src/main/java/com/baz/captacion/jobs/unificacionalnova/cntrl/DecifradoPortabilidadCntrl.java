/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.cntrl;

import java.io.File;

import org.apache.commons.lang3.StringUtils;

import com.bancoazteca.captacion.encryptdecrypt.files.utilidades.EncryptDecrypt;
import com.baz.captacion.jobs.commons.helper.UtilidadesFileHelper;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.unificacionalnova.utilidades.UtilidadesUnificacionPortabilidad;

/**
 * 
 */
public class DecifradoPortabilidadCntrl {
	//
	UtilidadesUnificacionPortabilidad utilidadesUnificacionPortabilidad;
	//
	UtilidadesFileHelper utilidadesFileHelper;
	//
	private String prefijoPortabilidadNominaBaz = "portabilidad.nomina.baz";
	//
	private String finacle = "Finacle";
	//
	private String carpetaSalida = "SALIDA";
	//
	private String archivoPunto = "archivo.";
	//
	private String msgRestaurar = "Restaurar archivo nuevo nombre ";
	//
	private String msgDecifrado = "Proceso de decifrado exitoso para el archivo: ";
	//
	private String msgArchivoSalida = " nuevo archivo de salida: ";
	//
	private String archivos = "Los archivos ";
	//
	private String notificacionesSc = "notificaciones.sistemas.centrales";

	/**
	 * 
	 */
	public DecifradoPortabilidadCntrl() {
		utilidadesUnificacionPortabilidad = new UtilidadesUnificacionPortabilidad();
		utilidadesFileHelper = new UtilidadesFileHelper();
	}

	/**
	 * 
	 * @param tipoArchivo
	 */
	public void decifradoPortabilidadControl(String tipoArchivo) {
		//
		String mensaje = "Entrando a decifradoPortabilidadControl...";
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		if ("solicitudDecifrado".equals(tipoArchivo)) {
			//
			decifradoSolicitud(tipoArchivo);
		} 
		else {
			//
			decifradoRespuesta(tipoArchivo);
		}
		// Agregar mensaje a log en consola
		mensaje = "Finalizando decifradoPortabilidadControl...";
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}

	/**
	 * 
	 * @param tipoArchivos
	 */
	private void decifradoSolicitud(String tipoArchivos) {
		//
		String mensaje = "Entrando a decifradoSolicitud...";
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		String nombreArchivoOriginal = utilidadesUnificacionPortabilidad
				.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz, archivoPunto + tipoArchivos + ".cifrar")
				.concat(utilidadesUnificacionPortabilidad.crearFechaArchivo(finacle)
						.substring(ConstantesCommons.NUMERO.CERO, ConstantesCommons.NUMERO.DOS) + "98");
		//
		StringBuilder nombreArchivoDecifrar = new StringBuilder();
		// Obtener nombre del archivo de llave privada
		nombreArchivoDecifrar.append(obtenerRuta(carpetaSalida)).append(File.separatorChar)
				.append(nombreArchivoOriginal.concat(".enc"));
		// Agregar mensaje a log en consola
		mensaje = "Nombre archivo a decifrar: " + nombreArchivoDecifrar;
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		Response response = utilidadesFileHelper.revisarArchivo(nombreArchivoDecifrar.toString());
		//
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			//
			decifradoArchivoSolicitud(nombreArchivoOriginal, nombreArchivoDecifrar, tipoArchivos);
			//
		} 
		else {
			//
			String nombreArchivoAlternativo = utilidadesUnificacionPortabilidad
					.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz, "archivo.solicitudCifrado.decifrar")
					.concat(utilidadesUnificacionPortabilidad.crearFechaArchivo(finacle)).concat("_FA");
			//
			StringBuilder nombreArchivoDecifrarAlternativo = new StringBuilder();
			// Obtener nombre del archivo de llave privada
			nombreArchivoDecifrarAlternativo.append(obtenerRuta(carpetaSalida)).append(File.separatorChar)
					.append(nombreArchivoAlternativo);
			// Agregar mensaje a log en consola
			mensaje = "Nombre archivo a restaurar: " + nombreArchivoDecifrarAlternativo;
			//
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			//
			response = utilidadesFileHelper.revisarArchivo(nombreArchivoDecifrarAlternativo.toString());
			//
			if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
				// Agregar mensaje a log en consola
				mensaje = msgRestaurar + nombreArchivoOriginal;
				//
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				// Agregar mensaje a log en consola
				mensaje = msgRestaurar + nombreArchivoOriginal;
				//
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				//
				utilidadesFileHelper.renombrarArchivo(obtenerRuta(carpetaSalida), nombreArchivoAlternativo,
						nombreArchivoOriginal);
				//
				String msjExitoso = msgDecifrado + nombreArchivoOriginal + ".enc"
						+ msgArchivoSalida + nombreArchivoOriginal;
				//
				UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
				//
				correo.enviarCorreoDeNotificacion(tipoArchivos, msjExitoso);
				//
				UtilidadesCommons.escribirMensajeEnLog(msjExitoso);
			} 
			else {
				//
				UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
				//
				correo.enviarCorreoDeNotificacion(tipoArchivos, archivos + nombreArchivoOriginal
						+ ".enc no existe para el job de decifrado, favor de validar.");
				//
				mensaje = archivos + nombreArchivoOriginal + ".enc y " + nombreArchivoAlternativo
						+ " no existe para el job de decifrado " + tipoArchivos + ", favor de validar.";
				//
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			}
		}
		// Agregar mensaje a log en consola
		mensaje = "Finalizando decifradoSolicitud...";
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}

	/**
	 * 
	 * @param nombreArchivoOriginal
	 * @param nombreArchivoDecifrar
	 * @param tipoArchivos
	 */
	private void decifradoArchivoSolicitud(String nombreArchivoOriginal, StringBuilder nombreArchivoDecifrar,
			String tipoArchivos) {
		// Obtener nombre del archivo de llave privada
		String nombreArchivoLlavePrivada = utilidadesUnificacionPortabilidad.obtenerNombreArchivoLlave()
				+ utilidadesUnificacionPortabilidad.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz,
						"archivo.llave.privada.finacle");
		//
		String msjError = "El archivo " + nombreArchivoOriginal + ".enc"
				+ " no existe para el proceso de decifrado, favor de validar.";

		// Agregar mensaje a log en consola
		String mensaje = "Llave privada: " + nombreArchivoLlavePrivada;
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		//
		Response response = utilidadesFileHelper
				.revisarArchivo(obtenerRuta(carpetaSalida) + File.separatorChar + nombreArchivoOriginal);
		//
		if(response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			//
			utilidadesFileHelper.eliminarArchivo(obtenerRuta(carpetaSalida) + File.separatorChar + nombreArchivoOriginal);
		}
		//
		EncryptDecrypt encryptDecrypt = new EncryptDecrypt();
		//
		encryptDecrypt.procesoDecifrado(nombreArchivoLlavePrivada, nombreArchivoDecifrar.toString(),
				obtenerRuta(carpetaSalida));
		//
		response = utilidadesFileHelper
				.revisarArchivo(obtenerRuta(carpetaSalida) + File.separatorChar + nombreArchivoOriginal);
		//
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			//
			String msjExitoso = msgDecifrado + nombreArchivoOriginal + ".enc"
					+ msgArchivoSalida + nombreArchivoOriginal;
			//
			UtilidadesCommons.escribirMensajeEnLog(msjExitoso);
			//
			UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
			//
			correo.enviarCorreoDeNotificacion(tipoArchivos, msjExitoso);
			//
			String estatusArchivo = utilidadesUnificacionPortabilidad.obtenerPropiedadPortabilidadBaz(notificacionesSc,
					"eliminar.archivos");
			//
			UtilidadesCommons.escribirMensajeEnLog("Estatus eliminación de archivos: " + estatusArchivo);
			//
			if ("1".equals(estatusArchivo)) {
				//
				utilidadesFileHelper.eliminarArchivo(
						obtenerRuta(carpetaSalida) + File.separator + nombreArchivoOriginal.concat(".enc"));
				//
				utilidadesFileHelper.eliminarArchivo(
						obtenerRuta(carpetaSalida) + File.separator + nombreArchivoOriginal.concat(".sec"));
			}
		} 
		else {
			//
			UtilidadesCommons.escribirMensajeEnLog(msjError);
			//
			UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
			//
			correo.enviarCorreoDeNotificacion(tipoArchivos, msjError);
			//
			UtilidadesCommons.escribirMensajeEnLog(msjError);
		}
	}

	/**
	 * 
	 * @param tipoArchivos
	 */
	private void decifradoRespuesta(String tipoArchivos) {
		//
		String mensaje = "Entrando a decifradoRespuesta...";
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		String nombreOriginal = utilidadesUnificacionPortabilidad
				.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz, archivoPunto + tipoArchivos + ".decifrar")
				.concat(utilidadesUnificacionPortabilidad.crearFechaArchivo(finacle));
		//
		StringBuilder nombreArchivoDecifrar = new StringBuilder();
		// Obtener nombre del archivo de llave privada
		nombreArchivoDecifrar.append(obtenerRuta(carpetaSalida)).append(File.separatorChar)
				.append(nombreOriginal.concat(".enc"));
		// Agregar mensaje a log en consola
		mensaje = "Nombre archivo a decifrar de tipo .enc y .sec: " + nombreArchivoDecifrar;
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		Response response = utilidadesFileHelper.revisarArchivo(nombreArchivoDecifrar.toString());
		//
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			//
			decifrarArchivoRespuesta(nombreArchivoDecifrar, nombreOriginal, tipoArchivos);
			//
		} 
		else {
			//			
			String nombreArchivoAlternativo = utilidadesUnificacionPortabilidad
					.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz, "archivo.respuestaCifrado.cifrar")
					.concat(utilidadesUnificacionPortabilidad.crearFechaArchivo(finacle).substring(
							ConstantesCommons.NUMERO.CERO, ConstantesCommons.NUMERO.DOS) + "98");
			//
			StringBuilder nombreArchivoDecifrarAlternativo = new StringBuilder();
			// Obtener nombre del archivo de llave privada
			nombreArchivoDecifrarAlternativo.append(obtenerRuta(carpetaSalida)).append(File.separatorChar)
					.append(nombreArchivoAlternativo);
			// Agregar mensaje a log en consola
			mensaje = "Nombre archivo a restaurar: " + nombreArchivoDecifrarAlternativo;
			//
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			//
			response = utilidadesFileHelper.revisarArchivo(nombreArchivoDecifrarAlternativo
					+ ".D" + utilidadesUnificacionPortabilidad.crearFechaArchivo("cecoban") + "_FA");
			//
			if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
				// Agregar mensaje a log en consola
				mensaje = "Restaurar archivo con el nombre: " + nombreArchivoAlternativo.concat(
						".D" + utilidadesUnificacionPortabilidad.crearFechaArchivo("cecoban") + "_FA");
				//
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				// Agregar mensaje a log en consola
				mensaje = msgRestaurar + nombreArchivoAlternativo;
				//
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				//
				utilidadesFileHelper.renombrarArchivo(obtenerRuta(carpetaSalida), nombreArchivoAlternativo +
						".D" + utilidadesUnificacionPortabilidad.crearFechaArchivo("cecoban") + "_FA",
						nombreArchivoAlternativo);
				//
				String msjExitoso = msgDecifrado + nombreOriginal + ".enc"
						+ msgArchivoSalida + nombreArchivoAlternativo;
				//
				UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
				//
				correo.enviarCorreoDeNotificacion(tipoArchivos, msjExitoso);
			} 
			else {
				//
				UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
				//
				correo.enviarCorreoDeNotificacion(tipoArchivos, archivos + nombreOriginal
						+ ".enc no existe para el job de decifrado, favor de validar.");
				//
				mensaje = archivos + nombreOriginal + ".enc y " + nombreArchivoAlternativo
						+ " no existe para el job de decifrado " + tipoArchivos + ", favor de validar.";
				//
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			}
		}
		// Agregar mensaje a log en consola
		mensaje = "Finalizando decifradoRespuesta...";
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}
	
	/**
	 * 
	 * @param nombreArchivoDecifrar
	 * @param nombreOriginal
	 * @param tipoArchivos
	 */
	private void decifrarArchivoRespuesta(StringBuilder nombreArchivoDecifrar, 
			String nombreOriginal, String tipoArchivos ) {
		//
		String msjError = "Ocurrio un problema al decifrar archivo: " + nombreOriginal + ".enc" + " favor de validar";
		// Obtener nombre del archivo de llave privada
		String nombreArchivoLlavePublica = utilidadesUnificacionPortabilidad.obtenerNombreArchivoLlave()
				+ utilidadesUnificacionPortabilidad.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz,
						"archivo.llave.privada.finacle");
		// Agregar mensaje a log en consola
		String mensaje = "Llave privada: " + nombreArchivoLlavePublica;
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		StringBuilder nombreArchivoDecifrado = new StringBuilder();
		// Obtener nombre del archivo de llave privada
		nombreArchivoDecifrado.append(obtenerRuta(carpetaSalida)).append(File.separatorChar).append(nombreOriginal);
		//
		EncryptDecrypt encryptDecrypt = new EncryptDecrypt();
		//
		encryptDecrypt.procesoDecifrado(nombreArchivoLlavePublica, nombreArchivoDecifrar.toString(),
				obtenerRuta(carpetaSalida));
		//
		Response response = utilidadesFileHelper.revisarArchivo(nombreArchivoDecifrado.toString());
		//
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			//
			String estatusArchivo = utilidadesUnificacionPortabilidad
					.obtenerPropiedadPortabilidadBaz(notificacionesSc, "eliminar.archivos");
			//
			UtilidadesCommons.escribirMensajeEnLog("Estatus eliminación de archivos: " + estatusArchivo);
			//
			if ("1".equals(estatusArchivo)) {
				//
				utilidadesFileHelper.eliminarArchivo(
						obtenerRuta(carpetaSalida) + File.separator + nombreOriginal.concat(".enc"));
				utilidadesFileHelper.eliminarArchivo(
						obtenerRuta(carpetaSalida) + File.separator + nombreOriginal.concat(".sec"));
			}

			//
			String nombreDecifrado = utilidadesUnificacionPortabilidad
					.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz,
							archivoPunto + tipoArchivos + ".cifrar")
					.concat(utilidadesUnificacionPortabilidad.crearFechaArchivo(finacle)
							.substring(ConstantesCommons.NUMERO.CERO, ConstantesCommons.NUMERO.DOS) + "98");
			//
			response = utilidadesFileHelper
					.revisarArchivo(obtenerRuta(carpetaSalida) + File.separatorChar + nombreDecifrado);
			//
			if(response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
				//
				utilidadesFileHelper.eliminarArchivo(obtenerRuta(carpetaSalida) + File.separatorChar + nombreDecifrado);
			}
			//
			utilidadesFileHelper.renombrarArchivo(obtenerRuta(carpetaSalida), nombreOriginal, nombreDecifrado);
			//
			response = utilidadesFileHelper
					.revisarArchivo(obtenerRuta(carpetaSalida) + File.separatorChar + nombreDecifrado);
			//
			if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
				//
				String msjExitoso = msgDecifrado + nombreOriginal + ".enc"
						+ msgArchivoSalida + nombreDecifrado;
				//
				UtilidadesCommons.escribirMensajeEnLog(msjExitoso);
				//
				UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
				//
				correo.enviarCorreoDeNotificacion(tipoArchivos, msjExitoso);
			} 
			else {
				//
				UtilidadesCommons.escribirMensajeEnLog(msjError);
				//
				UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
				//
				correo.enviarCorreoDeNotificacion(tipoArchivos, msjError);
			}
		} 
		else {
			//
			UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
			//
			correo.enviarCorreoDeNotificacion(tipoArchivos, msjError);
		}
	}

	/**
	 * 
	 * @param tipoCarpeta
	 * @return
	 */
	private String obtenerRuta(String tipoCarpeta) {
		//
		String carpetaCompartidaReporteria = utilidadesUnificacionPortabilidad
				.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz, "carpeta.entrada.reporteria.alnova");
		//
		StringBuilder nombreArchivoDecifradoFinacle = new StringBuilder();
		//
		nombreArchivoDecifradoFinacle.append(utilidadesUnificacionPortabilidad.crearNombreRutaAuxDescifradoFinacle())
				.append(carpetaCompartidaReporteria).append(File.separatorChar).append(tipoCarpeta);
		//
		return StringUtils.replace(nombreArchivoDecifradoFinacle.toString(), "/", File.separator);
	}

}
