package com.baz.captacion.jobs.cuentasnomina.cntrl;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Array;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Struct;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.cuentasnomina.utilidades.EntResponseBD;
import com.baz.captacion.jobs.cuentasnomina.utilidades.Utilidades;
import com.baz.captacion.jobs.cuentasnomina.dao.PortabilidadNominaDao;
import com.baz.captacion.jobs.cuentasnomina.helper.EnvioCorreoHelper;
import com.baz.captacion.jobs.cuentasnomina.helper.ProcesarArchivoHelper;
import com.baz.captacion.jobs.cuentasnomina.utilidades.ConstantesNomina;
import com.baz.captacion.jobs.cuentasnomina.utilidades.UtilidadesBD;
import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;

/**
 * 
 * @author Javier Mendoza Leon
 *
 */
public final class CuentasNominaController {

	// Seccion del proyecto en el properties
	private static final String SECCION_PROYECTO = "promocion.cuentasnomina";
	private static final String MSG_ERR_USUARIO = "Ocurrió un problema al cargar el archivo de las cuentas de nomina.";
	/**
	 * Contructor vacio.
	 */
	CuentasNominaController() {
		//Metodo con fines de sonar.
	}

	/**
	 * Metodo que llama al sp para truncar la tabla.
	 * @param claveSp
	 */
	public static void truncarTablaNomina(String claveSp) {
		//
		String mensaje = "Entrando a truncarTablaNomina ...";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Truncar la tabla
		Response response = PortabilidadNominaDao.truncarTabla(claveSp);
		// Agregar mensaje a log en consola
		mensaje = "Regresando a truncarTablaNomina con codigo de operacion: " + response.getCodigoOperacion();
		UtilidadesCommons.escribirMensajeEnLog(mensaje); 
		UtilidadesCommons.escribirMensajeEnLog("" + response);  
		// Verificar que responda el sp con exito
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			// Crear mensaje a log en conola
			mensaje = "Tabla truncada exitosamente.";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}
		else {
			// Crear mensaje a log en conola
			UtilidadesCommons.escribirMensajeEnLog("No se pudo truncar la tabla: " + response);
		}
	}

	/**
	 * Metodo que procesa el archivo de cuentas nomina
	 * @param claveSp
	 */
	public static void procesarArchivo(String claveSp) {
		String mensaje = "";
		// Formato de la fecha que aparece en el nombre del archivo
		DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
	    // Obtener la fecha actual
		String fechaActual = LocalDate.now().format(dateFormatter);
		// Carga del archivo de properties
		Propiedades properties = new Propiedades();  
		String carpetaArchivo = properties.obtenValorParametro
				(ConstantesNomina.SECCION_PROYECTO_NOMINA, ConstantesNomina.RUTA_ARCHIVO);
		carpetaArchivo = carpetaArchivo.replace("/", File.separator);
	    // Generar el nombre del archivo con la fecha actual
		String nombreArchivo = properties.obtenValorParametro 
				(ConstantesNomina.SECCION_PROYECTO_NOMINA, ConstantesNomina.NOMBRE_ARCHIVO) + fechaActual + ".txt";
		// Path absoluto del archivo a buscar 
		String rutaAbsolutaArchivo = System.getProperty(ConstantesCommons.DIR_CONFIG_BASE)
				 + carpetaArchivo +  nombreArchivo;  
		// Validar si el archivo existe
		if (ProcesarArchivoHelper.existeArchivo(rutaAbsolutaArchivo)) {
			UtilidadesCommons.escribirMensajeEnLog( "Archivo encontado: " + nombreArchivo); 
		} 
		else {
			mensaje = "Archivo a procesar no encontrado. ";
			UtilidadesCommons.escribirMensajeEnLog(mensaje); 
			return; 
		}
		// Obtener configuracion del properties
		Map<String, String> mapaPropiedadesBd = ProcesarArchivoHelper.obtenerPropiedadesBd(SECCION_PROYECTO,
				ConstantesNomina.DESCRIPCION_OBJETO, ConstantesNomina.DESCRIPCION_TABLA, claveSp,
				ConstantesNomina.PROPERTIES_SECCION_BASE_DATOS + ".core");
		// Inicilizar response 
		Response response = null;
		// Validar el mapa
		response = Utilidades.validarMap(mapaPropiedadesBd, MSG_ERR_USUARIO);
		// Inicializar conexion a la BD
		Connection conexionBd = null;
	
		// Validar el codigo de operacion de la validacion del mapa
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.CERO) {
			// Se escribe error en el log
			UtilidadesCommons.escribirMensajeEnLog("Ocurrio un problema al obtener las propiedades."); 
		} 
		else {
			// Conexion a base de datos
			try {
				// Conectar a la BD
				conexionBd = UtilidadesBD.obtenerConexionBd(mapaPropiedadesBd.get
						(ConstantesNomina.CADENA_CONEXION_BD),mapaPropiedadesBd.get(ConstantesNomina.USUARIO_BD),
						mapaPropiedadesBd.get(ConstantesNomina.CONTRASENIA_BD));

			} 
			catch (SQLException e) {
				// Cerrar la conexion a la BD
				UtilidadesBD.cerrarConexionBd(conexionBd, MSG_ERR_USUARIO);
				// Agregar el error en el log
				String msgException = Utilidades.getMessageException(e);
				// Se escribe error en el log
				UtilidadesCommons.escribirMensajeEnLog("Ocurrió un problema al intentar conectar a la base de datos. " 
						+ msgException);  
			}
		}

		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			try {
				if (conexionBd != null && mapaPropiedadesBd.get(ConstantesNomina.DESCRIPCION_OBJETO) != null) {

					leerArchivoPorBloques(nombreArchivo, rutaAbsolutaArchivo, conexionBd, 
					mapaPropiedadesBd.get(ConstantesNomina.DESCRIPCION_OBJETO), mapaPropiedadesBd);
				} 
				else {
					// Manejar el caso en que alguno de los parámetros sea null  					
					UtilidadesCommons.escribirMensajeEnLog("Uno o más parámetros son null");  
				}

			}  
			catch (SQLException e) {
				// Cerrar la conexion a la BD
				UtilidadesBD.cerrarConexionBd(conexionBd, MSG_ERR_USUARIO);
				// Agregar el error en el log
				String msgException = Utilidades.getMessageException(e);
				// Se escribe error en el log
				UtilidadesCommons.escribirMensajeEnLog("Ocurrió un problema al procesar el archivo de "
						+ "los clientes participantes." + msgException);  
			}
			
		}  
		else {
			// Se escribe error en el log
			UtilidadesCommons.escribirMensajeEnLog("Error al conectar a BD. ");  
		}
	}

	/**
	 * Procesa el archivo por bloques para realizar su insercion en BD
	 * @param nombreArchivo
	 * @param conexionBd 
	 * @param nombreTipoObjetoBd 
	 * @param mapaPropiedadesBd
	 * @param SQLException 
	 * 
	 */
	public static void leerArchivoPorBloques(String nombreArchivo, String rutaArchivo, 
			Connection conexionBd, String nombreTipoObjetoBd,
			Map<String, String> mapaPropiedadesBd) throws SQLException {
 
		String mensaje = "";
		BufferedReader bufferedReader = null;

		try {
			// Inicializar BufferedReader y contar líneas
			bufferedReader = ProcesarArchivoHelper.leerArchivo(rutaArchivo);
			Long numeroTotalDeLineas = ProcesarArchivoHelper.obtenerNumeroDeLineas(rutaArchivo) - 1;
			mensaje = "Numero de lineas a procesar " + numeroTotalDeLineas;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);

			// Procesar archivo en bloques
			procesarArchivoEnBloques(nombreArchivo, bufferedReader, numeroTotalDeLineas, 
					conexionBd, nombreTipoObjetoBd, mapaPropiedadesBd);

			mensaje = "Finaliza lectura del archivo de cuentas Nomina";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);

		} 
		catch (IOException e) {
			// Agregar el error en el log
			String msgException = Utilidades.getMessageException(e);
			UtilidadesCommons.escribirMensajeEnLog("Ocurrió un problema en la lectura del archivo. " 
					+ msgException);
		} 
		finally {
			// Cerrar recursos
			UtilidadesBD.cerrarConexionBd(conexionBd, MSG_ERR_USUARIO);
			ProcesarArchivoHelper.cerrarBufferedReader(bufferedReader);
			UtilidadesCommons.escribirMensajeEnLog("Conexion BD y bufferedReader cerrados.  ");
			mensaje = "Después de cerrar conexión y buffer reader";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}

		mensaje = "Proceso de carga de archivo de clientes participantes ha finalizado";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}

	private static void procesarArchivoEnBloques(String nombreArchivo, BufferedReader bufferedReader, 
			Long numeroTotalDeLineas, Connection conexionBd, String nombreTipoObjetoBd, Map<String, String> 
			mapaPropiedadesBd) throws SQLException, IOException {

		String linea;
		int contadorLineaArchivo = 0;
		int tamArregloObject = ConstantesCommons.CATORCE;
		Long tamanioBloque = ConstantesNomina.MEDIOMILLON;
		List<Long> listaLineasDeCorte = ProcesarArchivoHelper.obtenerLineasDeCorte(numeroTotalDeLineas, tamanioBloque);
		List<Long> listaLongitudBloques = ProcesarArchivoHelper.obtenerLongitudBloques(numeroTotalDeLineas, tamanioBloque);
		UtilidadesCommons.escribirMensajeEnLog("Lineas de corte: " + listaLineasDeCorte);
		UtilidadesCommons.escribirMensajeEnLog("Bloques: " + listaLongitudBloques);
		String listaBloques = "Lista de Bloques: " + listaLongitudBloques;
		int contadorPosicionData = 0;
		int banderaNuevaParticion = 1;
		Struct[] arregloStructObject = null;
		int contadorStruct = 0;
		Array sqlArray = null;
		StringBuilder mensajeSp = new StringBuilder("");
		StringBuilder detalleMensajeSp = new StringBuilder(""); 
		boolean esPrimeraLinea = true;
		int duplicados = 0;
		int totalInserciones = 0;
		int totalFallidos = 0;

		while ((linea = bufferedReader.readLine()) != null) {
			if (esPrimeraLinea) {
				esPrimeraLinea = false;
				continue;
			}

			if (banderaNuevaParticion == ConstantesCommons.NUMERO.UNO) {
				UtilidadesCommons.escribirMensajeEnLog("Entrando a procesar una nueva partición");

				contadorStruct = 0;
				Long longitudParticion = listaLongitudBloques.get(contadorPosicionData);
				arregloStructObject = new Struct[longitudParticion.intValue()];
				banderaNuevaParticion = ConstantesCommons.NUMERO.CERO;
			}

			Object[] arregloDeObjectos = ProcesarArchivoHelper.crearArregloDeObjetos(linea, tamArregloObject);
			Struct structObject = conexionBd.createStruct(nombreTipoObjetoBd, arregloDeObjectos);

			if (arregloStructObject != null) {
				arregloStructObject[contadorStruct] = structObject;
			} 
			else {
				UtilidadesCommons.escribirMensajeEnLog("El array arregloStructObject es null");
			}
			
			if (contadorLineaArchivo == listaLineasDeCorte.get(contadorPosicionData) && arregloStructObject != null) {
				try {
					int tamanoObjetoStruct = arregloStructObject.length; 
					UtilidadesCommons.escribirMensajeEnLog("Creando SQL Array con " + tamanoObjetoStruct + " Objetos ");

					sqlArray = UtilidadesBD.crearSqlArray(conexionBd, arregloStructObject,
							mapaPropiedadesBd.get(ConstantesNomina.DESCRIPCION_TABLA));

					UtilidadesCommons.escribirMensajeEnLog("SQL Array creado correctamente.");
				} 
				catch (SQLException e) {
					UtilidadesBD.cerrarConexionBd(conexionBd, MSG_ERR_USUARIO);
					String msgException = Utilidades.getMessageException(e);
					UtilidadesCommons.escribirMensajeEnLog("Ocurrio un problema al crear el SQL Array con el "
							+ "arreglo de Objetos Struct: " + msgException); 
				}

				UtilidadesCommons.escribirMensajeEnLog("Iniciando inserción de SQL Array en el SP");

				EntResponseBD response = PortabilidadNominaDao.insertarArraySql(sqlArray, conexionBd,
						mapaPropiedadesBd.get(ConstantesNomina.DEFINICION_SP));

				UtilidadesCommons.escribirMensajeEnLog("Finalizando inserción de SQL Array en el SP");
				UtilidadesCommons.escribirMensajeEnLog("" + response);  

				logdetalleResponse(nombreArchivo, contadorPosicionData, response, mensajeSp, detalleMensajeSp, listaBloques);	
				totalInserciones = response.getConteoTotalInserciones();			
				duplicados = duplicados + response.getConteoTotalDuplicados();				
				totalFallidos = totalFallidos + response.getConteoTotalFallidos();
				
				banderaNuevaParticion = ConstantesCommons.NUMERO.UNO;
				contadorPosicionData++;

				UtilidadesCommons.escribirMensajeEnLog("Finalizando procesamiento de bloque " + contadorPosicionData);
			}
 
			validarEscrituraEnLog(linea, contadorLineaArchivo);
			contadorStruct++;
			contadorLineaArchivo++;
		}
		//Envio de correo exitoso.
		mail(nombreArchivo, totalInserciones, duplicados, totalFallidos);
	} 

	/**
	 * Metodo con fin de reducir exceso de codigo en un metodo en sonar. 
	 * Envia correo de exito con la informacion del proceso terminado.. 
	 * @param nombreArchivo
	 * @param totalInserciones
	 * @param duplicados
	 * @param totalFallidos
	 */
	private static void mail (String nombreArchivo, int totalInserciones, int duplicados, int totalFallidos) { 
		//Envio de correo exitoso.
		String mensajeEmail = " " + nombreArchivo + "<br><br>Insertados: " 
			+ totalInserciones + "<br>Duplicados: " + duplicados + "<br>Fallidos: " + totalFallidos;
		int tipoCorreo = 1;
		String estatusEnvio = "email.status.exito";
		EnvioCorreoHelper.enviarCorreo(mensajeEmail, tipoCorreo, estatusEnvio, null, null, 0); 
		
	} 
	
	/**
	 * Obtiene la respuesta de la BD y los setea en el log. 
	 * Envia correo en caso de surgir un ORA como respuesta.
	 * @param response
	 * @param mensajeSp
	 * @param detalleMensajeSp
	 * @return 
	 */
	public static EntResponseBD logdetalleResponse(String nombreArchivo, int contadorPosicionData, 
			EntResponseBD response, StringBuilder mensajeSp, StringBuilder detalleMensajeSp, 
			String listaLongitudBloques) {
		
		mensajeSp.append(response.getMensaje());
		detalleMensajeSp.append(response.getCodigoOperacion());

		String mensaje = "Mensaje: " + response.getMensaje();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	    
		String detalleMensaje = "Detalle del Mensaje: " + response.getDetalleMensaje();
		UtilidadesCommons.escribirMensajeEnLog(detalleMensaje);
	    
		String totalInserciones = "Total de inserciones: " + response.getConteoTotalInserciones();
		UtilidadesCommons.escribirMensajeEnLog(totalInserciones); 
	    
		String regDuplicados = "Registros duplicados: " + response.getConteoTotalDuplicados();
		UtilidadesCommons.escribirMensajeEnLog(regDuplicados); 
		
		String totalFallidos = "Total Fallidos: " + response.getConteoTotalFallidos();
		UtilidadesCommons.escribirMensajeEnLog(totalFallidos); 
		/* Validar si el detalle del mensaje regresa un ORA-,
		 */
		if(detalleMensaje.contains("ORA-")) {
			/*
			 * Si es un ORA- en BD se hace truncado de la tabla.
			 *
			 */  
			int bloque = contadorPosicionData; 
			bloque = bloque + 1;  
			mensaje = "Ocurrio un error al registrar los datos en la tabla. " + detalleMensaje;   
			UtilidadesCommons.escribirMensajeEnLog(mensaje);  
			//Envio de correo  
			String mensajeEmail = ": " + nombreArchivo + ", se comparte el detalle: <br><br>" 
					+  listaLongitudBloques + "<br>Error en Bloque:  " + bloque + "<br>Mensaje BD: " + detalleMensaje;

			int tipoCorreo = ConstantesCommons.NUMERO.DOS; 
			String estatusEnvio = "email.status.error"; 
			 
			EnvioCorreoHelper.enviarCorreo(mensajeEmail, tipoCorreo, estatusEnvio, null, null, 0); 
		}
		return response;
	}
	
	/**
	 * Metodo que escribe una linea en el log por cada 10 mil lineas de procesamiento del archivo.
	 * 
	 * @param linea
	 * @param numeroDeLinea 
	 */
	public static void validarEscrituraEnLog(String linea, long numeroDeLinea) {
		
		numeroDeLinea += 1;
		
		// Validar si el numero de linea modulo 10000 es igual a cero.
		if (numeroDeLinea %  ConstantesNomina.DIEZMIL == 0) {
			
			// Crear mensaje para el,log
			StringBuilder mensaje = new StringBuilder();
			mensaje.append("Numero de linea procesada: " + numeroDeLinea)
			.append(", valor de la linea: " + linea);

			// Se escribe mensaje en el log
			UtilidadesCommons.escribirMensajeEnLog(mensaje.toString() ); 
		} 
	}	 
} 
