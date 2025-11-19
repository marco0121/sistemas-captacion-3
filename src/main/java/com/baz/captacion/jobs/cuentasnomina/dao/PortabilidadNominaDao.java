package com.baz.captacion.jobs.cuentasnomina.dao;

import java.sql.Array;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.bancoazteca.captacion.basedatos.datos.DAOOracle;
import com.bancoazteca.captacion.basedatos.excepciones.BaseDatosExcepcion;
import com.bancoazteca.captacion.log.cntrl.LogueoDetalle;
import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.cifrascontrol.entity.CifrasControlEntity;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.cuentasnomina.cntrl.ReporteBeneficioRedimidoCntrl;
import com.baz.captacion.jobs.cuentasnomina.entity.ReporteBeneficioRedimidoEntity;
import com.baz.captacion.jobs.cuentasnomina.entity.ResponseReporte;
import com.baz.captacion.jobs.cuentasnomina.utilidades.EntResponseBD;
import com.baz.captacion.jobs.cuentasnomina.utilidades.UtilidadesBD;
import com.baz.captacion.jobs.reversocaja.dao.ReporteReversosDao;
/**
 * @author Javier Mendoza Leon
 */
public class PortabilidadNominaDao {

	// Error genérico a mostrar al usuario
	private static final String MSG_ERR_USUARIO = "Ocurrió un problema al registrar la información " 
			+ "de los clientes participantes en la base de datos.";

	PortabilidadNominaDao() {

	}

	/**
	 * Metodo que mediante un SP inserta en la Base de datos un SQL Array
	 * 
	 * @param sqlArray
	 * @param conexionBd
	 * @param solicitud
	 * @param trama
	 * @param cadenaDefinicionSp
	 */
	public static EntResponseBD insertarArraySql(Array sqlArray, Connection conexionBd, String cadenaDefinicionSp) {

		// Inicializar response
		EntResponseBD response = new EntResponseBD();
		// Inicializar CallableStatement
		CallableStatement cs = null;
		try {

			// Preparar la llamada del SP
			cs = conexionBd.prepareCall(cadenaDefinicionSp);
			// SQL Array
			cs.setObject("PA_TAMRCTESNOMINA", sqlArray, Types.ARRAY);
			// Codigo de operacion
			cs.registerOutParameter("PA_CODIGOOPERACION", Types.INTEGER);
			// Mensaje
			cs.registerOutParameter("PA_MENSAJE", Types.VARCHAR);
			// Detalle de mensaje
			cs.registerOutParameter("PA_DETALLEMENSAJE", Types.VARCHAR);
			// Registros Insertados
			cs.registerOutParameter("PA_REG_INSERTADOS", Types.INTEGER);
			// Registros Repetidos
			cs.registerOutParameter("PA_REG_REPETIDOS", Types.INTEGER);
			// Registros Fallidos 
			cs.registerOutParameter("PA_REG_FALLIDOS", Types.INTEGER); 

			// Ejecuta SP
			cs.execute();

			/*
			 * Llenar objeto response con las variables OUT que devuelve el SP
			 */
			response = new EntResponseBD(cs.getInt("PA_CODIGOOPERACION"), cs.getString("PA_MENSAJE"),
					cs.getString("PA_DETALLEMENSAJE"), cs.getInt("PA_REG_INSERTADOS"), cs.getInt("PA_REG_REPETIDOS"),
					cs.getInt("PA_REG_FALLIDOS"));

		} 
		catch (SQLException e) {
			String msgExcepcion = UtilidadesCommons.getMessageException(e);
			// Mensaje para identificar el error
			String mensaje = "Ocurrió un problema al ejecutar el SP. " + msgExcepcion ;
			UtilidadesCommons.escribirMensajeEnLog(mensaje); 
		} 
		finally {
			// Cerrar CallableStatement
			UtilidadesBD.cerrarCallableStatement(cs, MSG_ERR_USUARIO);
			// Se cierra la conexion en el service ya que se va a reutilizar para procesar
			// por bloques
		}

		// Devolver response al service
		return response;
	}

	public static Response truncarTabla(String claveSp) {
		// Agregar mensaje a log
		String mensaje = "Entrando a truncarTabla...";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Objeto para armar el response del SP
		Response response = new Response();
		// Carga del archivo de properties
		Propiedades properties = new Propiedades();
		// Conexion DAOOracle 
		DAOOracle dbOracle = null;

		try {
			// Obtener la definicion del SP
			dbOracle = new DAOOracle("004", properties.obtenBaseDatos(claveSp));
			mensaje = "Definicion de SP que se ejecutara: " + dbOracle.getSentencia();
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			
			// Mapear parametros de salida
			dbOracle.agregaParametroSalidaEntero(ConstantesCommons.NUMERO.UNO); // PA_CODIGOOPERACION
			dbOracle.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.DOS); // PA_MENSAJE
			dbOracle.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.TRES); // PA_DETALLEMENSAJE
			// Ejecutar sp
			dbOracle.ejecutaStoredProcedure(true);

