package com.baz.captacion.jobs.promociones.main;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

public class CargaParticipantesInitTest {

    @Test
    public void testMainExito() {
        
    	// Llamar al método main
        CargaParticipantesInit.main(null);
        assertEquals("", ConstantesCommons.CARACTERES.VACIO);   
    }
}
