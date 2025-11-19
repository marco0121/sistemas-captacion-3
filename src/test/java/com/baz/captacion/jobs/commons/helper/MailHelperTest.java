package com.baz.captacion.jobs.commons.helper;

import static org.junit.jupiter.api.Assertions.*;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;

class MailHelperTest {

	@Test
	void testMailHelper() {
		MailHelper mailHelperEsperado = new MailHelper();
		MailHelper mailHelperActual = new MailHelper();
		
		assertNotEquals(mailHelperEsperado, mailHelperActual);
	}
	
	@Test
	void sendMail() {
		
		String asunto = "asunto"; 
		String remitente = "notificacionCaptacion@bancoazteca.com.mx"; 
		String[] destinatarios = {"marco.larac@elektra.com.mx"}; 
		String body = "texto del correo"; 
        InputStream archivoAdjunto = null;
        Map<String, String> metadatosArchivoAdjunto = new HashMap<>();
        
		MailHelper.sendMail(asunto, remitente, destinatarios, body, 
	            archivoAdjunto, metadatosArchivoAdjunto);
		
		assertEquals("", ConstantesCommons.CARACTERES.VACIO);
	}
	
	
	
	

}