			// Crear response para el return
			crearResponseBd(response, dbOracle);
		}
		catch (BaseDatosExcepcion e) {
			String msgExcepcion = UtilidadesCommons.getMessageException(e);
			mensaje = "Ocurrio un error al truncar la tabla. " + msgExcepcion;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Crear el response con el error generado
			response = new Response(ConstantesCommons.NUMERO.CERO, ConstantesCommons.TIPO_MENSAJE_ERROR, mensaje,
					mensaje, null);
			// Devolve el reponse
			return response;
		}
		// Mensaje de response generado
		mensaje = "Response creado con la respuesta de SP: " + response.toString();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		// Mensaje de response generado
		mensaje = "Informacion agregada a response en datos salida";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		return response;
	}

	/**
	 * 
	 * @param claveSp
	 * @return
	 */
	public static ResponseReporte consultarReporteBeneficioRedimido(String claveSp) {
		// Agregar mensaje a log
		String mensaje;
		UtilidadesCommons.escribirMensajeEnLog("Entrando a consultarReporteBeneficioRedimido...");
		// Carga del archivo de properties
		Propiedades properties = new Propiedades();
		// Objeto para armar el response del SP
		ResponseReporte response = new ResponseReporte();
		// Conexion DAOOracle
		DAOOracle db = null;
		// try-catch de validación
		try {
			// Obtener la definicion del SP
			db = new DAOOracle("004", properties.obtenBaseDatos(claveSp));
			mensaje = "Definicion de SP a ejecutar: " + db.getSentencia();
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Mapear parametros de salida
			db.agregaCursor(ConstantesCommons.NUMERO.UNO); // SYS_REFCURSOR
			db.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.DOS); // PA_CODIGOOPERACION
			db.agregaParametroSalidaEntero(ConstantesCommons.NUMERO.TRES); // PA_CODIGOOPERACION
			db.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.CUATRO); // PA_MENSAJE
			db.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.CINCO); // PA_DETALLEMENSAJE
			// Ejecutar sp
			db.ejecutaStoredProcedure(true);
			// Crear response para el return
			crearResponseReporte(response, db);
		} 
		catch (Exception e) {
			String msgExcepcion = UtilidadesCommons.getMessageException(e);
			mensaje = "Ocurrió un error al consultar los registros de las cuentas redimidas.  " + msgExcepcion;
			// Escribir en el log el error que se genero
			LogueoDetalle.logExcepcion(mensaje, "consultarReporteBeneficioRedimido", ReporteBeneficioRedimidoCntrl.class, e);	  
			// Devolve el reponse
			return response;
		}
		//Mensaje de response generado
		mensaje = "Response creado con la respuesta de SP:  " + response.toString();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		UtilidadesCommons.escribirMensajeEnLog("Datos salida: " + response.getDatosSalida());
		UtilidadesCommons.escribirMensajeEnLog("Periodo: " + response.getPeriodo());
		UtilidadesCommons.escribirMensajeEnLog("codigo operacion: " + response.getCodigoOperacion());
		UtilidadesCommons.escribirMensajeEnLog("mensajee: " + response.getMensaje());
		UtilidadesCommons.escribirMensajeEnLog("detalle mensajes : " + response.getDetalleMensaje());
		 
		//
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO && db.resultados.tieneDatos()) {
			// Crear lista para setear valores de sp
			List<ReporteBeneficioRedimidoEntity> listaReporteBeneficioRed = new ArrayList<>();
			// Recorrer los resultados devueltos por el SP
			while (db.resultados.siguiente()) {
				// Tipo de objecto que vendra enla lista
				ReporteBeneficioRedimidoEntity benefRedimido = new ReporteBeneficioRedimidoEntity();
				// Obtenr valores de sp a entidad
				benefRedimido.setCu(db.resultados.obtenValor("CU")); 
				benefRedimido.setCuenta(db.resultados.obtenValor("CUENTA"));
				benefRedimido.setBeneficio(db.resultados.obtenValor("BENEFICIO"));
				benefRedimido.setFecha(db.resultados.obtenValor("FECHA_BENEFICIO"));
				// Agregar fila de datos a la lista
				listaReporteBeneficioRed.add(benefRedimido);
				// Fin while
			}
			//
			response.setDatosSalida(listaReporteBeneficioRed);
			//Mensaje de response generado
			mensaje = "Informacion agregada a response en datos salida.";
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
		// Mensaje de response generado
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
	
	/**
	 * Metodo que genera el response con el resultado del SP
	 * 
	 * @param response Objeto Response
	 * @param db       Variable que almacena el resultado de ejecutar el SP
	 * @param claveSp  Clave del SP
	 */
	private static void crearResponseReporte(ResponseReporte response, DAOOracle db) {
		// Mensaje de response generado
		String mensaje = "Entrando a crearResponseBd...";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Crear response con el resultado del SP
		// Setear codigo de operacion
		response.setDatosSalida(db.obtenParametroSalidaCadena(ConstantesCommons.NUMERO.UNO));
		// Setear mensaje
		response.setPeriodo(db.obtenParametroSalidaCadena(ConstantesCommons.NUMERO.DOS));
		// Setear codigo de operacion
		response.setCodigoOperacion(db.obtenParametroSalidaEntero(ConstantesCommons.NUMERO.TRES));
		// Setear mensaje
		response.setMensaje(db.obtenParametroSalidaCadena(ConstantesCommons.NUMERO.CUATRO));
		// Setear detalle de mensaje
		response.setDetalleMensaje(db.obtenParametroSalidaCadena(ConstantesCommons.NUMERO.CINCO));
	}
}
