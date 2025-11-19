package com.baz.captacion.jobs.cuentasnomina.utilidades;

import java.io.File;

public final class ConstantesNomina {

	/*
	 * Clase que almacena las claves de los Stored Procedure
	 */
	public static final class CLAVESSP {
		// Clave de SP para truncar tabla..
		public static final String SP_00005 = "00005";
		// Clave de SP para procesamiento de archivo por bloques.
		public static final String SP_00006 = "00006";
		// Clave de SP para reporte beneficio redimido. 
		public static final String SP_00007 = "00007";

		// Constructor vacio
		private CLAVESSP() {
			// code
		}

	}

	// Constantes Numericas
	public static final long MEDIOMILLON = 500_000;
	public static final int DIEZMIL = 10000;
	public static final int VEINTIDOS = 22;  
	public static final int CIENTOTREINTAYUNO = 131;
	public static final int SESENTAYTRES = 63;

	// Ruta del archivo de cuentas nomin
	public static final String SECCION_PROYECTO_NOMINA = "cuentas.nomina.baz";
	public static final String RUTA_ARCHIVO = "carpeta.cuentas.nomina";
	public static final String NOMBRE_ARCHIVO = "archivo.cuentas.nomina";

	// Ruta del archivo de Apertura Amigo Migrante.
	public static final String SECCION_PROYECTO_AMIGOMIG = "amigo.migrante.baz";
	public static final String RUTA_CARPETA_AM = "carpeta";
	public static final String NOMBRE_ARCHIVO_AM = "archivo";

	// Envio de mail Cuentas Nomina 
	public static final String INSERCION_CN = "insercionCuentasNomina";
	public static final String SECCION_EMAIL_CN = "cuentas.nomina.mail";
	public static final String EMAIL_ESTATUS_EXITO_CN = "email.status.exito";
	public static final String EMAIL_ESTATUS_ERROR_CN = "email.status.error";
	public static final String BODY_INSERCION_EXITOSA_CN = "body.insercion.exitosa";
	public static final String BODY_INSERCION_FALLIDA_CN = "body.insercion.fallida";

	// Envio de mail. Amigo Migrante.
	public static final String AMIGO_MIGRANTE_AM = "amigoMigrante";
	public static final String SECCION_EMAIL_AM = "amigo.migrante.mail";
	public static final String EMAIL_ESTATUS_EXITO_AM = "email.status";
	public static final String BODY_AM_ARCHIVO_ENCONTRADO = "body.archivo.encontrado" ;
	public static final String BODY_AM_ARCHIVO_NO_ENCONTRADO = "body.archivo.noencontrado" ; 
	
	// Constantess para envio de correo 
	public static final String REMITENTE = "remitente";
	public static final String DESTINATARIOS = "destinatarios"; 

	// Constantes generales
	public static final String SIN_DATOS = "";
	public static final String CADENA_VACIA = "";
	public static final String ESPACIO = " ";
	public static final String CADENA_PUNTO = ".";
	public static final String CONSULTAR_ACTIVOS_SP = "00044";
	public static final boolean FALSE = false;
	public static final String DATO_HTML_VALIDAR = "</style>";
	public static final String HTML_VACIO = "<p>Sin datos en html</p>";
	public static final String COINCIDIR_DIGITO = "[^\\d]";

	/**
	 * Carpeta Alnova.
	 */
	public static final String CARPETA_ALNOVA = "ReporteriaAlnovaCampanias";

	// Archivo de configuracion del entorno DEV
	// public static final String PROPERTIES_ADMIN =
	// public static final String PROPERTIES_ADMIN =

