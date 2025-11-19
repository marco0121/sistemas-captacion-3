package com.baz.captacion.jobs.unificacionalnova;

import com.bancoazteca.captacion.log.cntrl.LogueoConsola;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

/**
 * 
 */
public class Pruebas {

	/**
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		double d = Math.pow(ConstantesCommons.NUMERO.DOS, ConstantesCommons.NUMERO.CUATRO);
		LogueoConsola.logInfo("Pruebas: " + d);

		int x = 1;
		while (x <= ConstantesCommons.DIEZ) {
			++x;
			LogueoConsola.logInfo("Pruebas while: " + x);
		}
	}
}
