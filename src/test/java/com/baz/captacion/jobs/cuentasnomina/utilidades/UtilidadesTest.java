package com.baz.captacion.jobs.cuentasnomina.utilidades;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class UtilidadesTest {

    @Test
    void testGetMessageExceptionWithException() {
        Exception e = new Exception("Error message");
        String result = Utilidades.getMessageException(e);
        assertEquals("java.lang.Exception: Error message", result);
    }

    @Test
    void testGetMessageExceptionWithNull() {
        String result = Utilidades.getMessageException(null);
        assertEquals(" LA EXCEPCION ES NULL", result);
    }

    @Test
    void testCrearResponseErrorSqlWithException() {
        SQLException e = new SQLException("SQL Error");
        String detalleMensaje = "Detalle del error";
        String mensajeErrUsuario = "Error al procesar";

        Response result = Utilidades.crearResponseErrorSql(e, detalleMensaje, mensajeErrUsuario);
        
        assertEquals(ConstantesCommons.NUMERO.CERO, result.getCodigoOperacion());
        assertEquals(ConstantesNomina.TIPO_ESTATUS_ERROR, result.getTipoMensaje());
        assertEquals(mensajeErrUsuario, result.getMensaje());
        assertTrue(result.getDetalleMensaje().contains("Detalle del error"));
        assertTrue(result.getDetalleMensaje().contains("java.sql.SQLException: SQL Error"));
    }

    @Test
    void testCrearResponseErrorSqlWithNullException() {
        SQLException e = null;
        String detalleMensaje = "Detalle del error";
        String mensajeErrUsuario = "Error al procesar";

        Response result = Utilidades.crearResponseErrorSql(e, detalleMensaje, mensajeErrUsuario);
        
        assertEquals(ConstantesCommons.NUMERO.CERO, result.getCodigoOperacion());
        assertEquals(ConstantesNomina.TIPO_ESTATUS_ERROR, result.getTipoMensaje());
        assertEquals(mensajeErrUsuario, result.getMensaje());
        assertTrue(result.getDetalleMensaje().contains("Detalle del error"));
        assertTrue(result.getDetalleMensaje().contains("LA EXCEPCION ES NULL"));
    }

    @Test
    void testValidarMapWithNullValue() {
        Map<String, String> mapPropiedades = new HashMap<>();
        mapPropiedades.put("propiedad1", "valor1");
        mapPropiedades.put("propiedad2", null);

        String mensajeErrUsuario = "Error en propiedades";

        Response result = Utilidades.validarMap(mapPropiedades, mensajeErrUsuario);
        
        assertEquals(ConstantesCommons.NUMERO.CERO, result.getCodigoOperacion());
        assertEquals(ConstantesNomina.TIPO_ESTATUS_ERROR, result.getTipoMensaje());
        assertTrue(result.getDetalleMensaje().contains("No fue posible obtener la propiedad: propiedad2"));
        assertTrue(result.getDetalleMensaje().contains("LA EXCEPCION ES NULL"));
    }

    @Test
    void testValidarMapWithoutNullValue() {
        Map<String, String> mapPropiedades = new HashMap<>();
        mapPropiedades.put("propiedad1", "valor1");
        mapPropiedades.put("propiedad2", "valor2");

        String mensajeErrUsuario = "Error en propiedades";

        Response result = Utilidades.validarMap(mapPropiedades, mensajeErrUsuario);
        
        assertEquals(ConstantesCommons.NUMERO.UNO, result.getCodigoOperacion());
        assertEquals(ConstantesNomina.TIPO_ESTATUS_EXITOSO, result.getTipoMensaje());
        assertEquals(ConstantesNomina.CADENA_VACIA, result.getMensaje());
        assertEquals(ConstantesNomina.CADENA_VACIA, result.getDetalleMensaje());
    }
}
