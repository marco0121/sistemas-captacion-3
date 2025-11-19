package com.baz.captacion.jobs.cuentasnomina.utilidades;

import java.sql.Array;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Struct;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;

import oracle.jdbc.OracleConnection;

/**
 * Clase UtilidadesBD
 * 
 * Contiene los metodos para trabajar con una conexión independiente de BD.
 *
 * @author Javier Mendoza Leon 
 * @version 0.0.1
 *
 */
public final class UtilidadesBD {

	/**
	 * Constructor por defecto sin parametros
	 */
	UtilidadesBD() {
		// Constructor por defecto sin parametros
	}

	/**
	 * Metodo que obtiene una conexion a la base de datos
	 * 
	 * @param cadenaConexionOracle Cadena de conexion
	 * @param usr                  Usuario de la BD
	 * @param contra               Password de la BD
	 * @return
	 * @throws SQLException
	 */
	public static Connection obtenerConexionBd(String cadenaConexionOracle, String usr, String contra)
			throws SQLException {

		return DriverManager.getConnection(cadenaConexionOracle.trim(), usr.trim(), contra.trim());

	}

	/**
	 * Metodo que cierra la conexion a la base de datos
	 * 
	 * @param conexionBd Conexion viva de la base de datos
	 * @param solicitud
	 * @param trama
	 */
	public static void cerrarConexionBd(Connection conexionBd,	String mensajeErrUsuario) {
		try {
			// Validar que la instancia de Connection no sea null
			if (conexionBd != null) {
				conexionBd.close();
			}
		}
		catch (SQLException e) {
			// Mensaje para identificar el error
			String detalleMensaje = "No fue posible cerrar la conexión a la base de datos. ";

			// Escribir error en el log
			UtilidadesCommons.escribirMensajeEnLog(detalleMensaje + mensajeErrUsuario + e); 
		}
	}

	/**
	 * Metodo que crea el SQL Array en base al nombre de la tabla anidada que se
	 * encuentra definida en BD y la conexion viva de la BD
	 * 
	 * @param conexionBd    Conexion viva a la BD
	 * @param arregloStruct Arreglo de Objetos Struct SQL
	 * @return Devuelve un SQL Array
	 * @throws SQLException
	 */
	public static Array crearSqlArray(Connection conexionBd, Struct[] arregloObjetosStruct,
			String nombreTipoTablaAnidada) throws SQLException {

		return ((OracleConnection) conexionBd).createOracleArray(nombreTipoTablaAnidada, arregloObjetosStruct);
	}

	/**
	 * Metodo que se encarga de cerrar la instancia de CallableStatement
	 * 
	 * @param cs        Instancia de CallableStatement
	 * @param solicitud
	 * @param trama
	 */
	public static void cerrarCallableStatement(CallableStatement cs, String mensajeErrUsuario) {
	
		try {
			// Validar que la instancia de CallableStatement no sea null
			if (cs != null) {
				cs.close();
			}
		} 
		catch (SQLException e) {
			// Mensaje para identificar el error
			String detalleMensaje = "No fue posible cerrar la instancia CallableStatement. ";
			// Escribir el error en el log
			UtilidadesCommons.escribirMensajeEnLog(detalleMensaje + mensajeErrUsuario + e); 
		}
	}
}
