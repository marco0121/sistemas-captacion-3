package com.baz.captacion.jobs.cuentasnomina.helper;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;

import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.helper.MailHelper;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.cuentasnomina.utilidades.ConstantesNomina;
import com.baz.captacion.jobs.unificacionalnova.utilidades.UtilidadesUnificacionPortabilidad;

public final class ProcesarArchivoHelper {

	// Pattern con fines de sonar.
	private static final Pattern DIGIT_PATTERN = Pattern.compile(ConstantesNomina.COINCIDIR_DIGITO);
	
	private ProcesarArchivoHelper() {
		// Metodo con fines de sonar,
	}

	/**
	 * 
	 * @param seccionProyecto     Nombre de la seccion o prefijo a manejar en el
	 *                            properties para el nuevo proyecto
	 * @param descripcionObjetoBd Nombre del objeto de BD
	 * @param descripcionTablaBd  Nombre de la tabla anidada de BD
	 * @param claveSp             Clave del SP
	 * @param claveSpAux          Clave de un segundo SP en caso de ser requerido.
	 * @return
	 */
	public static Map<String, String> obtenerPropiedadesBd(String seccionDefinicionObjetos, String descripcionObjetoBd,
			String descripcionTablaBd, String claveSp, String seccionCredencialesBD) {

		Map<String, String> mapPropiedades = new HashMap<>();
		Propiedades propiedades = new Propiedades();

		// Cadena de conexion
		String cadenaConexionOracle = String
				.valueOf(propiedades.obtenValorParametro(seccionCredencialesBD, ConstantesNomina.CADENA_CONEXION_BD));
		// Usuario de BD
		String usrBd = String
				.valueOf(propiedades.obtenValorParametro(seccionCredencialesBD, ConstantesNomina.USUARIO_BD));
		// Contrasenia de BD
		String contraBd = String
				.valueOf(propiedades.obtenValorParametro(seccionCredencialesBD, ConstantesNomina.CONTRASENIA_BD));

		// Obtener el nombre del tipo objeto en el properties
		String objectTypeName = String
				.valueOf(propiedades.obtenValorParametro(seccionDefinicionObjetos, descripcionObjetoBd));
		// Obtener el nombre de la tabla anidada en el properties
		String nestedTableTypeName = String
				.valueOf(propiedades.obtenValorParametro(seccionDefinicionObjetos, descripcionTablaBd));
		// Obtener la definicion del SP en el properties
		String cadenaDefinicionSp = String
				.valueOf(propiedades.obtenValorParametro(ConstantesNomina.PROPERTIES_SECCION_BASE_DATOS, claveSp));
		// Parametros encontrados en el properties
		mapPropiedades.put(ConstantesNomina.CADENA_CONEXION_BD, cadenaConexionOracle.trim());
		mapPropiedades.put(ConstantesNomina.USUARIO_BD, usrBd.trim());
		mapPropiedades.put(ConstantesNomina.CONTRASENIA_BD, contraBd.trim());
		mapPropiedades.put(ConstantesNomina.DESCRIPCION_OBJETO, objectTypeName.trim());
		mapPropiedades.put(ConstantesNomina.DESCRIPCION_TABLA, nestedTableTypeName.trim());
		mapPropiedades.put(ConstantesNomina.DEFINICION_SP, cadenaDefinicionSp.trim());

		// Devolver el mapa con los valores obtenidos
		return mapPropiedades;
	}

	/**
	 * Metodo para validar la existencia del archivo a procesar. 
	 * @param nombreArchivo
	 * @return
	 */
	public static boolean existeArchivo(String nombreArchivo) {
		Path path = Paths.get(nombreArchivo);
		return Files.exists(path);
	}
	
