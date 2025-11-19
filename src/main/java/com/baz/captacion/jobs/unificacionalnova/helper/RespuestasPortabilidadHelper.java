/**
 * 
 */
package com.baz.captacion.jobs.unificacionalnova.helper;

import com.baz.captacion.jobs.cifrascontrol.utilidades.ConstantesCifrasControl;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.unificacionalnova.utilidades.UtilidadesUnificacionPortabilidad;

/**
 * @author mlara
 *
 */
public class RespuestasPortabilidadHelper {
	
	UtilidadesUnificacionPortabilidad utilidadesUnificacionPortabilidad;

	/**
	 * Constructor para inicializar propiedades
	 */
	public RespuestasPortabilidadHelper() {
		// Inicializar propiedades
		utilidadesUnificacionPortabilidad = new UtilidadesUnificacionPortabilidad();
	}

	/**
	 * 
	 * @param lineaFileFinacle
	 * @param numeroDeSecuencia
	 * @return
	 */
	public String crearLineaAlnova(String lineaFileFinacle, String numeroDeSecuencia) {
		// Obtener consecutivo nuevo
		String numeroDeSecuenciaFormat = utilidadesUnificacionPortabilidad.rellenarNumero(numeroDeSecuencia, 
				ConstantesCommons.NUMERO.SIETE);
		// eliminar ultimo valor de lña cadena
		lineaFileFinacle = lineaFileFinacle.substring(0, lineaFileFinacle.length() - 1);
	    // Agregar punto como ultimo caracter de la cadena
		lineaFileFinacle += ".";
		// Obtener primero 2 valores para formar nueva linea
		String tipoRegistro = lineaFileFinacle.substring(0, ConstantesCifrasControl.DOS);
		// Obtener el valor para omitir la secuencia actual de la linea
		String continueSecuencia = lineaFileFinacle.substring(ConstantesCifrasControl.NUEVE, lineaFileFinacle.length());
		// Crear nueva linea de retorno
		StringBuilder lineaAlnova = new StringBuilder();
		// Crear nueva linea con el consecutivo adecuado
		lineaAlnova.append(tipoRegistro).append(numeroDeSecuenciaFormat).append(continueSecuencia);
		// Retornar nueva linea
		return lineaAlnova.toString();
	}

}
