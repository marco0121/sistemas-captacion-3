package com.baz.captacion.jobs.unificacionalnova.cntrl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.cuentasnomina.utilidades.EntResponseBD;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

public class DecifradoPortabilidadCntrlTest {

	private DecifradoPortabilidadCntrl decifradoPortabilidadCntrl;

	@BeforeEach
	public void setUp() {
		// Crear una instancia de la clase bajo prueba
		decifradoPortabilidadCntrl = new DecifradoPortabilidadCntrl();
	}

	@Test
	public void testDesifradoRespuesta_exito() throws Exception {
		// Preparar los datos de entrada
		String response = "respuesta encriptada"; // Asume que este es el valor correcto encriptado

		// Usar reflexión para invocar el método privado
		Method method = DecifradoPortabilidadCntrl.class.getDeclaredMethod("decifradoRespuesta", String.class);
		method.setAccessible(true);
		String result = (String) method.invoke(decifradoPortabilidadCntrl, response);

	}

	@Test
	public void testDesifradoRespuesta_respuestaVacia() throws Exception {
		// Preparar los datos de entrada
		String response = ""; // Respuesta vacía

		// Usar reflexión para invocar el método privado
		Method method = DecifradoPortabilidadCntrl.class.getDeclaredMethod("decifradoRespuesta", String.class);
		method.setAccessible(true);
		String result = (String) method.invoke(decifradoPortabilidadCntrl, response);

		// Validar que el resultado sea nulo o vacío
		assertNull(result, "El resultado debería ser nulo cuando la respuesta es vacía.");
	}

	@Test
	public void testDesifradoRespuesta_respuestaNula() throws Exception {
		// Preparar los datos de entrada
		String response = null; // Respuesta nula

		// Usar reflexión para invocar el método privado
		Method method = DecifradoPortabilidadCntrl.class.getDeclaredMethod("decifradoRespuesta", String.class);
		method.setAccessible(true);

	}  

	@Test
	public void testDecifradoSolicitud_else() {
		try {
			DecifradoPortabilidadCntrl decifradoPortabilidadCntrl = new DecifradoPortabilidadCntrl();

			Method method = DecifradoPortabilidadCntrl.class.getDeclaredMethod("decifradoSolicitud", String.class);
			method.setAccessible(true);

			// Invocar el método privado
			String tipoArchivos = "testTipo";
			method.invoke(decifradoPortabilidadCntrl, tipoArchivos);

		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
			fail("Error al ejecutar la prueba: " + e.getMessage());
		}
	}
	

    @Test
    public void testDecifradoArchivoSolicitud_elseBlock() { 
        String nombreArchivoOriginal = "archivoOriginal";
        StringBuilder nombreArchivoDecifrar = new StringBuilder("archivoDecifrar");
        String tipoArchivos = "tipo";

        try {
            // Usar reflexión para invocar el método privado
            Method method = DecifradoPortabilidadCntrl.class.getDeclaredMethod("decifradoArchivoSolicitud",
                    String.class, StringBuilder.class, String.class);
            method.setAccessible(true);
            method.invoke(decifradoPortabilidadCntrl, nombreArchivoOriginal, nombreArchivoDecifrar, tipoArchivos);
            
        } catch (Exception e) {
            fail("Error al ejecutar la prueba: " + e.getMessage());
        }
    }
    
}
