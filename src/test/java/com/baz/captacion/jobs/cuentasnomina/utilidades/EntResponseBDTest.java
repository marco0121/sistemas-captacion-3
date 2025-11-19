package com.baz.captacion.jobs.cuentasnomina.utilidades;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EntResponseBDTest {

    private EntResponseBD entResponseBD;

    @BeforeEach
    public void setUp() {
        entResponseBD = new EntResponseBD();
    }

    @Test
    public void testConstructorWithParameters() {
        EntResponseBD response = new EntResponseBD(200, "Éxito", "Operación completada", 100, 5, 8);

        assertEquals(200, response.getCodigoOperacion());
        assertEquals("Éxito", response.getMensaje());
        assertEquals("Operación completada", response.getDetalleMensaje());
        assertEquals(100, response.getConteoTotalInserciones());
        assertEquals(5, response.getConteoTotalDuplicados());
        assertEquals(8, response.getConteoTotalFallidos());
    }

    @Test
    public void testDefaultConstructor() {
        assertNull(entResponseBD.getMensaje());
        assertEquals(0, entResponseBD.getCodigoOperacion());
        assertNull(entResponseBD.getDetalleMensaje());
        assertEquals(0, entResponseBD.getConteoTotalInserciones());
        assertEquals(0, entResponseBD.getConteoTotalDuplicados());
        assertEquals(0, entResponseBD.getConteoTotalFallidos());
    }

    @Test
    public void testSetAndGetMensaje() {
        entResponseBD.setMensaje("Error");
        assertEquals("Error", entResponseBD.getMensaje());
    }

    @Test
    public void testSetAndGetCodigoOperacion() {
        entResponseBD.setCodigoOperacion(500);
        assertEquals(500, entResponseBD.getCodigoOperacion());
    }

    @Test
    public void testSetAndGetDetalleMensaje() {
        entResponseBD.setDetalleMensaje("Error en la operación");
        assertEquals("Error en la operación", entResponseBD.getDetalleMensaje());
    }

    @Test
    public void testSetAndGetConteoTotalInserciones() {
        entResponseBD.setConteoTotalInserciones(150);
        assertEquals(150, entResponseBD.getConteoTotalInserciones());
    }

    @Test
    public void testSetAndGetConteoTotalDuplicados() {
        entResponseBD.setConteoTotalDuplicados(10);
        assertEquals(10, entResponseBD.getConteoTotalDuplicados());
    }
    
    @Test
    public void testSetAndGetConteoTotalFallidos() {
        entResponseBD.setConteoTotalFallidos(8);
        assertEquals(8, entResponseBD.getConteoTotalFallidos());
    }

    @Test
    public void testToString() {
        entResponseBD = new EntResponseBD(200, "Éxito", "Operación completada", 100, 5, 8);
        String expected = "EntResponse [mensaje=Éxito, codigoOperacion=200, detalleMensaje=Operación completada, conteoTotalInserciones=100, conteoTotalDuplicados=5, conteoTotalFallidos=8]";
        assertEquals(expected, entResponseBD.toString());
    }
}
