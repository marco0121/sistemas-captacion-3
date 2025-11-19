/**
 * 
 */
package com.baz.captacion.jobs.cifrascontrol.main;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

/**
 * @author Alexis Alan Martinez Crespo
 *
 */
class CifrasControlInitTest {

	/**
	 * Test method for {@link com.baz.captacion.jobs.cifrascontrol.main.CifrasControlInit#main(java.lang.String[])}.
	 */
	@Test
	void testMain() {
		//
		CifrasControlInit.main(null);
		//
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}

}
