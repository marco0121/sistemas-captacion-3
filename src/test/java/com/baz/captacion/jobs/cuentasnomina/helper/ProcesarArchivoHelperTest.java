package com.baz.captacion.jobs.cuentasnomina.helper;

import org.junit.jupiter.api.Test;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class ProcesarArchivoHelperTest {

	@Test
	void testLeerArchivoArchivoNoExiste() {
		// Archivo inexistente
		String nombreArchivo = "archivo_no_existe.txt";

		BufferedReader bufferedReader = ProcesarArchivoHelper.leerArchivo(nombreArchivo);

		// Verificar que el BufferedReader sea null ya que no se pudo leer el archivo
		assertNull(bufferedReader, "BufferedReader debe ser null si el archivo no existe.");
	}

	@Test
	void testObtenerNumeroDeLineasArchivoNoExiste() {
		// Archivo inexistente
		String nombreArchivo = "archivo_no_existe.txt";

		Long numeroDeLineas = ProcesarArchivoHelper.obtenerNumeroDeLineas(nombreArchivo);

		// Verificar que el número de líneas sea 0 ya que no se pudo leer el archivo
		assertEquals(0L, numeroDeLineas, "El número de líneas debe ser 0 si el archivo no existe.");
	}

	@Test
	void testCerrarBufferedReaderConExcepcion() {
		BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

		try {
			bufferedReader.close(); // Cerramos para simular la excepción
		} catch (IOException e) {
			fail("No debe lanzar IOException en la preparación del test.");
		}

		assertDoesNotThrow(() -> ProcesarArchivoHelper.cerrarBufferedReader(bufferedReader),
				"No debe lanzar excepción al intentar cerrar un BufferedReader ya cerrado.");
	}

	@Test
	void testObtenerLongitudBloquesTamanioBloqueCero() {
		Long numeroDeLineas = 1000L;
		Long tamanioBloque = 0L;

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			ProcesarArchivoHelper.obtenerLongitudBloques(numeroDeLineas, tamanioBloque);
		});

		assertEquals("Número de líneas y tamaño del bloque deben ser positivos.", exception.getMessage());
	}

	@Test
	void testObtenerLongitudBloquesTamanioBloqueNegativo() {
		Long numeroDeLineas = 1000L;
		Long tamanioBloque = -500L;

		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			ProcesarArchivoHelper.obtenerLongitudBloques(numeroDeLineas, tamanioBloque);
		});

		assertEquals("Número de líneas y tamaño del bloque deben ser positivos.", exception.getMessage());
	}

	@Test
	void testCrearArregloDeObjetosLineaInvalida() {
		String linea = "123|abc"; // Linea con longitud menor a la esperada
		int longitud = 13; // Esperando un arreglo de 13 elementos

		assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
			ProcesarArchivoHelper.crearArregloDeObjetos(linea, longitud);
		}, "Debe lanzar ArrayIndexOutOfBoundsException si la línea tiene menos elementos de los esperados.");
	}

	@Test
	public void testObtenerLongitudBloques_UltimoBloque() {
		// Caso que pasará por el if dentro del while (último bloque)
		Long numeroDeLineas = 1050L;
		Long tamanioBloque = 500L;

		// Ejecución del método
		List<Long> result = ProcesarArchivoHelper.obtenerLongitudBloques(numeroDeLineas, tamanioBloque);

		// Validación del tamaño de la lista
		assertEquals(3, result.size());
		// Validación de cada bloque
		assertEquals(Long.valueOf(500L), result.get(0));
		assertEquals(Long.valueOf(500L), result.get(1));
	}

	@Test
	public void testObtenerLongitudBloques_NoEsUltimoBloque() {
		// Caso que pasará por el else dentro del while (no es el último bloque)
		Long numeroDeLineas = 1000L;
		Long tamanioBloque = 500L;

		// Ejecución del método
		List<Long> result = ProcesarArchivoHelper.obtenerLongitudBloques(numeroDeLineas, tamanioBloque);

		// Validación del tamaño de la lista
		assertEquals(2, result.size());
		// Validación de cada bloque
		assertEquals(Long.valueOf(500L), result.get(0));
		assertEquals(Long.valueOf(500L), result.get(1)); // Ambos bloques deben ser iguales
	}

	@Test
	public void testObtenerLongitudBloques_ParametrosNulos() {
		// Caso en el que se envían parámetros nulos
		Long numeroDeLineas = null;
		Long tamanioBloque = 500L;

		// Ejecución del método y validación de la excepción
		assertThrows(IllegalArgumentException.class, () -> {
			ProcesarArchivoHelper.obtenerLongitudBloques(numeroDeLineas, tamanioBloque);
		});
	}

	@Test
	public void testObtenerLongitudBloques_TamanioBloqueInvalido() {
		// Caso en el que el tamaño del bloque es inválido (<= 0)
		Long numeroDeLineas = 1000L;
		Long tamanioBloque = 0L;

		// Ejecución del método y validación de la excepción
		assertThrows(IllegalArgumentException.class, () -> {
			ProcesarArchivoHelper.obtenerLongitudBloques(numeroDeLineas, tamanioBloque);
		});
	}

	@Test
	public void testObtenerLineasDeCorte_PrimerBloqueEsMenorQueTamanioBloque() {
		// Caso en el que el número de líneas es menor que el tamaño del bloque (pasa
		// por el primer if)
		Long numeroDeLineas = 300L;
		Long tamanioBloque = 500L;

		// Ejecución del método
		List<Long> result = ProcesarArchivoHelper.obtenerLineasDeCorte(numeroDeLineas, tamanioBloque);

		// Validación del tamaño de la lista
		assertEquals(1, result.size());
		// Validación de la línea de corte
		assertEquals(Long.valueOf(299L), result.get(0)); // Debe ser numeroDeLineas - 1
	}

	@Test
	public void testObtenerLineasDeCorte_PrimerBloqueEsIgualATamanioBloque() {
		// Caso en el que el número de líneas es igual al tamaño del bloque (pasa por el
		// else en el primer bloque)
		Long numeroDeLineas = 500L;
		Long tamanioBloque = 500L;

		// Ejecución del método
		List<Long> result = ProcesarArchivoHelper.obtenerLineasDeCorte(numeroDeLineas, tamanioBloque);

		// Validación del tamaño de la lista
		assertEquals(1, result.size());
		// Validación de la línea de corte
		assertEquals(Long.valueOf(499L), result.get(0)); // Debe ser tamanioBloque - 1
	}

	@Test
	public void testObtenerLineasDeCorte_MultiplesBloques() {
		// Caso en el que hay múltiples bloques, pasando por el else en bloques
		// subsecuentes
		Long numeroDeLineas = 1050L;
		Long tamanioBloque = 500L;

		// Ejecución del método
		List<Long> result = ProcesarArchivoHelper.obtenerLineasDeCorte(numeroDeLineas, tamanioBloque);

		// Validación del tamaño de la lista
		assertEquals(3, result.size());
		// Validación de las líneas de corte
		assertEquals(Long.valueOf(499L), result.get(0)); // Primer bloque
		assertEquals(Long.valueOf(999L), result.get(1)); // Segundo bloque
		assertEquals(Long.valueOf(1049L), result.get(2)); // Último bloque
	}

	@Test
	public void testObtenerLineasDeCorte_PrimerBloqueMayorQueTamanioBloque() {
		// Caso en el que el número de líneas es mayor que el tamaño del bloque, pasa
		// por else
		Long numeroDeLineas = 1500L;
		Long tamanioBloque = 500L;

		// Ejecución del método
		List<Long> result = ProcesarArchivoHelper.obtenerLineasDeCorte(numeroDeLineas, tamanioBloque);

		// Validación del tamaño de la lista
		assertEquals(3, result.size());
		// Validación de las líneas de corte
		assertEquals(Long.valueOf(499L), result.get(0)); // Primer bloque
		assertEquals(Long.valueOf(999L), result.get(1)); // Segundo bloque 
		assertEquals(Long.valueOf(1499L), result.get(2)); // Tercer bloque
	}

}
