package com.baz.captacion.jobs.cuentasnomina.entity;

import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;

public class ResponseReporte {

	// Propiedades privadas de la clase
	private Object datosSalida;
	private String periodo;
	private int codigoOperacion;
	private String mensaje;
	private String detalleMensaje;

	/**
	 * Constructor
	 * 
	 * @param codigoOperacion
	 * @param tipoMensaje
	 * @param mensaje
	 * @param detalleMensaje
	 * @param datosSalida
	 */
	public ResponseReporte(Object datosSalida, String periodo, int codigoOperacion, 
			String mensaje, String detalleMensaje) {

		datosSalida = UtilidadesCommons.validarDatosSalida(datosSalida);

		/**
		 * Inicialización de valores para cada uno de los atributos de la clase
		 */
		this.datosSalida = datosSalida;
		this.periodo = periodo ;
		this.codigoOperacion = codigoOperacion;
		this.mensaje = mensaje;
		this.detalleMensaje = detalleMensaje;

	}

	/**
	 * Constructor por defecto sin parametros
	 */
	public ResponseReporte() {
		// Llamada a la clase padre
		super();
	}

	/**
	 * 
	 * @return
	 */
	public Object getDatosSalida() {
		return datosSalida;
	}

	/**
	 * 
	 * @param datosSalida
	 */
	public void setDatosSalida(Object datosSalida) {
		this.datosSalida = datosSalida;
	}

	/**
	 * @return the mensaje
	 */
	public String getPeriodo() {
		return periodo;
	}

	/**
	 * @param mensaje the mensaje to set
	 */
	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
	
	/**
	 * @return the codigoOperacion
	 */
	public int getCodigoOperacion() {
		return codigoOperacion;
	}

	/**
	 * @param codigoOperacion the codigoOperacion to set
	 */
	public void setCodigoOperacion(int codigoOperacion) {
		this.codigoOperacion = codigoOperacion;
	}

	/**
	 * @return the mensaje
	 */
	public String getMensaje() {
		return mensaje;
	}

	/**
	 * @param mensaje the mensaje to set
	 */
	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	/**
	 * @return the detalleMensaje
	 */
	public String getDetalleMensaje() {
		return detalleMensaje;
	}

	/**
	 * @param detalleMensaje the detalleMensaje to set
	 */
	public void setDetalleMensaje(String detalleMensaje) {
		this.detalleMensaje = detalleMensaje;
	}
 
	@Override
	public String toString() {
		return "Response [datosSalida=" + datosSalida +  ", periodo=" + periodo + ", codigoOperacion=" + codigoOperacion
				+ ", mensaje=" + mensaje + ", detalleMensaje=" + detalleMensaje + "]";
	}

}
