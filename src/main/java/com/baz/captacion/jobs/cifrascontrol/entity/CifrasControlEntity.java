/**
 * 
 */
package com.baz.captacion.jobs.cifrascontrol.entity;

/**
 * @author Alexis Alan Martinez Crespo
 *
 */
public class CifrasControlEntity {
	// tipofolio
	private String tipoFolio;
	// conteo
	private int conteo;
	// fecha
	private String fecha;
	// idMesa
	private int idMesa;
	
	/**
	 * constructor vacio
	 */
	public CifrasControlEntity() {
		// metodo con fines sonar
	}

	/**
	 * @return the tipoFolio
	 */
	public String getTipoFolio() {
		return tipoFolio;
	}

	/**
	 * @param tipoFolio the tipoFolio to set
	 */
	public void setTipoFolio(String tipoFolio) {
		this.tipoFolio = tipoFolio;
	}

	/**
	 * @return the conteo
	 */
	public int getConteo() {
		return conteo;
	}

	/**
	 * @param conteo the conteo to set
	 */
	public void setConteo(int conteo) {
		this.conteo = conteo;
	}

	/**
	 * @return the fecha
	 */
	public String getFecha() {
		return fecha;
	}

	/**
	 * @param fecha the fecha to set
	 */
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	/**
	 * @return the idMesa
	 */
	public int getIdMesa() {
		return idMesa;
	}

	/**
	 * @param idMesa the idMesa to set
	 */
	public void setIdMesa(int idMesa) {
		this.idMesa = idMesa;
	}

}
