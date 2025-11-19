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
public class CifradoPortabilidadCntrl {
	//
	UtilidadesUnificacionPortabilidad utilidadesUnificacionPortabilidad;
	//
	UtilidadesFileHelper utilidadesFileHelper;
	//
	private String prefijoPortabilidadNominaBaz = "portabilidad.nomina.baz";
	//
	private String carpetaSalida = "SALIDA";
	//
	private String errorCifrado = "Ocurrio un error al cifrar archivo: ";
	//
	private String notificacionesSc = "notificaciones.sistemas.centrales";
	
	/**
	 * 
	 */
	public CifradoPortabilidadCntrl() {
		utilidadesUnificacionPortabilidad = new UtilidadesUnificacionPortabilidad();
		utilidadesFileHelper = new UtilidadesFileHelper();
	}

	/**
	 * 
	 * @param tipoArchivo
	 */
	public void cifradoPortabilidadControl(String tipoArchivo) {
		//
		String mensaje = "Entrando a cifradoPortabilidadControl tipo de archivo " + tipoArchivo + "....";
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		String nombreArchivoOriginal = utilidadesUnificacionPortabilidad
				.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz, "archivo." + tipoArchivo + ".cifrar")
				.concat(utilidadesUnificacionPortabilidad.crearFechaArchivo("Finacle").substring(
						ConstantesCommons.NUMERO.CERO, ConstantesCommons.NUMERO.DOS) + "98");
		//
		String nombreArchivoNuevo = nombreArchivoOriginal;
		// Obtener nombre del archivo de llave privada
		String nombreArchivoLlavePublica = utilidadesUnificacionPortabilidad.obtenerNombreArchivoLlave()
					+ utilidadesUnificacionPortabilidad.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz,
							"archivo.llave.publica.finacle");
		// Agregar mensaje a log en consola
		mensaje = "Llave publica: " + nombreArchivoLlavePublica;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		if("solicitudCifrado".equals(tipoArchivo)) {
			//
			nombreArchivoNuevo = utilidadesUnificacionPortabilidad
					.obtenerPropiedadPortabilidadBaz(prefijoPortabilidadNominaBaz, "archivo." + tipoArchivo + ".decifrar")
					.concat(utilidadesUnificacionPortabilidad.crearFechaArchivo("Finacle"));
		} else {
			//
			nombreArchivoNuevo = nombreArchivoOriginal + ".D" + utilidadesUnificacionPortabilidad.crearFechaArchivo("cecoban");
		}
		//
		Response response = utilidadesFileHelper.renombrarArchivo(obtenerRuta(carpetaSalida), nombreArchivoOriginal,
				nombreArchivoNuevo);
		//
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO 
				&& !nombreArchivoLlavePublica.isEmpty()) {
			//
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			//
			StringBuilder nombreArchivoCifrar = new StringBuilder();
			// Obtener nombre del archivo de llave privada
			nombreArchivoCifrar.append(obtenerRuta(carpetaSalida)).append(File.separatorChar).append(nombreArchivoNuevo);
			// Agregar mensaje a log en consola
			mensaje = "Nombre archivo a cifrar: " + nombreArchivoCifrar;
			// Agregar mensaje a logs y consola
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Revisar si existe archivo con el mismo nombre
			response = utilidadesFileHelper.revisarArchivo(obtenerRuta(carpetaSalida) 
					+ File.separatorChar + nombreArchivoNuevo + ".enc");
			// verificar el codigo de respuesta
			if(response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
				// eliminar .enc
				utilidadesFileHelper.eliminarArchivo(obtenerRuta(carpetaSalida) 
					+ File.separatorChar + nombreArchivoNuevo + ".enc");
				// eliminar .sec
				utilidadesFileHelper.eliminarArchivo(obtenerRuta(carpetaSalida) 
					+ File.separatorChar + nombreArchivoNuevo + ".sec");
			}
			// Crear entidad de EncryptDecrypt
			EncryptDecrypt encryptDecrypt = new EncryptDecrypt();
			// Cifrar
			encryptDecrypt.procesoCifrado(nombreArchivoLlavePublica, nombreArchivoCifrar.toString(),
				obtenerRuta(carpetaSalida));
			// Revisar si el archivo nuevo se genero de manera correcta
			response = utilidadesFileHelper.revisarArchivo(obtenerRuta(carpetaSalida) 
					+ File.separatorChar + nombreArchivoNuevo + ".enc");
			// verificar codigo de opreacion de respuesta
			if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
				//
				UtilidadesCommons.escribirMensajeEnLog("Proceso de cifrado exitoso para el archivo: " + nombreArchivoOriginal 
						+ " nuevo archivo de salida: " + nombreArchivoNuevo);
				
				//
				String estatusArchivo = utilidadesUnificacionPortabilidad
				.obtenerPropiedadPortabilidadBaz(notificacionesSc, "eliminar.archivos");
				//
				UtilidadesCommons.escribirMensajeEnLog("Estatus eliminación de archivos: " + estatusArchivo);
				//
				if("1".equals(estatusArchivo)) {
					//
					utilidadesFileHelper.eliminarArchivo(obtenerRuta(carpetaSalida) + File.separator + nombreArchivoNuevo);
				} 
				else {
					//
					utilidadesFileHelper.renombrarArchivo(obtenerRuta(carpetaSalida), nombreArchivoNuevo,
							nombreArchivoNuevo + "_FA");
				}
				//
				UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
				//
				mensaje = "Proceso de cifrado exitoso para el archivo: " 
						+ nombreArchivoOriginal + " nuevo archivo de salida: " + nombreArchivoNuevo + ".enc";
				//
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				//
				correo.enviarCorreoDeNotificacion(tipoArchivo, mensaje);
			} 
			else {
				//
				UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
				//
				mensaje = errorCifrado + nombreArchivoOriginal;
				//
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
				//
				correo.enviarCorreoDeNotificacion(tipoArchivo, mensaje);
			}
			
		} 
		else {
			//
			UnificacionPortabilidadCntrl correo = new UnificacionPortabilidadCntrl();
			//
			mensaje = "El archivo " + nombreArchivoOriginal + " no existe para el job de cifrado, favor de validar.";
			//
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			//
			correo.enviarCorreoDeNotificacion(tipoArchivo, mensaje);
			//
		}
		// Agregar mensaje a log en consola
		mensaje = "Finalizando cifradoPortabilidadControl...";
		//
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}
	
	
	/**
	 * 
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
		.append(carpetaCompartidaReporteria)
		.append(File.separatorChar)
		.append(tipoCarpeta);
		//
		return StringUtils.replace(nombreArchivoDecifradoFinacle.toString(), "/", File.separator);
	}
	
	
	public String obtenerEstatus (String path) {
		return utilidadesUnificacionPortabilidad
				.obtenerPropiedadPortabilidadBaz(notificacionesSc, path);
		

	}

}
