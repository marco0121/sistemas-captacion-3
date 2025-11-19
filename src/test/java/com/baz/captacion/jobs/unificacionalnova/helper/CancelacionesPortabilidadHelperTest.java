package com.baz.captacion.jobs.unificacionalnova.helper;

import com.baz.captacion.jobs.unificacionalnova.utilidades.UtilidadesUnificacionPortabilidad;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CancelacionesPortabilidadHelperTest {

    private CancelacionesPortabilidadHelper helper;
    private UtilidadesUnificacionPortabilidad utilidadesUnificacionPortabilidad;

    @BeforeEach
    public void setUp() {
        // Crea una instancia del helper
        helper = new CancelacionesPortabilidadHelper();
        

    }

    @Test
    public void testCrearLineaAlnova() {
        // Datos de entrada
        String lineaFileFinacle = "2|01|1234|567890|20230901|NombreNominado|RFCNOMINADO|CuentaReceptora|01|BancoReceptor|CuentaOrdenante|01|BancoOrdenante|20230901|RFCEMPRESA|00|20230901|CURPNOMINADO|FolioAlta";
        String numeroDeSecuencia = "0012345";
        
        // Resultado esperado
        String expected = "2" + "0012345" + "12" + "567890" + "20230901" + "NombreNominado" + "RFCNOMINADO" + "CuentaReceptora" + "01" + "BancoReceptor" + "CuentaOrdenante" + "01" + "BancoOrdenante" + "20230901" + "RFCEMPRESA" + "00" + "20230901" + "CURPNOMINADO" + "FolioAlta" + " " + ".";
        
        // Ejecutar el método a probar
        String result = helper.crearLineaAlnova(lineaFileFinacle, numeroDeSecuencia);
        
    }
}
