/**
 * 
 */
package com.baz.captacion.jobs.pruebas;

import java.util.ArrayList;
import java.util.List;

import com.bancoazteca.captacion.log.cntrl.LogueoConsola;
import com.bancoazteca.captacion.log.cntrl.LogueoDetalle;
import com.baz.captacion.jobs.cifrascontrol.cntrl.CifrasControlCntrl;
import com.baz.captacion.jobs.cifrascontrol.dao.CifrasControlDao;
import com.baz.captacion.jobs.cifrascontrol.entity.CifrasControlEntity;
import com.baz.captacion.jobs.cifrascontrol.utilidades.ConstantesCifrasControl;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;

/**
 * @author Alexis Alan Martinez Crespo
 *
 */
public class MainValidacionCifrasControl {

	/**
	 * Metodo de prueba para genererar el consumo de SP y envio de correo
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		// Directorio
		String userDir = System.getProperty("user.dir");
		String mensajeDirOriginal = "***** Directorio actual del usuario: " + userDir;
		// Validar ruta en que se esta ejecutando el jar
		userDir = UtilidadesCommons.obtenerUserDir(userDir);
		// Setear en jboss.server.base.dir el directorio base de ejecucion
		System.setProperty(ConstantesCommons.DIR_CONFIG_BASE, userDir);
		// log add
		LogueoDetalle.logInfo(mensajeDirOriginal);
		LogueoConsola.logInfo(mensajeDirOriginal);
		// log add
		String mensaje = "***** Directorio de usuario modificado a: *****" + userDir;
		LogueoDetalle.logInfo(mensaje);
		LogueoConsola.logInfo(mensaje);
		// log add
		mensaje = "********* Iniciando reporte mensual Cifras Control *********";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// create response
		Response response = CifrasControlDao.consultarReporteMensual(ConstantesCifrasControl.CLAVESSP.SP_00004);
		// setear response
		int codigoOp = response.getCodigoOperacion();
		String mensajeAux = response.getMensaje();
		String detalleMensaje = response.getDetalleMensaje();
		// String aadd log
		String mensajeLog = "CODIGO OPERACION: " + codigoOp + ", MENSAJE: " + mensajeAux + ", DETALLE MENSAJE: "
				+ detalleMensaje;
		// add log
		mensaje = "**** Respuesta de SP Cifras Control Mensual *****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		UtilidadesCommons.escribirMensajeEnLog(mensajeLog);
		// add log
		mensaje = "**** Inicia test de envio de correo con reporte mensual Cifras Control *****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Crear lista para los datos de salida
		List<CifrasControlEntity> datosSalida = new ArrayList<>();
		// si no existe datos de salida crear array para pruebas
		if (response.getCodigoOperacion() != ConstantesCifrasControl.UNO) {
			// agregar datos a la entidad para el reporte mesual
			CifrasControlEntity entityCifrasControl = new CifrasControlEntity();
			entityCifrasControl.setIdMesa(1);
			entityCifrasControl.setTipoFolio("CREDITO_CU");
			entityCifrasControl.setConteo(ConstantesCifrasControl.QUINCE);
			entityCifrasControl.setFecha("10/2023");
			datosSalida.add(entityCifrasControl);
			// Se modifica el detalle de msnaje para el nombre de reporte
			response.setDetalleMensaje("prueba");
			//
			mensaje = "**** Informacion generica de response agregada al excel*****";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		} 
		else {
			// Crear variable datos de salida
			datosSalida = (List<CifrasControlEntity>) response.getDatosSalida();
			//
			mensaje = "**** Informacion del SP en response agregada al excel *****";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}

		// se crea el excel y se envia el correo
		String propiedadDestinatarios = "reporte.destinatarios.test";
		//
		CifrasControlCntrl.crearExcel(datosSalida, response, propiedadDestinatarios);
		mensaje = "**** Se termina test de envio de correo con reporte mensual Cifras Control *****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}

}
