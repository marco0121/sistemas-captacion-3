/**
 * 
 */
package com.baz.captacion.jobs.cifrascontrol.utilidades;

/**
 * @author Alexis Alan Martinez Crespo
 *
 */
public final class ConstantesCifrasControl {
	// contsante uno
	public static final int UNO = 1;
	// contsnate dos
	public static final int DOS = 2;
	// constante tres
	public static final int TRES = 3;
	// constante nueve
	public static final int NUEVE = 9;
	// contsnate diez
	public static final int DIEZ = 10;
	// constante quince
	public static final int QUINCE = 15;
	// constante veinitidos
	public static final int VEINTIDOS = 22;
	// constante sesenta y tres
	public static final int SESENTA_Y_TRES = 63;
	// constante ciento treinta y uno
	public static final int CIENTO_TREINTA_Y_UNO = 131;

	/**
	 * Contructor vacio con fines de sonar
	 */
	private ConstantesCifrasControl() {
		// Constructor vacio
	}

	/*
	 * Clase que almacena las claves de los Stored Procedure
	 */
	public static final class CLAVESSP {
		// Clave de SP para generar reporte diario
		public static final String SP_00004 = "00004";
		// Constructor vacio
		private CLAVESSP() {
			// code
		}

	}
	
	/**
	 * propiedades para el archivo exel
	 * @author Alexis Alan Martinez Crespo
	 *
	 */
	public static final class PROPERTIESEXCEL {
		
		// cabecera alta unica
		public static final String CABECERA_ALTA = "Alta Única";
		// cabecera captacion
		public static final String CAPTACION_CU = "Captación";
		// cabecera moc
		public static final String MOC_CU = "Crédito";
		// cabecera amigo migrante
		public static final String MIGRANTE = "Amigo migrante";
		// cabecera biometricos
		public static final String CABECERA_BIOMETRICOS = "Mantenimiento de biométricos";
		// cabecra captacion
		public static final String CAPTACION_BIO = "Captación";
		// cabecera acertum
		public static final String ACERTUM_BIO = "Acertum Capta";
		// cabecera credito
		public static final String CREDITO_BIO = "Crédito";
		// cabecera actualizacion
		public static final String CABECERA_WORKFLOW = "Actualización de expediente";
		// cabecera workflow
		public static final String CAPTACION_WORK= "Solo captación";
		// cabecera workflow
		public static final String CREDITO_WORK = "Captación y crédito";
		
		/**
		 * constructor 
		 */
		private PROPERTIESEXCEL() {
			// metodo vacio con fines de sonar
		}
	}

}
