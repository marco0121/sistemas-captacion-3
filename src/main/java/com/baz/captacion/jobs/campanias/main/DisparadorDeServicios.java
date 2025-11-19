package com.baz.captacion.jobs.campanias.main;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;

public class DisparadorDeServicios {
	/**
	 * Referenciar al servicio de obtener token
	 */
	private static final String OBTENER_TOKEN = "OBTENER_TOKEN";
	/**
	 * Cadena vacia
	 */
	private static final String CADENA_VACIA = "";
	/**
	 * Doble diagonal
	 */
	private static final String DOS_PUNTOS_DOBLE_DIAGONAL = "://";
	/**
	 * Otro servicio
	 */
	private static final String OTRO_SERVICIO = "OTRO_SERVICIO";
	/**
	 * Protocolo por default
	 */
	private static final String PROTOCOLO_DEFAULT = "http";

	private HashMap<String, String> endPoints = new HashMap<>();
	
	private String keyUsrBasicAuth = "userBasicAuth";
	private String keyPasswBasicAuth = "passwBasicAuth";
	private String propToken = "token";
	private String keyDetalleMensaje = "detalleMensaje";
	/**
	 * Constructor por default sin parametros
	 */
	public DisparadorDeServicios() {
		// Constructor por default sin parametros
	}
	
	/**
	 * Metodo que realiza lo siguiente:
	 ** Crea un objeto de la misma clase
	 ** Lee el archivo de properties
	 ** Obtiene la pila de servicios a ejecutar
	 ** Dispara los servicios 
	 *
	 * @param args Argumentos pasados desde la linea de comandos
	 * 
	 */
	public static void main(String[] args) {
    int numArgumentos = args.length;
	
    String mensaje = "";
    
            // Obtener el directorio del usuario en donde se esta ejecutabdo el JAR
    String userDir = System.getProperty("user.dir");
    String msgDirUsuario = "***** Directorio del usuario: " + userDir;
 			
    // Validar ruta en que se esta ejecutando el jar
    userDir = UtilidadesCommons.obtenerUserDir(userDir);
 					
    // Setear en jboss.server.base.dir el directorio base de ejecucion
    System.setProperty(ConstantesCommons.DIR_CONFIG_BASE, userDir);
 			
    mensaje = "***** Directorio modificado: *****" + userDir;
    UtilidadesCommons.escribirMensajeEnLog(msgDirUsuario + "  " + mensaje);
    
    if (numArgumentos >= ConstantesCommons.NUMERO.TRES
	  && numArgumentos <= ConstantesCommons.NUMERO.CUATRO) {
			
      // Mensaje para idicar que se ha iniciado el proceso
      mensaje = "*****Iniciando proceso " + args[1] + " *****";
      UtilidadesCommons.escribirMensajeEnLog(mensaje);
      // Crear un nuevo objeto de la clase RestApiTrigger
      DisparadorDeServicios restApiTrigger = new DisparadorDeServicios();
      // Obtener la lista de servicios a ejecutar
      Map<String, String> serviciosEjecutar = 
				restApiTrigger.obtenerStackDeServicios(args);
      // Disparar los servicios
      String responseEjecucionServicios = 
					restApiTrigger.dispararServicios(args, serviciosEjecutar);
			
      UtilidadesCommons.escribirMensajeEnLog(responseEjecucionServicios);
	}
	else {
      mensaje = "Numero de argumentos no validos.";
      UtilidadesCommons.escribirMensajeEnLog(mensaje);
    }
  }
	
