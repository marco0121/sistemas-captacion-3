package com.baz.captacion.jobs.promociones.util;

public final class ConstantesPromociones {

	/*
	 * Clase que almacena las claves de los Stored Procedure
	 */
	public static final class CLAVESSP {
		// Clave de SP para cargar participantes..
		public static final String SP_00008 = "00008"; 
		// Clave de SP de prueba para cargar participantes.
		public static final String SP_000081 = "000081";

		// Constructor vacio
		private CLAVESSP() {
			// code
		}

	}
	
	// Envio correo:
	public static final String ASUNTO_CORREO = "[Jobs Promociones] ";
	public static final String COMPLEMENTO_ASUNTO_CORREO = "Carga de  Participantes";
	private ConstantesPromociones() {
		// Metodo con fines de sonar.
	}
}
