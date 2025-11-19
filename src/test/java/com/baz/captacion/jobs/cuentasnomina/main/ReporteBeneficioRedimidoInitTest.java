package com.baz.captacion.jobs.cuentasnomina.main;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.cuentasnomina.cntrl.ReporteBeneficioRedimidoCntrl;

public class ReporteBeneficioRedimidoInitTest {

	@Test
	public void consultarReporteBeneficioRedimidoTest() {
		ReporteBeneficioRedimidoCntrl.consultarReporteBeneficioRedimido("00007", 1, 1); 
		ReporteBeneficioRedimidoCntrl.consultarReporteBeneficioRedimido("00007", 1, 0);
	}
	
	@Test
	void testMain() {
		ReporteBeneficioRedimidoInit.main(null); 
	}

	@Test
	void testMainPrueba() {
		ReporteBeneficioRedimidoPruebaInit.main(null); 
	}
	
}