	/**
	 * Metodo que crea un Map y obtiene del objeto
	 * Properties unicamente los datos que se van a ocupar
	 * para este proceso.  
	 * 
	 * @param properties Objeto Properties
	 * @return Devuelve el Map con los datos principales
	 * del properties.
	 */
	public Map<String, String> obtenerDatosDeProperties(
			String[] args){
		
		String mensaje = "Propiedad: ";
		UtilidadesCommons.escribirMensajeEnLog("En obtenerDatosDeProperties");
		// Carga del archivo de properties
		Propiedades properties = new Propiedades();
		Map<String, String> mapProperties = new HashMap<>();
		// Nombre de la propiedad que contiene el path del servicio a ejecutar 
		String propOtroServicio = args[ConstantesCommons.NUMERO.UNO].trim();
		try {
			UtilidadesCommons.escribirMensajeEnLog(mensaje + "OBTENER_BEARER_TOKEN");
			String pathServicioToken = properties.obtenValorParametro(
					"campanias.path.ws", "OBTENER_BEARER_TOKEN");
			
			UtilidadesCommons.escribirMensajeEnLog(mensaje + propOtroServicio);
			String pathOtroServicio = properties.obtenValorParametro(
					"campanias.path.ws", propOtroServicio);
			
			UtilidadesCommons.escribirMensajeEnLog(mensaje + "USUARIO_API_TOKEN");
			String userBasicAuth = properties.obtenValorParametro(
					"campanias", "USUARIO_API_TOKEN");
			
			UtilidadesCommons.escribirMensajeEnLog(mensaje + "PASSWORD_API_TOKEN");
			String passwBasicAuth = properties.obtenValorParametro(
					"campanias", "PASSWORD_API_TOKEN");
			
			UtilidadesCommons.escribirMensajeEnLog("Agregando valores en el mapa");
			mapProperties.put("pathServicioToken", pathServicioToken);
			mapProperties.put("pathOtroServicio", pathOtroServicio);
			mapProperties.put(keyUsrBasicAuth, userBasicAuth);
			mapProperties.put(keyPasswBasicAuth, passwBasicAuth);
			
		} 
		catch ( IllegalArgumentException pex) {
			String msgExcepcion = UtilidadesCommons.getMessageException(pex);
			String mensajeErr = "Ocurrio un problema al obtener algunas de las "
					+ "propiedades en el archivo de properties. " + msgExcepcion;
			UtilidadesCommons.escribirMensajeEnLog(mensajeErr);
		}
		
		return mapProperties;
	}
	
	/**
	 * Valida numero de argumentos pasados Obtiene los datos de la linea de comandos
	 * Llama a la funcion que crea las url de los servicios Obtiene la lista de
	 * servicios que se van a ejecutar
	 * 
	 * @param args       argumentos pasados desde la linea de comandos
	 * @param properties Propiedades que vienen del archivo properties de los
	 *                   servicios.
	 */
	public Map<String, String> obtenerStackDeServicios(String[] args) {
    String protocolo = PROTOCOLO_DEFAULT;
    UtilidadesCommons.escribirMensajeEnLog("En obtenerStackDeServicios");
		int numArgumentos = args.length;
		Map<String, String> mapProperties = new HashMap<>();
		mapProperties.put(keyUsrBasicAuth, CADENA_VACIA);
		mapProperties.put(keyPasswBasicAuth, CADENA_VACIA);
		// Ip y puerto que vienen de args
		String ipServerPuerto = args[ConstantesCommons.NUMERO.DOS].trim();
		/* En este mapa se almacenan los paths de los servicios a ejecutar
		 * y tambien el usuario y password para generar el Bearer Token
		 */
		mapProperties = obtenerDatosDeProperties(args);
		
		if(numArgumentos == ConstantesCommons.NUMERO.TRES) {
			crearEndpointServicios(protocolo, ipServerPuerto, mapProperties);
		}
		
		if(numArgumentos == ConstantesCommons.NUMERO.CUATRO) {
			crearEndpointServicios(args[ConstantesCommons.NUMERO.TRES], ipServerPuerto, mapProperties);
		}
		//
		endPoints.put(keyUsrBasicAuth, mapProperties.get(keyUsrBasicAuth));
		endPoints.put(keyPasswBasicAuth, mapProperties.get(keyPasswBasicAuth));
		//
		UtilidadesCommons.escribirMensajeEnLog("Servicios a ejecutar: " + endPoints);
		// devolver copia
		return (Map<String, String>) endPoints.clone();
	}

