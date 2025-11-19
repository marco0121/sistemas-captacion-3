package com.baz.captacion.jobs.cuentasnomina.cntrl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;

import com.baz.captacion.jobs.cifrascontrol.utilidades.ConstantesCifrasControl;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;
import com.baz.captacion.jobs.cuentasnomina.dao.PortabilidadNominaDao;
import com.baz.captacion.jobs.cuentasnomina.entity.ReporteBeneficioRedimidoEntity;
import com.baz.captacion.jobs.cuentasnomina.entity.ResponseReporte;
import com.baz.captacion.jobs.cuentasnomina.helper.EnvioCorreoHelper;
import com.baz.captacion.jobs.cuentasnomina.utilidades.ConstantesNomina;

public final class ReporteBeneficioRedimidoCntrl {
	
	private ReporteBeneficioRedimidoCntrl() {
		
	}
	
	/**
	 * 
	 * @param tipoReporte
	 * @param claveSp
	 * @throws IOException
	 */
	public static void consultarReporteBeneficioRedimido(String claveSp, int prueba, int sonar) {
		//
		String mensaje = "Entrando a consultarReporteBeneficioRedimido...";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Consultar por dia los folios de reverso autorizados por el regional
		ResponseReporte response = PortabilidadNominaDao.consultarReporteBeneficioRedimido(claveSp);
		// Agregar mensaje a log en consola
		mensaje = "Regresando a consultarReporteBeneficioRedimido con codigo de operacion: "
				+ response.getCodigoOperacion();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		UtilidadesCommons.escribirMensajeEnLog("" + response); 
		// Verificar que responda el sp con exito
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			// Crear lista
			List<ReporteBeneficioRedimidoEntity> datosSalida = (List<ReporteBeneficioRedimidoEntity>) response
					.getDatosSalida();
			// Metodo para crear excel
			crearExcel(datosSalida, response, prueba);
		} 
		else if(response.getCodigoOperacion() == ConstantesCommons.NUMERO.DOS || 
				sonar == ConstantesCommons.NUMERO.UNO){ 
			// Mensaje informativo de correo.,
			mensaje = "Estimados usuarios, no se encontraron cuentas de nómina " 
					+ "con beneficio redimido del periodo: " + response.getPeriodo();   
			EnvioCorreoHelper.enviarCorreoReporte(null, response, mensaje, prueba);
		}
		
		else {
			// Mensaje informativo de correo.,
			mensaje = "Estimados usuarios, No se pudo consultar los registros "
					+ "con beneficio redimido " ;   
			EnvioCorreoHelper.enviarCorreoReporte(null, response, mensaje 
					+ "<br><br>" + response, prueba);
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			UtilidadesCommons.escribirMensajeEnLog("" + response);
			
		}
	} 

	public static void crearExcel(Iterable<ReporteBeneficioRedimidoEntity> listaReporteBeneficioRed, 
			ResponseReporte response, int prueba) {
		// Crear un ByteArrayOutputStream para guardar el archivo Excel en memoria
		ByteArrayOutputStream byteArrayOutputS = new ByteArrayOutputStream();
		// Crear el libro SXSSFWorkbook (optimizado para grandes volúmenes de datos)
		SXSSFWorkbook workbook = new SXSSFWorkbook(); 													
		String msgExcepcion;
		String mensaje;

		try {
			// Crear una hoja
			SXSSFSheet sheet = workbook.createSheet("Reporte Beneficio Redimido ");
			// Crear el estilo para el encabezado
			XSSFCellStyle headerStyle = (XSSFCellStyle) workbook.createCellStyle();
			XSSFFont font = (XSSFFont) workbook.createFont();
			font.setBold(true);
			// Texto blanco 
			font.setColor(IndexedColors.WHITE.getIndex()); 
			headerStyle.setFont(font);
			// Crear el color de fondo verde
			XSSFColor greenBackgroundColor = new XSSFColor(new java.awt.Color(ConstantesNomina.VEINTIDOS, 
					ConstantesNomina.CIENTOTREINTAYUNO, ConstantesNomina.SESENTAYTRES),
					new DefaultIndexedColorMap());
			headerStyle.setFillForegroundColor(greenBackgroundColor);
			// Fondo sólido
			headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND); 
			// Crear la fila de encabezado
			String[] encabezado = { "Cliente Unico", "Cuenta", "Beneficio", "Fecha del Beneficio" };
			Row headerRow = sheet.createRow(0);
			// Llenar la fila de encabezado con estilo
			for (int i = 0; i < encabezado.length; i++) {
				Cell cell = headerRow.createCell(i);
				cell.setCellValue(encabezado[i]);
				// Aplicar el estilo del encabezado
				cell.setCellStyle(headerStyle); 
			}

			// Llenar las filas con los datos de la lista
			int rowNum = 1;
			for (ReporteBeneficioRedimidoEntity reporte : listaReporteBeneficioRed) {
				Row row = sheet.createRow(rowNum);
				rowNum++;
				// Columna CU
				row.createCell(ConstantesCommons.NUMERO.CERO).setCellValue(reporte.getCu()); 
				// Columna Cuenta
				row.createCell(ConstantesCommons.NUMERO.UNO).setCellValue(reporte.getCuenta()); 
				// Columna Beneficio
				row.createCell(ConstantesCommons.NUMERO.DOS).setCellValue(reporte.getBeneficio()); 
				// Columna Fecha Beneficio 
				row.createCell(ConstantesCommons.NUMERO.TRES).setCellValue(reporte.getFecha()); 
			}

			// ajustar tamaño de columna
			sheet.trackAllColumnsForAutoSizing();
			for (int i = 0; i < ConstantesCifrasControl.DIEZ; i++) {
				sheet.autoSizeColumn((short) i);
			}
			// Escribir el archivo en el ByteArrayOutputStream
			workbook.write(byteArrayOutputS);
			mensaje = "Informacion agregada a hoja excel...";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// Prepara correo para envio 
			mensaje = "del periodo: " + response.getPeriodo() ;
			EnvioCorreoHelper.enviarCorreoReporte(byteArrayOutputS, response, mensaje, prueba);
		} 
		catch (IOException e) {
			msgExcepcion = UtilidadesCommons.getMessageException(e);
			mensaje = "Error al crear el libro de trabajo: " + msgExcepcion;
			UtilidadesCommons.escribirMensajeEnLog(mensaje);		
		} 
		finally {
			try {
				// Cerrar el libro de trabajo para liberar recursos
				workbook.close();
				byteArrayOutputS.close();
			} 
			catch (IOException e) {
				msgExcepcion = UtilidadesCommons.getMessageException(e);
				mensaje = "Error al cerrar el libro de trabajo: " + msgExcepcion; 
				UtilidadesCommons.escribirMensajeEnLog(mensaje);

			}
		}
	}
}
