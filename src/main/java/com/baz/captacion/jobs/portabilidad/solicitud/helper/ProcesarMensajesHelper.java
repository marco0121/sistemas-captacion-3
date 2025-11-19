package com.baz.captacion.jobs.portabilidad.solicitud.helper;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;

import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.portabilidad.solicitud.utils.Constantes;

public class ProcesarMensajesHelper {

	/**
	 * 
	 * Descripcion del metodo: Constructor vacio para instanciar la clase
	 * 
	 */
	private ProcesarMensajesHelper() {
		super();
	}

	/**
	 * 
	 * Descripcion del metodo: Crea un Map con los datos de conexion del properties
	 * 
	 * @author 10050796
	 * 
	 * @param seccionDefinicionObjeto : String
	 * @param descripcionObjetoBd : String
	 * @param descripcionTablaBd : String
	 * @param claveSp : String
	 * @param seccionCredencialesBD : String
	 * 
	 * @return Map<String, String>
	 * 
	 */
	public static Map<String, String> obtenerPropiedadesBd(String seccionDefinicionObjetos, String descripcionObjetoBd,
			String descripcionTablaBd, String claveSp, String seccionCredencialesBD) {
		Map<String, String> mapPropiedades = new HashMap<>(); 
		Propiedades propiedades = new Propiedades(); 
		// Cadena de conexion
		String cadenaConexionOracle = String 
				.valueOf(propiedades.obtenValorParametro(seccionCredencialesBD, Constantes.CONEXIONBD));
		// Usuario de BD
		String usrBd = String
				.valueOf(propiedades.obtenValorParametro(seccionCredencialesBD, Constantes.USUARIOBD));
		// Contrasenia de BD
		String contraBd = String
				.valueOf(propiedades.obtenValorParametro(seccionCredencialesBD, Constantes.CONTRASENIABD));
		// Obtener el nombre del tipo objeto en el properties
		String objectTypeName = String
				.valueOf(propiedades.obtenValorParametro(seccionDefinicionObjetos, descripcionObjetoBd));
		// Obtener el nombre de la tabla anidada en el properties
		String nestedTableTypeName = String
				.valueOf(propiedades.obtenValorParametro(seccionDefinicionObjetos, descripcionTablaBd));
		// Obtener la definicion del SP en el properties
		String cadenaDefinicionSp = String
				.valueOf(propiedades.obtenValorParametro(Constantes.PROPERTIES_SECCION_BASE_DATOS, claveSp));
		// Parametros encontrados en el properties
		mapPropiedades.put(Constantes.CONEXIONBD, cadenaConexionOracle.trim());
		mapPropiedades.put(Constantes.USUARIOBD, usrBd.trim());
		mapPropiedades.put(Constantes.CONTRASENIABD, contraBd.trim());
		mapPropiedades.put(Constantes.DESCRIPCION_OBJETO, objectTypeName.trim());
		mapPropiedades.put(Constantes.DESCRIPCION_TABLA, nestedTableTypeName.trim());
		mapPropiedades.put(Constantes.DEFINICION_SP, cadenaDefinicionSp.trim());
		return mapPropiedades;
	}

	public static Object[] crearArregloDeObjetosConsumer(String linea, int longitud) {

		// Crear un arreglo con la información del participante
		String[] dataLinea = linea.split("\\|");

		// Arreglo de objetos
		Object[] arregloDeObjetos = new Object[longitud];

		// En posicion 0 se encuentra FC_SUCURSAL
		String datoUno = dataLinea[Constantes.CERO].trim();
		arregloDeObjetos[Constantes.CERO] = esNulo(datoUno);

		// En posicion 1 se encuentra FC_ASESOR 
		String datoDos = dataLinea[Constantes.UNO].trim();
		arregloDeObjetos[Constantes.UNO] = esNulo(datoDos);

		// En posicion 2 se encuentra FC_FOLIO
		String datoTres = dataLinea[Constantes.DOS].trim();
		arregloDeObjetos[Constantes.DOS] = esNulo(datoTres);

		// En posicion 3 se encuentra FC_NOMBRE_COMPLETO
		String datoCuatro = dataLinea[Constantes.TRES].trim();
		arregloDeObjetos[Constantes.TRES] = esNulo(datoCuatro);

		// En posicion 4 se encuentra FC_CURP
		String datoCinco = dataLinea[Constantes.CUATRO].trim();
		arregloDeObjetos[Constantes.CUATRO] = esNulo(datoCinco);

		// En posicion 5 se encuentra FC_RFC
		String datoSeis = dataLinea[Constantes.CINCO].trim();
		arregloDeObjetos[Constantes.CINCO] = esNulo(datoSeis);

		// En posicion 6 se encuentra FD_SOLICITUD_PORTA
		String datoSiete = dataLinea[Constantes.SEIS].trim();
		arregloDeObjetos[Constantes.SEIS] = formatearfechaConsumer(datoSiete);

		// En posicion 7 se encuentra FC_ESTATUS_PORTA
		String datoOcho = dataLinea[Constantes.SIETE].trim();
		arregloDeObjetos[Constantes.SIETE] = esNulo(datoOcho);

		// En posicion 8 se encuentra FD_FECHA_RESPUESTA
		String datoNueve = dataLinea[Constantes.OCHO].trim();
		arregloDeObjetos[Constantes.OCHO] = formatearfechaConsumer(datoNueve);

		// En posicion 9 se encuentra FC_CANAL_OPERACION
		String datoDiez = dataLinea[Constantes.NUEVE].trim();
		arregloDeObjetos[Constantes.NUEVE] = esNulo(datoDiez);
		
		// En posicion 10 se encuentra FI_STATUS 
		String datoOnce = dataLinea[Constantes.DIEZ].trim();
		arregloDeObjetos[Constantes.DIEZ] = esNulo(datoOnce);
		return arregloDeObjetos;
	}

	private static String esNulo (String cadena) {
		if (cadena == null) {
			return "";
		}
		else {
			return cadena;
		}

	}

	private static String formatearfechaConsumer(String cadena) {
		if (cadena == null || cadena.isEmpty()) {
			// Retorna una cadena vacía si la cadena de entrada está vacía o es nula
			return ""; 
		}
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
		DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		try {
			LocalDate fecha = LocalDate.parse(cadena, inputFormatter);
			return fecha.format(outputFormatter);
		} 
		catch (DateTimeParseException e) {
			return "";
		}
	}

}
