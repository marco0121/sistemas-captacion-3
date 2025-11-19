package com.baz.captacion.jobs.cuentasnomina.cntr;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.cuentasnomina.cntrl.CuentasNominaController;
import com.baz.captacion.jobs.cuentasnomina.utilidades.EntResponseBD;

public class CuentasNominaControllerTest {
    
	@Test 
	public void truncarTablaNominaTest() {
		CuentasNominaController.truncarTablaNomina("00005");
		EntResponseBD response = new EntResponseBD();
		response.setCodigoOperacion(0);
	}
	
	@Test 
	public void EntResponseBDTest() {
		EntResponseBD response = new EntResponseBD();
		response.setDetalleMensaje("ORA-");
		response.setCodigoOperacion(0);
		response.setConteoTotalDuplicados(22);
		response.setConteoTotalFallidos(22);
		response.setConteoTotalInserciones(44);
		response.setMensaje("ORA-");
		StringBuilder mensajeSp = new StringBuilder();
		StringBuilder detalleMensajeSp =  new StringBuilder(); 
		mensajeSp.append("holass");
		detalleMensajeSp.append("ORA-");
		CuentasNominaController.logdetalleResponse("aarchivo", 5, response, mensajeSp, detalleMensajeSp, "");
	}

	@Test
	public void validarEscrituraEnLogTest() {
		String linea = "xd";
		long numeroDeLinea = 9999;
		CuentasNominaController.validarEscrituraEnLog(linea, numeroDeLinea);
	}
	
}
