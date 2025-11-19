package com.baz.captacion.jobs.cuentasnomina.entity;

/**
 * @author Javier Mendoza Leon.
 */
public class ReporteBeneficioRedimidoEntity {
	// cu
	private String cu;
	//cuenta
	private String cuenta;
	//beneficio
	private String beneficio;
	//fecha 
	private String fecha;
	
	/**
	 * Constructor vacio
	 */
	public ReporteBeneficioRedimidoEntity() {
		//Metodo con fines de sonar 
	}

	/**
	 * 
	 * @return cu
	 */
	public String getCu() {
		return cu;
	}

	/**
	 * 
	 * @param cu
	 */
	public void setCu(String cu) {
		this.cu = cu;
	}

	/**
	 * 
	 * @return cuenta 
	 */
	public String getCuenta() {
		return cuenta;
	}
	
	/**
	 * 
	 * @param cuenta
	 */
	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	/**
	 * 
	 * @return beneficio
	 */
	public String getBeneficio() {
		return beneficio;
	}

	/**
	 * 
	 * @param beneficio 
	 */
	public void setBeneficio(String beneficio) {
		this.beneficio = beneficio;
	}

	/**
	 * 
	 * @return fecha
	 */
	public String getFecha() {
		return fecha;
	}

	/**
	 * 
	 * @param fecha
	 */
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	@Override
	public String toString() {
		return "ReporteBeneficioRedimidoEntity [cu=" + cu + ", cuenta=" + cuenta + ", beneficio=" + beneficio
				+ ", fecha=" + fecha + "]";
	}	
	
} 
