/**
 * 
 */
package com.baz.captacion.jobs.reversocaja.dao;

import java.util.ArrayList;
import java.util.List;

import com.bancoazteca.captacion.basedatos.datos.DAOOracle;
import com.bancoazteca.captacion.log.cntrl.LogueoDetalle;
import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.reversocaja.utilidades.ConstantesReversos;

/**
 * Clase DAO que contiene el metodo para realizar la
 * consulta de folios de reverso de caja a traves de 
 * un Stored Procedure
 * 
 * @author Marco Antonio Lara de la Cruz
 * @version 0.0.1
 *
 */
public class ReporteReversosDao {
	private static final String KEY_FECHA_AUT_RECHAZO = "FECHA_AUTORIZACION_O_RECHAZO";
	
	/**
	 * Constructor por defecto sin parametros
	 */
	ReporteReversosDao() {
		// Constructor por defecto sin parametros
	}
	
	/**
	 * 
	 * @param claveSp
	 * @param nombreArchivoProperties
	 * @return
	 */
	public static Response consultarFoliosReversoCaja(
			String claveSp) {

		String mensaje = "****Obteniendo los folios de reverso de caja, SP " + claveSp;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
		// Objeto para armar el response del SP
		Response response = new Response();
		// Carga del archivo de properties
		Propiedades properties = new Propiedades();
		DAOOracle db = null;
		try {
			// Obtener la definicion del SP
			db = new DAOOracle(properties.obtenBaseDatos(claveSp));
			mensaje = "Definicion de SP a ejecutar: " + db.getSentencia();
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			
			// Mapear parametros de salida
			db.agregaParametroSalidaEntero(ConstantesCommons.NUMERO.UNO); // PA_CODIGOOPERACION
			db.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.DOS); // PA_TIPOMENSAJE
			db.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.TRES); // PA_MENSAJE
			db.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.CUATRO); // PA_DETALLEMENSAJE
			
			// Validar si la clave del SP
			if (claveSp.equals(ConstantesReversos.CLAVESSP.SP_00001)) {
				// Reporte diario
				db.agregaCursor(ConstantesCommons.NUMERO.CINCO);
			} 
			else {
				// Reporte mensual
				db.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.CINCO); // PA_MES
				db.agregaCursor(ConstantesCommons.NUMERO.SEIS);
			}
			db.ejecutaStoredProcedure(true);
			
			crearResponseBd(response, db, claveSp);
			
			mensaje = "Response generado: " + response.toString();
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		} 
		catch (Exception e) {
			String msgExcepcion = UtilidadesCommons.getMessageException(e);
			mensaje = "Ocurrió un error al consultar los folios de " 
			+ "reverso de caja. " + msgExcepcion;
			// Escribir en el log el error que se genero
			LogueoDetalle.logExcepcion(					
					mensaje, "consultarFoliosReversoCaja", 
					ReporteReversosDao.class, e);
			// Crear el response con el error generado
			response = new Response(ConstantesCommons.NUMERO.CERO, 
					ConstantesCommons.TIPO_MENSAJE_ERROR, mensaje, mensaje, null);
			// Devolve el reponse
			return response;
		}

		List<String[]> listaFoliosReverso = new ArrayList<>();
		
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO 
				&& db.resultados.tieneDatos()) {
			// Agregar el encabezado al reporte
			listaFoliosReverso.add(ConstantesReversos.getFilaEncabezadoReporte());
			
			// Recorrer los resultados devueltos por el SP
			while (db.resultados.siguiente()) {
				// Validar fecha de aut. o rechazo
				String fechaAutRechazo = db.resultados.obtenValor(
						KEY_FECHA_AUT_RECHAZO);
				if (fechaAutRechazo == null) {
					fechaAutRechazo = "";
				}
				
				// Crear array con la fila de datos
				String[] dataSolicitudReverso = { db.resultados.obtenValor("FOLIO"),
						db.resultados.obtenValor("NOM_SUCURSAL"), 
						db.resultados.obtenValor("NUM_SUCURSAL"),
						db.resultados.obtenValor("TERRITORIO"), 
						db.resultados.obtenValor("REGION"),
						db.resultados.obtenValor("NUM_EMP_REGIONAL"), 
						db.resultados.obtenValor("NOM_REGIONAL"),
						db.resultados.obtenValor("NUM_EMP_CAJERO"), 
						db.resultados.obtenValor("NOM_CAJERO"),
						db.resultados.obtenValor("NUM_EMP_GERENTE"), 
						db.resultados.obtenValor("NOM_GERENTE"),
						db.resultados.obtenValor("FECHA_OPERACION"), 
						fechaAutRechazo, db.resultados.obtenValor("MONTO"),
						db.resultados.obtenValor("ESTATUS") };
				
				// Agregar fila de datos a la lista
				listaFoliosReverso.add(dataSolicitudReverso);
				// Fin while
			}
			response.setDatosSalida(listaFoliosReverso);
			// Fin if codigo op en 1 y hay datos
		}

		mensaje = "****Termino la consulta de folios de reverso de caja****";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
		return response;
	}
	
	/**
	 * Metodo que genera el response con el resultado del SP
	 * 
	 * @param response Objeto Response
	 * @param db Variable que almacena el resultado de ejecutar el SP
	 * @param claveSp Clave del SP
	 */
	private static void crearResponseBd(Response response, DAOOracle db, String claveSp) {
		// Crear response con el resultado del SP
		// Setear codigo de operacion
		response.setCodigoOperacion(
				db.obtenParametroSalidaEntero(ConstantesCommons.NUMERO.UNO));
		// Setear tipo de mensaje
		response.setTipoMensaje(
				db.obtenParametroSalidaCadena(ConstantesCommons.NUMERO.DOS));
		// Setear mensaje
		response.setMensaje(
				db.obtenParametroSalidaCadena(ConstantesCommons.NUMERO.TRES));
		// Setear detalle de mensaje
		response.setDetalleMensaje(
				db.obtenParametroSalidaCadena(ConstantesCommons.NUMERO.CUATRO));
		
		if (claveSp.equals(ConstantesReversos.CLAVESSP.SP_00002)) {
			// Guardamos el mes en el detale
			response.setDetalleMensaje(
					db.obtenParametroSalidaCadena(ConstantesCommons.NUMERO.CINCO));
		}
	}
}