	/**
	 * Metodo para cargar en BufferedReader un archivo
	 * 
	 * @param nombreArchivo
	 * @return
	 */
	public static BufferedReader leerArchivo(String nombreArchivo) {
		// Inicializar instancia de BufferedReader
		BufferedReader bufferedReader = null;

		try {
			// Crear instancia de BufferedReader
			bufferedReader = new BufferedReader(
					new InputStreamReader(new FileInputStream(nombreArchivo), StandardCharsets.UTF_8));
		} 
		catch (IOException ioex) {
			// Agregar el error en el log
			// Mensaje
			String mensaje = "Ocurrio un problema al leer el archivo: " + nombreArchivo + ", " + ioex;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}

		// Devolver instancia de BufferedReader
		return bufferedReader;
	}

	/**
	 * Metodo que obtiene el numero de lineas que tiene el archivo cargado.
	 * 
	 * @param nombreArchivo
	 * @return
	 */
	public static Long obtenerNumeroDeLineas(String nombreArchivo) {

		// Inicializar el número de lineas del archivo en 0
		Long numeroDeLineas = 0L;
		try (BufferedReader bufferedReader = new BufferedReader(
				new InputStreamReader(new FileInputStream(nombreArchivo), StandardCharsets.UTF_8))) {
			// Numero de lineas del archivo
			numeroDeLineas = bufferedReader.lines().count();
		} 
		catch (IOException e) {
			// Agregar el error en el log
			// Mensaje
			String mensaje = "No fue posible obtener el número de lineas del archivo " + nombreArchivo + ", " + e;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}

		// Devolver numero de lineas
		return numeroDeLineas;
	}

	/**
	 * Metodo para cerrar BufferedReader
	 * 
	 * @param bufferedReader
	 */
	public static void cerrarBufferedReader(BufferedReader bufferedReader) {
		if (bufferedReader != null) {
			try {
				// Cerrar BufferedReader
				bufferedReader.close();
			} 
			catch (IOException e) {
				// Agregar el error en el log
				// Mensaje
				String mensaje = "No fue posible cerrar el BufferedReader. " + e;
				UtilidadesCommons.escribirMensajeEnLog(mensaje);
			}
		}
	}

	//
	/**
	 * Obtener una lista con las lineas de corte para poder determinar en que línea
	 * de lectura del archivo se tiene que enviar el bloque procesado al SP.
	 * 
	 * @param numeroDeLineas
	 * @param tamanioBloque
	 * @return
	 */
	public static List<Long> obtenerLineasDeCorte(Long numeroDeLineas, Long tamanioBloque) {

		// Lista con la líneas de corte
		List<Long> listaLineasDeCorte = new ArrayList<>();
		// Resultado de la división.
		Double resultDivision = numeroDeLineas / tamanioBloque.doubleValue();
		// Número de bloques redondeado hacia arriba
		Double numeroDeBloques = Math.ceil(resultDivision);
		// Linea de la partición.
		Long lineaParticion = tamanioBloque;
		// Contador de bloques
		int contadorBloques = ConstantesCommons.NUMERO.UNO;

		// Iterar sobre el numero de bloques para determinar la longitud de los bloques
		while (contadorBloques <= numeroDeBloques.intValue()) {
			if ((numeroDeLineas - tamanioBloque) < ConstantesCommons.NUMERO.CERO
					&& contadorBloques == ConstantesCommons.NUMERO.UNO) {
				// Linea de la partición
				lineaParticion = numeroDeLineas - ConstantesCommons.NUMERO.UNO;
				// Agregar a la lista las lineas de corte
				listaLineasDeCorte.add(numeroDeLineas - ConstantesCommons.NUMERO.UNO);
			} 
			else {
				if (contadorBloques == ConstantesCommons.NUMERO.UNO) {
					// Si es el primer bloque
					lineaParticion = (tamanioBloque - ConstantesCommons.NUMERO.UNO);
					// Agregar linea de la particion.
					listaLineasDeCorte.add(lineaParticion);
					lineaParticion += tamanioBloque;
				} 
				else {
					// Validar si es ultimo corte
					Long lineaCorte = validarSiEsUltimoCorte(numeroDeLineas, tamanioBloque, lineaParticion,
							contadorBloques, numeroDeBloques);
					listaLineasDeCorte.add(lineaCorte);
					lineaParticion += tamanioBloque;
				}
			}

			contadorBloques++;
		}
		// Devolver lista con las lineas de corte
		return listaLineasDeCorte;
	}