	/**
	 * Da formato a cada una de la URI's de los servicios que se van a ejecutar
	 * 
	 * @protocolo protocolo del servicio
	 * @ipServerPuerto ip y puerto del servicio separados por dos puntos
	 * @mapProperties Mapa con los datos leidos del properties
	 */
	public void crearEndpointServicios(String protocolo, String ipServerPuerto, 
			Map<String, String> mapProperties) {
		
		String mensaje = "Creando lista de servicios a ejecutar.";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		
		StringBuilder schemeAuthority = new StringBuilder().append(protocolo)
				.append(DOS_PUNTOS_DOBLE_DIAGONAL)
				.append(ipServerPuerto);
		// Se forma el URI para del servicio de token
		StringBuilder uriServicioToken = new StringBuilder(schemeAuthority)
				.append(mapProperties.get("pathServicioToken"));
		// Se forma URI de otro servicio
		StringBuilder uriOtroServicio = new StringBuilder(schemeAuthority)
				.append(mapProperties.get("pathOtroServicio"));
		/* Se agrega la URI del servicio de token y el otro servicio
		 * al map
		 */
		endPoints.put(OBTENER_TOKEN, uriServicioToken.toString());
		endPoints.put(OTRO_SERVICIO, uriOtroServicio.toString());
		
		mensaje = "Lista de servicios obtenidos: " + endPoints.toString();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
	}
	
	/**
	 * Disparador de servicios
	 * 
	 * @param args argumentos pasados desde la linea de comandos
	 * @param serviciosEjecutar Mapa que contiene la lista de servicios
	 * a ejecutar, asi como tambien el usuario y contraseña del token.
	 */
	public String dispararServicios(String[] args, Map<String, String> serviciosEjecutar) {
		String token = null;
		String mensajeTrigger = "-----";
		String mensajeExec = "Ejecutando servicio: ";
		if (serviciosEjecutar.size() > ConstantesCommons.NUMERO.CERO) {
			HttpHeaders headers = new HttpHeaders();
			RestTemplate restTemplate = new RestTemplate();
			// Setear los headers necesarios para consumir los servicios
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			headers.setBasicAuth(serviciosEjecutar.get(keyUsrBasicAuth),
					serviciosEjecutar.get(keyPasswBasicAuth));

			/**
			 * Se crea un objeto de tipo HttpEntity con los headers y el body en caso de
			 * existir
			 */
			HttpEntity<String> entity = new HttpEntity<>(headers);
			UtilidadesCommons.escribirMensajeEnLog("Usuario token: " + serviciosEjecutar.get(keyUsrBasicAuth));
			/*
			 * Se crea un objeto de tipo ResponseEntity que almacenara el resultado del
			 * servicio de obtenToken
			 */
			ResponseEntity<Response> response = null;
			UtilidadesCommons.escribirMensajeEnLog(mensajeExec + serviciosEjecutar.get(OBTENER_TOKEN));
			try {
				response = restTemplate.exchange(serviciosEjecutar.get(OBTENER_TOKEN), HttpMethod.POST, entity,
					Response.class);
			}
			catch (Exception e){
				String msgExcepcion = UtilidadesCommons.getMessageException(e);
				
				return "No fue posible ejecutar el proceso, detalle: " + msgExcepcion;
			}
			JSONObject jsonObjResultService = null;
			jsonObjResultService = new JSONObject(response.getBody());
			UtilidadesCommons.escribirMensajeEnLog(jsonObjResultService.toString());
			mensajeTrigger = jsonObjResultService.getString(keyDetalleMensaje);

			if (response.getStatusCode().is2xxSuccessful()
					&& jsonObjResultService.getInt("codigoOperacion") == ConstantesCommons.NUMERO.UNO) {
				token = jsonObjResultService.getJSONObject("datosSalida").getString(propToken);
				// Setear el Bearer Token para autenticarnos en el consumo del servicio
				headers.setBearerAuth(token);
				// Trama
				String requestTrama = "{\"trama\":\"\"}";
				/**
				 * Se crea un objeto de tipo HttpEntity con los headers y el body en caso de
				 * existir
				 */
				HttpEntity<String> entityRequest = new HttpEntity<>(requestTrama, headers);
				UtilidadesCommons.escribirMensajeEnLog(mensajeExec + serviciosEjecutar.get(OTRO_SERVICIO));
				ResponseEntity<Response> responseService = restTemplate.exchange(
						serviciosEjecutar.get(OTRO_SERVICIO), HttpMethod.POST, entityRequest, Response.class);
				jsonObjResultService = new JSONObject(responseService.getBody());
				UtilidadesCommons.escribirMensajeEnLog(jsonObjResultService.toString());
				mensajeTrigger += " " + jsonObjResultService.getString(keyDetalleMensaje);
			}
		}
		return mensajeTrigger;
	}
	
}
