/**
 * 
 */
package com.baz.captacion.jobs.reversocaja.cntrl;

import java.util.List;

import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.reversocaja.dao.ReporteReversosDao;
import com.baz.captacion.jobs.reversocaja.helper.ReporteReversosHelper;

/**
 * Clase que contiene la logica para llamar
 * a cada uno de los metodos necesarios para 
 * poder generar el reporte de reversos de caja
 * 
 * @author Marco Antonio Lara de la Cruz
 * @version 0.0.1
 *
 */
public final class ReporteReversosCntrl {

	/**
	 * Constructor por defecto sin parametros
	 */
	private ReporteReversosCntrl() {
		// Constructor por defecto sin parametros
	}

	/**
	 * Metodo que llama a los metodos:
	 ** Consulta de información en la BD
	 ** Creacion de la ruta absoluta del archivo csv temporal
	 ** Escritura de datos en el archivo csv
	 ** Envio de correo con y sin archivo adjunto
	 * 
	 * @param tipoReporte Tipo de reporte dinamico
	 * @param claveSp Clave dinamico del SP
	 */
	public static void consultarReporteReversos(
			String tipoReporte, String claveSp) {
		// Solo se requiere la clave del SP - Reporte diario
		String extensionReporte = ".csv";
		String[] arrPeriodicidad = tipoReporte.trim().split("\\.");
		String periodicidad = arrPeriodicidad[ConstantesCommons.NUMERO.UNO];

		// Consultar por dia los folios de reverso autorizados por el regional
		Response response = ReporteReversosDao.consultarFoliosReversoCaja(claveSp);
		String mensaje = "Regresando a ReporteReversosCntrl...";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);

		String mes = response.getDetalleMensaje();
		// Generar el reporte con la lista de folios consultados
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {

			// Obtener la lista de folios de reverso de caja
			List<String[]> listaFoliosReverso = 
					(List<String[]>) response.getDatosSalida();
			
			mensaje = "Creando ruta absoluta del archivo temporal.";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Crear la ruta absoluta del archivo CSV temporal
			String rutaAbsolutaReporteCsvTmp = 
					ReporteReversosHelper.crearRutaAbsolutaReporte(tipoReporte,
					extensionReporte);

			mensaje = "Iniciando escritura de datos en archivo csv.";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Escritura de datos en archivo CSV
			response = ReporteReversosHelper.escribirDatosEnArchivoCsv(
					rutaAbsolutaReporteCsvTmp, listaFoliosReverso);
			mensaje = "Finalizando escritura de datos en archivo csv.";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);

			if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
				// Enviar correo con el archivo adjunto
				ReporteReversosHelper.enviarCorreo(
						rutaAbsolutaReporteCsvTmp, periodicidad, 
						ConstantesCommons.BOOLEANOS.FALSE, mes);
				
				// Se elimina el archivo csv temporal
				UtilidadesCommons.eliminarArchivo(rutaAbsolutaReporteCsvTmp);
			}
		} 
		else {
			/*
			 * Si el codigo de operacion es 2 entonces se envia un correo
			 * Sin archivo adjunto, unicamente indicando que no hay folios
			 * de reverso de caja en el dia o mes en el que se esta ejecutando
			 * el proceso.
			 */
			if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.DOS) {
				ReporteReversosHelper.enviarCorreo(
						ConstantesCommons.CARACTERES.VACIO, periodicidad, 
						ConstantesCommons.BOOLEANOS.TRUE, mes);
			}
		}

	}

}
