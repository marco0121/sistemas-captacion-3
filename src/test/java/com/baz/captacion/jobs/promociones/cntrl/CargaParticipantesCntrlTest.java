package com.baz.captacion.jobs.promociones.cntrl;
/**
 * @author 10050796
 *
 */
import static org.junit.jupiter.api.Assertions.*;

import org.apache.commons.collections4.iterators.AbstractEmptyMapIterator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.baz.adn.configuracion.Propiedades;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

	public class CargaParticipantesCntrlTest {
	private Propiedades propiedades;
	private CargaParticipantesCntrl cargaParticipantesCntrl;
	private Response response;
	
	@BeforeEach
    void setUp() throws Exception {
		propiedades = new Propiedades();
    	cargaParticipantesCntrl = new CargaParticipantesCntrl();
    	response = new Response();
	}

	@Test
	void testEnviarEmail() {
		response.setCodigoOperacion(0);
		cargaParticipantesCntrl.enviarEmail(response);
	}
/*    @Test
    void testDispararSPExito() {
    	
        Response response = cargaParticipantesCntrl.dispararSp(propiedades.obtenValorParametro("basedatos", "00007"));
        assertNotNull(response);
        assertEquals(1, response.getCodigoOperacion());
        assertEquals("FIN CORRECTO PROCESO REPORTE DE PORTABILIDAD", response.getMensaje());
    }
    
    @Test
    void testDispararSPError() {

        Response response = cargaParticipantesCntrl.dispararSp(propiedades.obtenValorParametro("basedatos", "000071"));
        assertNotNull(response);
        assertEquals(0, response.getCodigoOperacion());
        assertNotEquals("FIN CORRECTO PROCESO REPORTE DE PORTABILIDAD", response.getMensaje());
    }
*/

}
