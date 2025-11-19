/**
 * 
 */
package com.baz.captacion.jobs.commons.utilidades;

/**
 * Clase que almacena las constantes que son comunes
 * en cada proyecto.
 * 
 * @author Marco Antonio Lara de la Cruz
 * @version 0.0.1
 *
 */
public final class ConstantesCommons {

	public static final String PROPERTIES_SECCION_BASE_DATOS = "basedatos";

	// Constantes para conectar nuevo jdbc bd
	public static final String DIR_CONFIG_BASE = "jboss.server.base.dir";
	public static final String RUTA_CONFIG = "config";
	public static final String CARPETA_LOG = "log";
	
	public static final String TIPO_MENSAJE_ERROR = "ERROR";
	public static final String TIPO_MENSAJE_INFO = "INFO";
	public static final String TIPO_MENSAJE_EXITO = "EXITO";
	
	public static final String PROPERTIES_SECCION_SERVIDOR_CORREO = "servidor.correo";

	public static final String KEY_FROM = "from";
	public static final String KEY_SUBJECT = "subject";
	public static final String KEY_NOM_ARCHIVO_ADJUNTO = "nombreArchivoAdjunto";
	public static final String KEY_DESTINATARIOS = "destinatarios";
	
	public static final int DIEZ = 10;
	public static final int ONCE = 11;
	public static final int DOCE = 12;
	public static final int TRECE = 13;
	public static final int CATORCE = 14;
	public static final int QUINCE = 15;
	public static final int DIEZ_SEIS = 16;
	public static final int DIEZ_SIETE = 17;
	public static final int DIEZ_OCHO = 18;
	public static final int TREINTA = 30;
	public static final int NUEVE_NUEVE = 99;
	public static final int DOS_OCHENTA_CINCO = 285;
	public static final int DOS_CINCO_CINCO = 255;
	
	// Constantes generales
	public static final String CADENA_VACIA = "";

	/* Clase que almacena los caracteres mas comunes
	 * que se ocupan en cada uno de los proyectos
	 */
	public static final class CARACTERES {
		public static final String VACIO = "";
		public static final String PUNTO = ".";

		private CARACTERES() {
			// code
		}

	}

	/* Clase que almacena los valores numericos mas comunes
	 * que se ocupan en cada uno de los proyectos
	 */
	public static final class NUMERO {
		public static final int CERO = 0;
		public static final int UNO = 1;
		public static final int DOS = 2;
		public static final int TRES = 3;
		public static final int CUATRO = 4;
		public static final int CINCO = 5;
		public static final int SEIS = 6;
		public static final int SIETE = 7;
		public static final int OCHO = 8;
		public static final int NUEVE = 9;
		/**
		 * 
		 */
		private NUMERO() {
			// code
		}

	}

	/* Clase que almacena los valores booleanos mas comunes
	 * que se ocupan en cada uno de los proyectos
	 */
	public static final class BOOLEANOS {
		public static final boolean TRUE = true;
		public static final boolean FALSE = false;

		private BOOLEANOS() {
			// code
		}

	}

	/* Nombres de las propiedades que almacenan la configuracion 
	 * del servidor de correo
	 */
	public static final String MAILHOST = "mail.smtp.host";
	public static final String MAILPORT = "mail.smtp.port";
	public static final String CODIGO_ERROR = "0";
	public static final String CODIGO_EXITO = "1";
	public static final String CODIGO_SINDATOS = "2";
	public static final String MAILCONTIMEOUT = "mail.smtp.connectiontimeout";
	public static final String MAILTIMETOUT = "mail.smtp.timeout";

	/**
	 * Propiedades para envio de correo Generico,
	 */
	public static final String CORREO_GENERICO = "notificaciones.sistemas.centrales.generico";
	public static final String ASUNTO_GENERICO = "ASUNTO";
	public static final String REMITENTE_GENERICO = "REMITENTE";
	public static final String DESTINATARIO_GENERICO =  "DESTINATARIO";
	/**
	 * Constructor por defecto sin parametros
	 */
	private ConstantesCommons() {
		// Constructor por defecto sin parametros
	}

}
