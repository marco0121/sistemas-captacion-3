package com.baz.captacion.jobs.promociones.dao;

import com.bancoazteca.captacion.basedatos.datos.DAOOracle;
import com.bancoazteca.captacion.basedatos.excepciones.BaseDatosExcepcion;
import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;

public class CargaParticipantesDao {
 
	CargaParticipantesDao() {
		// Metodo con fines de sonar,
	}
	
	public static Response ejecutarSp(String claveSp) {

		String mensaje = "";
		Response response = new Response();
		Propiedades properties = new Propiedades();
		DAOOracle dbOracle = null;

		try {
			
			// Obtener la definicion del SP
			dbOracle = new DAOOracle("003", properties.obtenBaseDatos(claveSp));
			mensaje = "Definicion de SP que se ejecutara: " + dbOracle.getSentencia();
			UtilidadesCommons.escribirMensajeEnLog(mensaje);

			// Mapear parametros de salida
			dbOracle.agregaParametroSalidaEntero(ConstantesCommons.NUMERO.UNO); // PA_CODIGOOPERACION
			dbOracle.agregaParametroSalidaCadena(ConstantesCommons.NUMERO.DOS); // PA_MENSAJE
			
			// Ejecutar sp
			dbOracle.ejecutaStoredProcedure(true); 

			// Crear response para el return
			response.setCodigoOperacion(dbOracle.obtenParametroSalidaEntero(ConstantesCommons.NUMERO.UNO));
			response.setMensaje(dbOracle.obtenParametroSalidaCadena(ConstantesCommons.NUMERO.DOS));
			UtilidadesCommons.escribirMensajeEnLog(" Codigo de operacion: " +  response.getCodigoOperacion());
			UtilidadesCommons.escribirMensajeEnLog(" Mensaje: " + response.getMensaje());
			
		}  
		catch (BaseDatosExcepcion e) {
			String msgExcepcion = UtilidadesCommons.getMessageException(e); 
			UtilidadesCommons.escribirMensajeEnLog( "Ocurrió un error al cargar los participantes. " + msgExcepcion);
			UtilidadesCommons.escribirMensajeEnLog("" + response);
			return response;
		}
		
		return response;
		
	}

}
