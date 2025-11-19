package com.baz.captacion.jobs.cuentasnomina.cntr;

import org.junit.jupiter.api.Test;
import com.baz.captacion.jobs.cuentasnomina.cntrl.ReporteBeneficioRedimidoCntrl;

public class ReporteBeneficioRedimidoTest {

	private ReporteBeneficioRedimidoCntrl beneficioRedimidoCntrl;
	@Test
	public void consultarReporteBeneficioRedimidoTest() {
		beneficioRedimidoCntrl.consultarReporteBeneficioRedimido("00007", 1, 1); 
		beneficioRedimidoCntrl.consultarReporteBeneficioRedimido("00007", 1, 0);
	}
	
} 
