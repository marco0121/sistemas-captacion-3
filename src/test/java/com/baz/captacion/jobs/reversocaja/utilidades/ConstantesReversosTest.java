package com.baz.captacion.jobs.reversocaja.utilidades;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ConstantesReversosTest {

	@Test
	void testGetFilaEncabezadoReporte() {
		
		String [] test = ConstantesReversos.getFilaEncabezadoReporte();
		String [] result = new String[]{
				"# De Folio", 
				"Nombre de sucursal", 
				"# De sucursal",
				"Territorio", 
				"Region", 
				"# de empleado de regional", 
				"Nombre del regional que autorizo",
				"# de empleado cajero (quien opero)", 
				"Nombre del cajero", 
				"# de empleado de gerente", 
				"Nombre de gerente",
				"Fecha de la operacion", 
				"Fecha de la autorizacion", 
				"$ Monto del reverso", 
				"Estatus del folio" };
		
		assertArrayEquals(test, result);
	}

}
