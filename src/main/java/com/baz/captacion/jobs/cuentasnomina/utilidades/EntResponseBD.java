package com.baz.captacion.jobs.cuentasnomina.utilidades;

/**
 * Clase EntResponse
 * 
 * Clase que almacena los datos del response de los servicios
 *
 * @author Javier Mendoza Leon 
 * @version 1.0
  */
public class EntResponseBD {
	private String mensaje;
	private int codigoOperacion;
	private String detalleMensaje;
	private int conteoTotalInserciones;
	private int conteoTotalDuplicados;
	private int conteoTotalFallidos;

	/**
	 * Constructor
	 * 
	 * @param codigoOperacion
	 * @param tipoMensaje
	 * @param mensaje
	 * @param detalleMensaje
	 * @param datosSalida
	 */

	public EntResponseBD(int codigoOperacion, String mensaje, String detalleMensaje,
			int conteoTotalInserciones, int conteoTotalDuplicados, int conteoTotalFallidos) {
		this.mensaje = mensaje;
		this.codigoOperacion = codigoOperacion;
		this.detalleMensaje = detalleMensaje;
		this.conteoTotalInserciones = conteoTotalInserciones;
		this.conteoTotalDuplicados = conteoTotalDuplicados;
		this.conteoTotalFallidos = conteoTotalFallidos;

	}

	/**
	 * Constructor
	 */
	public EntResponseBD() {
		super();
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
	 * @return the tipoMensaje
	 */
	public String getDetalleMensaje() {
		return detalleMensaje;
	}

	/**
	 * @param tipoMensaje the tipoMensaje to set
	 */
	public void setDetalleMensaje(String tipoMensaje) {
		this.detalleMensaje = tipoMensaje;
	}

	/**
	 * @return the detalleMensaje
	 */
	public int getConteoTotalInserciones() {
		return conteoTotalInserciones;
	}

	/**
	 * @param detalleMensaje the detalleMensaje to set
	 */
	public void setConteoTotalInserciones(int conteoTotalInserciones) {
		this.conteoTotalInserciones = conteoTotalInserciones;
	}

	/**
	 * @return the detalleMensaje
	 */
	public int getConteoTotalDuplicados() {
		return conteoTotalDuplicados;
	}

	/**
	 * @param detalleMensaje the detalleMensaje to set
	 */
	public void setConteoTotalDuplicados(int conteoTotalDuplicados) {
		this.conteoTotalDuplicados = conteoTotalDuplicados;
	}
	/**
	 * @return the detalleMensaje
	 */
	public int getConteoTotalFallidos() {
		return conteoTotalFallidos;
	}

	/**
	 * @param detalleMensaje the detalleMensaje to set
	 */
	public void setConteoTotalFallidos(int conteoTotalFallidos) {
		this.conteoTotalFallidos = conteoTotalFallidos;
	}

	@Override
	public String toString() {
		return "EntResponse [mensaje=" + mensaje + ", codigoOperacion=" + codigoOperacion + 
				", detalleMensaje=" + detalleMensaje + ", conteoTotalInserciones=" + conteoTotalInserciones + 
				", conteoTotalDuplicados=" + conteoTotalDuplicados + ", conteoTotalFallidos=" + conteoTotalFallidos + "]";
	}

}
