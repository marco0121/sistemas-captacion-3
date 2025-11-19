package com.baz.captacion.jobs.portabilidad.respuesta.utils;

public class Constantes {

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
	public static final int DIEZ = 10;
	public static final int ONCE = 11;
	public static final double MIL = 1000.0;

	public static final String DIR_CONFIG_BASE = "jboss.server.base.dir";
	public static final String SECCION_PROYECTO_REPORTE = "carga.solicitudes.portabilidad"; 
	public static final String PROPERTIES_SECCION_BASE_DATOS = "basedatos";
	public static final String DESCRIPCION_OBJETO = "DESCRIPCION_OBJETO";
	public static final String DESCRIPCION_TABLA = "DESCRIPCION_TABLA";
	public static final String DEFINICION_SP = "DEFINICION_SP";
	public static final String CONEXIONBD_PARAMETROS = "006_0002";
	public static final String USUARIOBD_PARAMETROS = "006_0003";
	public static final String CONTRASENIABD_PARAMETROS = "006_0004";
	public static final String CONEXIONBD = "005_0002";
	public static final String USUARIOBD = "005_0003";
	public static final String CONTRASENIABD = "005_0004";

	public static final String TIPO_ESTATUS_ERROR = "ERROR";

	// Clave de SP para truncar tabla.
	public static final String SP_00001 = "00011";
	// Clave de SP para cargar tt.
	public static final String SP_00002 = "00012";
	// Clave de SP para enviar de TT a TA.
	public static final String SP_00003 = "00013";
	// Clave de SP para enviar de TT a TA.
	public static final String SP_00004 = "00014";
	// Clave de SP para actualizar de TT a TA.
	public static final String SP_00005 = "00015";

	// Seccion KAFKA
	public static final String SECCION_KAFKA = "apache.kafka"; 
	public static final String BROKERS = "brokers"; 
	public static final String CLIENTID = "clientId"; 
	public static final String GROUPID = "groupId"; 

	private Constantes() {
		super();
	}

}
