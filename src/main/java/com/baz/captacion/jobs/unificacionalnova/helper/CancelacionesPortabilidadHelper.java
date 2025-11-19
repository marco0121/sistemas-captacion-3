package com.baz.captacion.jobs.unificacionalnova.helper;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.unificacionalnova.utilidades.UtilidadesUnificacionPortabilidad;

/**
 * 
 * @author mlara
 *
 */
public class CancelacionesPortabilidadHelper {
	
	UtilidadesUnificacionPortabilidad utilidadesUnificacionPortabilidad;
	
	/**
	 * Constructor para inicializar las propiedades de la clase.
	 */
	public CancelacionesPortabilidadHelper() {
		// Inicializar instancia UtilidadesUnificacionPortabilidad
		utilidadesUnificacionPortabilidad = new UtilidadesUnificacionPortabilidad();
	}

	/**
	 * 
	 * @param lineaFileFinacle
	 * @param numeroDeSecuencia
	 * @return
	 */
	public String crearLineaAlnova(String lineaFileFinacle, String numeroDeSecuencia) {

		String[] datosSolicitudFinacle = lineaFileFinacle.split("\\|");
		String numeroDeSecuenciaFormat = utilidadesUnificacionPortabilidad.rellenarNumero(
				numeroDeSecuencia, ConstantesCommons.NUMERO.SIETE);
		// Tipo de registro. 2
		String tipoDeRegistro = datosSolicitudFinacle[0];
		// Codigo de operacion. 2
		String codigOperacion = datosSolicitudFinacle[ConstantesCommons.NUMERO.DOS];
		// Folio de cancelacion
		String folioCancelacion = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.NUMERO.TRES], 
				ConstantesCommons.TREINTA);
		// Fecha de registro de la solicitud. 8
		String fechaRegistroSolicitud = datosSolicitudFinacle[ConstantesCommons.NUMERO.CUATRO];
		// Nombre del nominado 99
		String nombreNominado = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.NUMERO.CINCO], 
				ConstantesCommons.NUEVE_NUEVE);
		// Rfc del nominado 13
		String rfcNominado = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.NUMERO.SEIS], 
				ConstantesCommons.TRECE);
		// Cuenta receptora 18
		String cuentaReceptora = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.NUMERO.SIETE], 
				ConstantesCommons.DIEZ_OCHO);
		// Tipo de cuenta receptora 2
		String tipoCuentaReceptora = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.NUMERO.OCHO], 
				ConstantesCommons.NUMERO.DOS);
		// Banco receptor 5
		String bancoReceptor = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.NUMERO.NUEVE], 
				ConstantesCommons.NUMERO.CINCO);
		// Cuenta ordenante 18
		String cuentaOrdenante = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.DIEZ], 
				ConstantesCommons.DIEZ_OCHO);
		// Tipo de cuenta ordenante 2
		String tipoCuentaOrdenante = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.ONCE], 
				ConstantesCommons.NUMERO.DOS);
		// Banco ordenante 5
		String bancOrdenante = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.DOCE], 
				ConstantesCommons.NUMERO.CINCO);
		// Fecha de nacimiento del nominado 8
		String fechaNacimientoNominado = datosSolicitudFinacle[ConstantesCommons.TRECE];
		// RFC de la empresa donde labora el nominado 13
		String rfcEmpresaLaboraNominado = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.CATORCE], 
				ConstantesCommons.TRECE);
		// Clave de aceptación o rechazo 2
		String claveAceptacionRechazo = datosSolicitudFinacle[ConstantesCommons.QUINCE];
		// Fecha de aceptación o rechazo 8
		String fechaAceptacionRechazo = datosSolicitudFinacle[ConstantesCommons.DIEZ_SEIS];
		// Curp del nominado 18
		String curpNominado = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.DIEZ_SIETE], 
				ConstantesCommons.DIEZ_OCHO); 
		// Folio original cuando se dio de alta la solicitud de portabilidad de nomina
		String folioDeAlta = utilidadesUnificacionPortabilidad.rellenarCadena(
				datosSolicitudFinacle[ConstantesCommons.DIEZ_OCHO], 
				ConstantesCommons.TREINTA);
		// Uso futuro, campo vacio 13
		String usoFuturo = utilidadesUnificacionPortabilidad.rellenarCadena("", 
				ConstantesCommons.DOCE);
		usoFuturo += ".";

		StringBuilder lineaAlnova = new StringBuilder();
		// 01
		lineaAlnova.append(tipoDeRegistro)
		// 02
		.append(numeroDeSecuenciaFormat)
		// 03
		.append(codigOperacion)
		// 04
		.append(folioCancelacion)
		// 05
		.append(fechaRegistroSolicitud)
		// 06
		.append(nombreNominado)
		// 07
		.append(rfcNominado)
		// 08
		.append(cuentaReceptora)
		// 09
		.append(tipoCuentaReceptora)
		// 10
		.append(bancoReceptor)
		// 11
		.append(cuentaOrdenante)
		// 12
		.append(tipoCuentaOrdenante)
		// 13
		.append(bancOrdenante)
		// 14
		.append(fechaNacimientoNominado)
		// 15
		.append(rfcEmpresaLaboraNominado)
		// 16
		.append(claveAceptacionRechazo)
		// 17
		.append(fechaAceptacionRechazo)
		// 18
		.append(curpNominado)
		// 19
		.append(folioDeAlta)
		// 20
		.append(usoFuturo);

		return lineaAlnova.toString();
	}	
}
