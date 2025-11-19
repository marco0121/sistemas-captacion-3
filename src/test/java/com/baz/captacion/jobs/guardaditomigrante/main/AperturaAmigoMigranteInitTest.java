package com.baz.captacion.jobs.guardaditomigrante.main;

import java.io.FileNotFoundException;

import org.junit.jupiter.api.Test;

public class AperturaAmigoMigranteInitTest {
	@Test
	void testMain() throws FileNotFoundException {
		AperturaAmigoMigranteInit.main(null);
	}
	
	@Test
	void testMainPrueba() throws FileNotFoundException {
		AmigoMigranteInit.main(null);
	}
}
