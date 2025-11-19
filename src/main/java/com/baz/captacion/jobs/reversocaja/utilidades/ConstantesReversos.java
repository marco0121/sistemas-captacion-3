/**
 * 
 */
package com.baz.captacion.jobs.reversocaja.utilidades;

/**
 * Clase que almacena las constantes que son propias
 * del proyecto de reverso de cajas, esto con el fin de
 * no modificar la clase de ConstantesCommons.
 * 
 * @author Marco Antonio Lara de la Cruz
 * @version 0.0.1
 *
 */
public final class ConstantesReversos {
	
	// Propiedades personalizadas del proyecto reversos de caja
	public static final String PROPERTIES_REVERSO_CAJA = "Job_reversocaja_des.properties";
	public static final String PROPERTIES_SECCION_REVERSO_CAJA_MAIL = "reversocaja.mail";
	
	/**
	 * Constructor por defecto sin parametros
	 */
	private ConstantesReversos() {
		// Constructor por defecto sin parametros
	}
	
	// Nombre de las columnas que tendra el archivo CSV.
	public static String[] getFilaEncabezadoReporte() {
		return new String[]{
				"# De Folio", 
				"Nombre de sucursal", 
				"# De sucursal",
				"Territorio", 
				"Region", 
				"# de empleado de regional", 
				"Nombre del regional que autorizo",
				"# de empleado cajero (quien opero)", 
				"Nombre del cajero", 
				"# de empleado de gerente", 
				"Nombre de gerente",
				"Fecha de la operacion", 
				"Fecha de la autorizacion", 
				"$ Monto del reverso", 
				"Estatus del folio" };
		
	}
	
	/* Clase que almacena las claves de los Stored Procedure
	 */
	public static final class CLAVESSP {
		// Clave de SP para generar reporte diario
		public static final String SP_00001 = "00001";
		// Clave de SP para generar reporte mensual
		public static final String SP_00002 = "00002";

		private CLAVESSP() {
			// code
		}

	}

}