	public static final String PROPERTIES_ADMIN = "SRVSisCentCaptacion_des.properties";
	// Archivo de configuración del entorno PROD
	// public static final String PROPERTIES_ADMIN =
	public static final String JBOSSDIRECTORIO = "jboss.server.base.dir";
	// Configuracion para JBOSS
	public static final String RUTA_DIRECTORIO_SERVIDOR = JBOSSDIRECTORIO;
	/**
	 * url jboss
	 */
	public static final String JBOSS_SERVER_BASE_DIR = System.getProperty(JBOSSDIRECTORIO);
	/**
	 * dir para logs jboss
	 */
	public static final String JBOSS_SERVER_LOG_DIR = System.getProperty("jboss.server.log.dir");
	/**
	 * Carpeta base para Jboss alnova
	 */
	public static final String JBOSS_SERVER_CARPETA_ALNOVA = JBOSS_SERVER_BASE_DIR + File.separator + CARPETA_ALNOVA;

	public static final String ERROR_OBTENER_PROPIEDAD = "No fue posible obtener la propiedad.";
	public static final String ERROR_PROPERTIES = "No fue posible cargar el archivo de propiedades para la aplicacion";

	// Valor por default en datos de salida
	public static final String TIPO_ESTATUS_EXITOSO = "EXITO";
	public static final String TIPO_ESTATUS_INFO = "INFORMATIVO";
	public static final String TIPO_ESTATUS_ERROR = "ERROR";

	// Propiedades para trabajar con objetos de BD
	public static final String CADENA_CONEXION_BD = "CADENA_CONEXION_BD";
	public static final String USUARIO_BD = "USUARIO_BD";
	public static final String CONTRASENIA_BD = "CONTRASENIA_BD";
	public static final String DESCRIPCION_OBJETO = "DESCRIPCION_OBJETO";
	public static final String DESCRIPCION_TABLA = "DESCRIPCION_TABLA";
	public static final String DEFINICION_SP = "DEFINICION_SP";
	public static final String DEFINICION_SP_AUX = "DEFINICION_SP_AUX";

	public static final String CODIGO_ERROR_DEFAULT = "ERR0000";

	// Nomenclatura de las secciones en el archivo de properties
	public static final String PROPERTIES_SECCION_CONFIGURACION = "configuracion";
	public static final String PROPERTIES_SECCION_BASE_DATOS = "basedatos";
	public static final String FORMATO_UTF = "UTF-8";

	/*
	 * Constantes de unificados
	 */

	public static final String MENSAJE_SESION_CADUCADA = "Sesion caducada por inactividad.";
	public static final String CURSOR_RCL_RESULTADO = "RCL_RESULTADO";
	public static final String CURSOR_RCL_RESULTADO2 = "RCL_RESULTADO2";

	/**
	 * Mensajes predefinidos para el cuerpo de respuesta de SP.
	 */
	public static final String PA_CODIGOOPERACION = "PA_CODIGOOPERACION";
	public static final String PA_TIPOMENSAJE = "PA_TIPOMENSAJE";
	public static final String PA_MENSAJE = "PA_MENSAJE";
	public static final String PA_DETALLEMENSAJE = "PA_DETALLEMENSAJE";
	public static final String PA_RESULTADO = "PA_RESULTADO";

	// Nomenclatura de las configuraciones en archivo properties
	public static final String PROPERTIES_SECCION_PARAMETRO = "parametro";
	public static final String BASE_DATOS = "base.datos";
	public static final String JWT = "jwt";
	public static final String APLICACION = "web";
	public static final String NOMBRE_APP = "SRVSisCentCaptacion";
	public static final String OPCION_REGISTRO_LOG = "opcionLog";

	public static final String TIPO_MENSAJE_INFO = "INFO";

	// Configuración para JWT en el archivo de properties
	public static final String LLAVE = "secret";
	public static final String DURACION_TOKEN = "token.expiracion.milisegundos";
	public static final String USERS = "usuarios";

	//Reporte Excel Beneficio Redimido 
	// cabecera actualizacion
	public static final String CABECERA_BENEFICIO_REDIMIDO = "Beneficio Redimido Cuenta de Nómina "; 
	
	private ConstantesNomina() {
		// Metodo con fines de sonar.
	}

}
