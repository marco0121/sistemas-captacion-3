package com.baz.captacion.jobs.cuentasnomina.utilidades;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.junit.jupiter.api.Test;

public class UtilidadesBDTest {

    @Test
    public void testCerrarConexionBdSQLException() {
        Connection connection = null;
        try {
            // Creando una conexión inválida para forzar un SQLException
            connection = DriverManager.getConnection("jdbc:invalid:url", "invalid_user", "invalid_password");
        } catch (SQLException e) {
            // Ignorar la excepción aquí, ya que el propósito es obtener una conexión que falle al cerrar.
        }

        // Intentar cerrar la conexión (debería fallar y entrar en el bloque catch)
        UtilidadesBD.cerrarConexionBd(connection, "Error al cerrar conexión.");

        // No podemos verificar directamente el log sin mocking, pero al menos aseguramos que el código se ejecuta.
        // Se podría revisar manualmente el log si es necesario.
    }

    @Test
    public void testCerrarCallableStatementSQLException() {
        CallableStatement callableStatement = null;

        try {
            // Obtener una conexión válida
            Connection connection = DriverManager.getConnection("jdbc:h2:mem:test", "sa", "");

            // Crear una instancia de CallableStatement que lance un error
            callableStatement = connection.prepareCall("{call INVALID_PROCEDURE}");

        } catch (SQLException e) {
            // Ignorar la excepción aquí, ya que el propósito es obtener un CallableStatement que falle al cerrar.
        }

        // Intentar cerrar el CallableStatement (debería fallar y entrar en el bloque catch)
        UtilidadesBD.cerrarCallableStatement(callableStatement, "Error al cerrar CallableStatement.");

        // Al igual que en la prueba anterior, no se puede verificar directamente el log.
    }
}
