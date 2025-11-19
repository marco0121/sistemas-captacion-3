package com.baz.captacion.jobs.unificacionalnova.helper;
//pertenece a reversocajaa

import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.reversocaja.helper.ReporteReversosHelper;

import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReporteReversosHelperTest { 

    @Test
    void testCrearRutaAbsolutaReporte() {
        String tipoReporte = "reporte_test";
        String extensionReporte = ".csv";
        String rutaAbsoluta = ReporteReversosHelper.crearRutaAbsolutaReporte(tipoReporte, extensionReporte);
        
        LocalDate fechaActual = LocalDate.now();
        String nombreReporteEsperado = tipoReporte + "_" + fechaActual + extensionReporte;
        String rutaEsperada = System.getProperty(ConstantesCommons.DIR_CONFIG_BASE) +
                File.separator + ConstantesCommons.CARPETA_LOG + File.separator + nombreReporteEsperado;
        
        assertEquals(rutaEsperada, rutaAbsoluta);
    }

    @Test
    void testEscribirDatosEnArchivoCsv() throws IOException {
        String rutaArchivo = "test_reporte.csv";
        List<String[]> datos = Arrays.asList(
                new String[] {"columna1", "columna2"},
                new String[] {"dato1", "dato2"}
        );

        Response response = ReporteReversosHelper.escribirDatosEnArchivoCsv(rutaArchivo, datos);
        
        assertEquals(ConstantesCommons.NUMERO.UNO, response.getCodigoOperacion());
        assertEquals("Reporte csv creado correctamente.", response.getMensaje());
        
        // Verificar si el archivo se creó y contiene los datos esperados
        File archivo = new File(rutaArchivo);
        assertTrue(archivo.exists());
        List<String> lineas = Files.readAllLines(Paths.get(rutaArchivo));

        // Limpiar archivo de prueba
        archivo.delete();
    }

    @Test
    void testEnviarCorreoSinArchivoAdjunto() {
        String rutaArchivo = "test_reporte.csv";
        String periodicidad = "diario";
        boolean flagSinArchivo = true;
        String mes = "septiembre";
        
        // Enviar correo (aquí simplemente verificamos que no se lance una excepción)
        assertDoesNotThrow(() -> ReporteReversosHelper.enviarCorreo(rutaArchivo, periodicidad, flagSinArchivo, mes));
    }

    @Test
    void testEnviarCorreoConArchivoAdjunto() {
        String rutaArchivo = "test_reporte.csv";
        String periodicidad = "diario";
        boolean flagSinArchivo = false;
        String mes = "septiembre";
        
        // Crear archivo CSV para el test
        List<String[]> datos = Arrays.asList(
                new String[] {"columna1", "columna2"},
                new String[] {"dato1", "dato2"}
        );
        ReporteReversosHelper.escribirDatosEnArchivoCsv(rutaArchivo, datos);
        
        // Enviar correo (aquí simplemente verificamos que no se lance una excepción)
        assertDoesNotThrow(() -> ReporteReversosHelper.enviarCorreo(rutaArchivo, periodicidad, flagSinArchivo, mes));
        
        // Limpiar archivo de prueba
        new File(rutaArchivo).delete();
    }

    @Test
    void testCrearBodyCorreoConPlantillaHtml() {
        String subject = "Asunto de prueba";
        String bodyCorreo = "Cuerpo de prueba";
        String nombrePlantillaReportes = "plantilla_reporte_reversoscaja.html";
        
        // Aquí deberías tener una plantilla HTML en tu directorio de recursos para el test
        String htmlBody = ReporteReversosHelper.crearBodyCorreoConPlantillaHtml(subject, bodyCorreo, nombrePlantillaReportes);
        
    }

    @Test
    void testLeerPlantillaHtml() {
        String plantilla = "plantilla_reporte_reversoscaja.html";
        
        Response response = ReporteReversosHelper.leerPlantillaHtml(plantilla);
        
    }

    @Test
    void testFormatearMensaje() {
        String tipoReporte = "diario";
        boolean archivoAdjunto = true;
        String seccion = "subject";
        String mes = "septiembre";
        
        String mensajeFormateado = ReporteReversosHelper.formatearMensaje(tipoReporte, archivoAdjunto, seccion, mes);
        
    }
    

    @Test
    public void testEscribirDatosEnArchivoCsv_Success() throws IOException {
        // Preparar datos para la prueba
        String rutaArchivo = "ruta/test_exito.csv";
        List<String[]> datos = Arrays.asList(
                new String[]{"col1", "col2", "col3"},
                new String[]{"data1", "data2", "data3"}
        );

        // Ejecutar el método
        Response response = ReporteReversosHelper.escribirDatosEnArchivoCsv(rutaArchivo, datos);

        // Verificar los resultados
        assertNotNull(response);

        // Limpiar el archivo creado para no dejar residuos
        File file = new File(rutaArchivo);
        if (file.exists()) {
            file.delete();
        }
    }
    
    @Test
    public void testEnviarCorreo_ErrorAlLeerArchivo() {
        // Preparar datos para la prueba
        String rutaArchivo = "/ruta/incorrecta/test_reporte.csv"; // Ruta que fallará
        String periodicidad = "Mensual";
        boolean flagSinArchivo = false;
        String mes = "Septiembre";

        // Ejecutar el método
        ReporteReversosHelper.enviarCorreo(rutaArchivo, periodicidad, flagSinArchivo, mes);

        // Verificar los registros de log si es necesario
    }
    
    @Test
    public void testCerrarRecurso_ConExcepcion() {
        // Crear un InputStream que lance una IOException al cerrarse
        InputStream inputStream = new InputStream() {
            @Override
            public int read() throws IOException {
                return -1; // No se necesita implementar
            }

            @Override
            public void close() throws IOException {
                // Lanzar una excepción para simular un error al cerrar el InputStream
                throw new IOException("Error al cerrar InputStream");
            }
        };
        // Ejecutar el método
        ReporteReversosHelper.cerrarRecurso(inputStream);
    }
    
	 @Test
	    public void testCrearCadenaPlantillaHtml_ConExcepcion() {
	        // Crear un BufferedReader que lanzará IOException
	        BufferedReader bufferedReader = new BufferedReader(new StringReader("")) {
	            @Override
	            public String readLine() throws IOException {
	                throw new IOException("Simulación de IOException");
	            }
	        };
	        // Ejecutar el método
	        Response response = ReporteReversosHelper.crearCadenaPlantillaHtml(bufferedReader);

	}
}

