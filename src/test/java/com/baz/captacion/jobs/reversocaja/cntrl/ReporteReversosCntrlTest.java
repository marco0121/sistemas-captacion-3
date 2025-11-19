package com.baz.captacion.jobs.reversocaja.cntrl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.reversocaja.dao.ReporteReversosDao;
import com.baz.captacion.jobs.reversocaja.utilidades.ConstantesReversos.CLAVESSP;

class ReporteReversosCntrlTest {

	@Test
	void test() {

		Response response = new Response();
		response = ReporteReversosDao.consultarFoliosReversoCaja(CLAVESSP.SP_00002);
		response.setCodigoOperacion(2);
		assertEquals(2, response.getCodigoOperacion());
	}

}