	/**
	 * Metodo para validar si es el último corte
	 * 
	 * @param numeroDeLineas
	 * @param tamanioBloque
	 * @param lineaParticion
	 * @param contadorBloques
	 * @param numeroDeBloques
	 * @return
	 */
	public static Long validarSiEsUltimoCorte(Long numeroDeLineas, Long tamanioBloque, Long lineaParticion,
			int contadorBloques, Double numeroDeBloques) {

		// Linea de corte
		Long lineaDeCorte = null;
		// Revisar validacion
		if ((numeroDeLineas - lineaParticion) < tamanioBloque && contadorBloques == numeroDeBloques) {
			// Linea de corte
			lineaDeCorte = numeroDeLineas - ConstantesCommons.NUMERO.UNO;
		} 
		else {
			// Linea de corte
			lineaDeCorte = lineaParticion;
		}

		// Devolver linea de corte
		return lineaDeCorte;
	}

	/**
	 * Metodo para obtener la longitud de los bloques a procesar
	 * 
	 * @param numeroDeLineas
	 * @param tamanioBloque
	 * @return
	 */
	public static List<Long> obtenerLongitudBloques(Long numeroDeLineas, Long tamanioBloque) {

		if (numeroDeLineas == null || tamanioBloque == null || tamanioBloque <= 0) {
			throw new IllegalArgumentException("Número de líneas y tamaño del bloque deben ser positivos.");
		}

		double resultDivision = numeroDeLineas / tamanioBloque.doubleValue();
		int numeroDeBloques = (int) Math.ceil(resultDivision);
		int contadorBloques = 1;
		List<Long> listaLongitudBloques = new ArrayList<>();

		while (contadorBloques <= numeroDeBloques) {
			if (contadorBloques == numeroDeBloques) {
				numeroDeBloques = numeroDeBloques - 1;
				long ultimoBloque= tamanioBloque * numeroDeBloques;
				Long tamanioBloqueAux = numeroDeLineas - ultimoBloque; 
				listaLongitudBloques.add(tamanioBloqueAux);
			} 
			else {
				listaLongitudBloques.add(tamanioBloque);
			}
			contadorBloques++;
		}
		return listaLongitudBloques;
	}

	/**
	 * Metodo que crea un arreglo de Objetos con la información del participante.
	 * 
	 * @param linea    Linea del archivo que contiene la información del
	 *                 participante separado por pipes ("|")
	 * @param longitud Longitud con el que se va a inicializar el arreglo de
	 *                 objetos.
	 * @return
	 */

