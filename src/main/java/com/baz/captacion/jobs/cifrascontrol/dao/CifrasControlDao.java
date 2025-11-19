/**
 * 
 */
package com.baz.captacion.jobs.cifrascontrol.dao;

import java.util.ArrayList;
import java.util.List;

import com.bancoazteca.captacion.basedatos.datos.DAOOracle;
import com.bancoazteca.captacion.log.cntrl.LogueoDetalle;
import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.cifrascontrol.entity.CifrasControlEntity;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.reversocaja.dao.ReporteReversosDao;

/**
 * @author Alexis Alan Martinez Crespo
 *
 */
public class CifrasControlDao {
	
	/**
	 * Constructor vacio
	 */
	CifrasControlDao() {
		// metodo con fines de sonar
	}
	
	/**
	 * 
	 * @param claveSp
	 * @return
	 */
	public static Response consultarReporteMensual(String claveSp) {
		// Agregar mensaje a log
		String mensaje = "Entrando a consultarReporteMensual...";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Objeto para armar el response del SP
		Response response = new Response();
		// Carga del archivo de properties
		Propiedades properties = new Propiedades();
		// Conexion DAOOracle
		DAOOracle db = null;
		// try-catch de validación
		try {
			// Obtener la definicion del SP
			db = new DAOOracle("003", properties.obtenBaseDatos(claveSp));
			mensaje = "Definicion de SP a ejecutar: " + db.getSentencia();
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Mapear parametros de salida
			db.agregaParametroSalidaEntero(ConstantesCommons.NUMERO.UNO); // PA_CODIGOOPERACION
			db.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.DOS); // PA_MENSAJE
			db.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.TRES); // PA_DETALLEMENSAJE
			db.agregaCursor(ConstantesCommons.NUMERO.CUATRO); // SYS_REFCURSOR
			// Ejecutar sp
			db.ejecutaStoredProcedure(true);
			// Crear response para el return
			crearResponseBd(response, db);
		} 
		catch (Exception e) {
			String msgExcepcion = UtilidadesCommons.getMessageException(e);
			mensaje = "Ocurrió un error al consultar los folios de " + "cifras de control. " + msgExcepcion;
			// Escribir en el log el error que se genero
			LogueoDetalle.logExcepcion(mensaje, "consultarReporteMensual", ReporteReversosDao.class, e);
			// Crear el response con el error generado
			response = new Response(ConstantesCommons.NUMERO.CERO, ConstantesCommons.TIPO_MENSAJE_ERROR, mensaje,
					mensaje, null);
			// Devolve el reponse
			return response;
		}
		//Mensaje de response generado
		mensaje = "Response creado con la respuesta de SP: " + response.toString();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO && db.resultados.tieneDatos()) {
			// Crear lista para setear valores de sp
			List<CifrasControlEntity> listaReporteMenusal = new ArrayList<>();
			// Recorrer los resultados devueltos por el SP
			while (db.resultados.siguiente()) {
				// Tipo de objecto que vendra enla lista
				CifrasControlEntity cifrasControl = new CifrasControlEntity();
				// Obtenr valores de sp a entidad
				cifrasControl.setIdMesa(Integer.parseInt(db.resultados.obtenValor("MESA")));
				cifrasControl.setTipoFolio(db.resultados.obtenValor("FCTIPOFOLIO"));
				cifrasControl.setConteo(Integer.parseInt(db.resultados.obtenValor("CONTEO")));
				cifrasControl.setFecha(db.resultados.obtenValor("FECHA"));
				// Agregar fila de datos a la lista
				listaReporteMenusal.add(cifrasControl);
				// Fin while
			}
			//
			response.setDatosSalida(listaReporteMenusal);
			//Mensaje de response generado
			mensaje = "Informacion agregada a response en datos salida";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}
		return response;
	}

	/**
	 * Metodo que genera el response con el resultado del SP
	 * 
	 * @param response Objeto Response
	 * @param db       Variable que almacena el resultado de ejecutar el SP
	 * @param claveSp  Clave del SP
	 */
	private static void crearResponseBd(Response response, DAOOracle db) {
		//Mensaje de response generado
		String mensaje = "Entrando a crearResponseBd...";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Crear response con el resultado del SP
		// Setear codigo de operacion
		response.setCodigoOperacion(db.obtenParametroSalidaEntero(ConstantesCommons.NUMERO.UNO));
		// Setear mensaje
		response.setMensaje(db.obtenParametroSalidaCadena(ConstantesCommons.NUMERO.DOS));
		// Setear detalle de mensaje
		response.setDetalleMensaje(db.obtenParametroSalidaCadena(ConstantesCommons.NUMERO.TRES));
	}

}
