package com.baz.captacion.jobs.cifrascontrol.dao;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.model.Response;

class CifrasControlDaoTest {
	
	CifrasControlDao cifrasControlDao;
	
	CifrasControlDaoTest() {
		cifrasControlDao = new CifrasControlDao();
	}

	
	@Test
	void testException() {
		Response response = new Response();
		response = CifrasControlDao.consultarReporteMensual("");
		assertEquals(response.getCodigoOperacion(), 0);

	}

}
