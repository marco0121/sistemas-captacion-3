package com.baz.captacion.jobs.cuentasnomina.utilidades;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import com.baz.captacion.jobs.commons.model.Response;

import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpRequest;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

/**
 * 
 * @author mlara
 * @version 0.0.1
 *
 */
public class Utilidades {

	private static final ArrayList<Object> arrayListVacio = new ArrayList<>();

	// Constructor por defecto sin parametros
	Utilidades() {
		/**
		 * Constructor por defecto sin parametros
		 */
	}

	/**
	 * 
	 * @param e
	 * @return
	 */
	public static String getMessageException(Exception e) {
	
		if(e != null) {
			return e.toString();
		}
		else {
			return " LA EXCEPCION ES NULL";
		}
	}
	
	/**
	 * 
	 * @param codigoOperacion
	 * @param tipoMensaje
	 * @param mensaje
	 * @return
	 */
	public static Response creaResponseCustom(int codigoOperacion, String tipoMensaje, String mensaje) {
		return new Response(codigoOperacion, tipoMensaje, mensaje, mensaje, arrayListVacio);
	}//__________________________________________________

	/**
	 * Metodo que permite validar si las propiedades obtenidas son correctas.
	 * 
	 * @param mapPropiedades Map con las propiedades obtenidas
	 * @return
	 */
	public static Response validarMap(Map<String, String> mapPropiedades, String mensajeErrUsuario) {

		String propiedadNoEncontrada = "";
		String detalleMensaje = "";
		Response response = creaResponseCustom(ConstantesCommons.NUMERO.UNO, ConstantesNomina.TIPO_ESTATUS_EXITOSO,
				ConstantesNomina.CADENA_VACIA);
		// Validar valores null en el mapa
		for (Map.Entry<String, String> entradaMap : mapPropiedades.entrySet()) {
			if (entradaMap.getValue() == null) {
				propiedadNoEncontrada = entradaMap.getKey();
			} 
		}
		// Validar si se encontro un valor null
		if (!propiedadNoEncontrada.isEmpty()) {
			// Mensaje para identificar el error
			detalleMensaje = "No fue posible obtener la propiedad: " + propiedadNoEncontrada
					+ ", valor de la propiedad: " + mapPropiedades.get(propiedadNoEncontrada);
			SQLException e = null;
			// Devolver respuesta
			response = crearResponseErrorSql(e, detalleMensaje, mensajeErrUsuario);
		}

		return response;
	}
	
	/**
	 * Metodo que crea el response con los mensajes de error
	 * 
	 * @param e              Excepcion generada
	 * @param detalleMensaje Detalle del mensaje
	 * @return
	 */
	public static Response crearResponseErrorSql(SQLException e, String detalleMensaje, String mensajeErrUsuario) {
		// Crear el response con el error generado y realizar el return
		String messageException = getMessageException(e);
		// Al detalle del mensaje le concatenamos la excepcion
		detalleMensaje += ConstantesNomina.ESPACIO + messageException;
		// Regresar el response
		return new Response(ConstantesCommons.NUMERO.CERO, ConstantesNomina.TIPO_ESTATUS_ERROR, 
				mensajeErrUsuario, detalleMensaje, new ArrayList<>());
	}
}