	public static Object[] crearArregloDeObjetos(String linea, int longitud) {

		// Crear un arreglo con la información del participante
		String[] dataLineaParticipante = linea.split("\\|");

		// Arreglo de objetos
		Object[] arregloDeObjetos = new Object[longitud];

		// En posicion 0 se encuentra el pais_cu
		String paiscu = dataLineaParticipante[ConstantesCommons.NUMERO.CERO].trim();
		int pais = parseInt(paiscu);
		arregloDeObjetos[ConstantesCommons.NUMERO.CERO] = pais;

		// En posicion 1 se encuentra el canal_cu
		String canalcu = dataLineaParticipante[ConstantesCommons.NUMERO.UNO].trim();
		int canal = parseInt(canalcu);
		arregloDeObjetos[ConstantesCommons.NUMERO.UNO] = canal;

		// En posicion 2 se encuentra la sucursal_cu
		String sucursalcu = dataLineaParticipante[ConstantesCommons.NUMERO.DOS].trim();
		arregloDeObjetos[ConstantesCommons.NUMERO.DOS] = sucursalcu;

		// En posicion 3 se encuentra el folio_cu
		String foliocu = dataLineaParticipante[ConstantesCommons.NUMERO.TRES].trim();
		arregloDeObjetos[ConstantesCommons.NUMERO.TRES] = foliocu;

		// En posicion 4 se encuentra el id_alnova
		String alnova = dataLineaParticipante[ConstantesCommons.NUMERO.CUATRO].trim();
		arregloDeObjetos[ConstantesCommons.NUMERO.CUATRO] = alnova;

		// En posicion 5 se encuentra la razon_social
		String razonsocial = dataLineaParticipante[ConstantesCommons.NUMERO.CINCO].trim();
		arregloDeObjetos[ConstantesCommons.NUMERO.CINCO] = razonsocial;

		// En posicion 6 se encuentra la marca_segmento
		String marcasegmento = dataLineaParticipante[ConstantesCommons.NUMERO.SEIS].trim();
		int msegmento = parseInt(marcasegmento);
		arregloDeObjetos[ConstantesCommons.NUMERO.SEIS] = msegmento;

		// En posicion 7 se encuentra la descripcion_segmento
		String descripcion = dataLineaParticipante[ConstantesCommons.NUMERO.SIETE].trim();
		arregloDeObjetos[ConstantesCommons.NUMERO.SIETE] = descripcion;

		// En posicion 8 se encuentra la cuenta.
		String cuenta = dataLineaParticipante[ConstantesCommons.NUMERO.OCHO].trim();
		arregloDeObjetos[ConstantesCommons.NUMERO.OCHO] = cuenta;

		// En posicion 9 se encuentra la cuenta.
		String idCore = dataLineaParticipante[ConstantesCommons.NUMERO.NUEVE].trim();
		arregloDeObjetos[ConstantesCommons.NUMERO.NUEVE] = idCore;

		// En posicion 10 se encuentra la cuenta.
		String tipoBanca = dataLineaParticipante[ConstantesCommons.DIEZ].trim();
		arregloDeObjetos[ConstantesCommons.DIEZ] = tipoBanca;

		// En posicion 11 se encuentra la cuenta.
		String tipoCliente = dataLineaParticipante[ConstantesCommons.ONCE].trim();
		arregloDeObjetos[ConstantesCommons.ONCE] = tipoCliente;

		// En posicion 12 se encuentra la cuenta.
		String tipoEmpresa = dataLineaParticipante[ConstantesCommons.DOCE].trim();
		arregloDeObjetos[ConstantesCommons.DOCE] = tipoEmpresa;

		// En posicion 13 se encuentra la cuenta.
		String relacionEmpresarial = dataLineaParticipante[ConstantesCommons.TRECE].trim();
		arregloDeObjetos[ConstantesCommons.TRECE] = relacionEmpresarial;

		// Devolver arreglo de objetos
		return arregloDeObjetos;
	}

	/**
	 * Parsear cadena a numero entero.
	 * 
	 * @param cadena
	 * @return
	 */
	public static int parseInt(String cadena) {
		// Valor por defecto es 0
		int valorEntero = 0;
		// Obtener solo dígitos numéricos
		cadena = obtenerCaracteresNumericos(cadena);
		// Validar si la cadena no es vacía.
		if (!cadena.isEmpty()) {
			// Parsear cadena numerica a int
			valorEntero = Integer.parseInt(cadena);
		}
		// Devolver el valor int de la cadena
		return valorEntero;
	}

	/**
	 * Metodo que permite eliminar caracteres y dejar solo los dígitos en una
	 * cadena.
	 * 
	 * @param cadena
	 * @return
	 */
	public static String obtenerCaracteresNumericos(String cadena) {

		if (cadena != null) {
			// Realizar el replace siempre y cuando la cadena no sea null
			cadena = DIGIT_PATTERN.matcher(cadena).replaceAll(ConstantesCommons.CADENA_VACIA);
		} 
		else {
			// Si la cadena es null, lo convertirmos a cadena vacia
			cadena = ConstantesCommons.CADENA_VACIA;
		}
		// Devolver cadena numerica o cadena vacia
		return cadena;
	}
}
