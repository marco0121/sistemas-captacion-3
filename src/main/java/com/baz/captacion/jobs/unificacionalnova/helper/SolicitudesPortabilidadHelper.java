package com.baz.captacion.jobs.unificacionalnova.helper;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.unificacionalnova.utilidades.UtilidadesUnificacionPortabilidad;

/**
 * 
 * @author mlara
 *
 */
public class SolicitudesPortabilidadHelper {

	UtilidadesUnificacionPortabilidad utilidadesUnificacionPortabilidad;

	/**
	 * Constructor para inicializar propiedades
	 */
	public SolicitudesPortabilidadHelper() {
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

		String[] datosSolicitudFinacle = lineaFileFinacle.split("\\|");
		String numeroDeSecuenciaFormat = utilidadesUnificacionPortabilidad.rellenarNumero(numeroDeSecuencia, 
				ConstantesCommons.NUMERO.SIETE);
		// Tipo de registro. 2
		String tipoDeRegistro = datosSolicitudFinacle[0];
		// Codigo de operacion. 2
		String codigOperacion = datosSolicitudFinacle[ConstantesCommons.NUMERO.DOS];
		// Folio de la solicitud 30
		String folioSolicitud = utilidadesUnificacionPortabilidad.rellenarCadena(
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
		// Uso futuro, campo vacio 13
		String usoFuturo = utilidadesUnificacionPortabilidad.rellenarCadena("", 
				ConstantesCommons.DOCE);
		usoFuturo += ".";

		StringBuilder lineaAlnova = new StringBuilder();
		lineaAlnova.append(tipoDeRegistro).append(numeroDeSecuenciaFormat).append(codigOperacion).append(folioSolicitud)
				.append(fechaRegistroSolicitud).append(nombreNominado).append(rfcNominado).append(cuentaReceptora)
				.append(tipoCuentaReceptora).append(bancoReceptor).append(cuentaOrdenante).append(tipoCuentaOrdenante)
				.append(bancOrdenante).append(fechaNacimientoNominado).append(rfcEmpresaLaboraNominado)
				.append(claveAceptacionRechazo).append(fechaAceptacionRechazo).append(curpNominado)
				.append(usoFuturo);

		return lineaAlnova.toString();
	}
}
