/**
 * 
 */
package com.baz.captacion.jobs.cifrascontrol.cntrl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.DefaultIndexedColorMap;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;

import com.baz.captacion.jobs.cifrascontrol.dao.CifrasControlDao;
import com.baz.captacion.jobs.cifrascontrol.entity.CifrasControlEntity;
import com.baz.captacion.jobs.cifrascontrol.helpermail.HelperSendMail;
import com.baz.captacion.jobs.cifrascontrol.utilidades.ConstantesCifrasControl;
import com.baz.captacion.jobs.commons.model.Response;
import com.baz.captacion.jobs.commons.utilidades.ConstantesCommons;
import com.baz.captacion.jobs.commons.utilidades.UtilidadesCommons;

/**
 * @author Alexis Alan Martinez Crespo
 *
 */
public final class CifrasControlCntrl {
	// Variable para destinatarios
	private static final String PROP_REPORTE_DESTINATARIOS = "reporte.destinatarios";

	/**
	 * Constructor vacio
	 */
	private CifrasControlCntrl() {
		// Metodo con fines de sonar
	}

	/**
	 * 
	 * @param tipoReporte
	 * @param claveSp
	 * @throws IOException
	 */
	public static void consultarReporteCifrasControl(String claveSp) {
		//
		String mensaje = "Entrando a consultarReporteCifrasControl...";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Consultar por dia los folios de reverso autorizados por el regional
		Response response = CifrasControlDao.consultarReporteMensual(claveSp);
		// Agregar mensaje a log en consola
		mensaje = "Regresando a consultarReporteCifrasControl con codigo de operacion: "
				+ response.getCodigoOperacion();
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// Verificar que responda el sp con exito
		if (response.getCodigoOperacion() == ConstantesCommons.NUMERO.UNO) {
			// Crear lista
			List<CifrasControlEntity> datosSalida = (List<CifrasControlEntity>) response.getDatosSalida();
			// Metodo para crear excel
			crearExcel(datosSalida, response, PROP_REPORTE_DESTINATARIOS);
		}
	}

	/**
	 * Metodo para crear excel con sus repectivos datos
	 * 
	 * @param listBook
	 * @param response
	 * @param propiedadDestinatarios
	 */
	public static void crearExcel(List<CifrasControlEntity> listBook, Response response,
			String propiedadDestinatarios) {
		// Agregar mensaje a log en consola
		String mensaje = "Entrando a crearExcel...";
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		//
		String informacionExcel = listBook.stream()
				.map(w -> w.getTipoFolio().concat("=" + w.getConteo() + "|"))
				.reduce("", StringUtils::join);
		//
		mensaje = "Informacion a guardar en hoja excel: " + informacionExcel;
		UtilidadesCommons.escribirMensajeEnLog(mensaje);
		// crear un espacio en memoria para guardar excel
		ByteArrayOutputStream byteArrayOutputS = new ByteArrayOutputStream();
		// crear archivo excel
		try (SXSSFWorkbook workbook = new SXSSFWorkbook()) {
			// Creating a blank Excel sheet
			SXSSFSheet sheet = workbook.createSheet("Reporte");
			// crear style para shell
			XSSFColor color = new XSSFColor(new java.awt.Color(ConstantesCifrasControl.VEINTIDOS,
					ConstantesCifrasControl.CIENTO_TREINTA_Y_UNO, ConstantesCifrasControl.SESENTA_Y_TRES),
					new DefaultIndexedColorMap());
			// asignar style
			XSSFCellStyle style = (XSSFCellStyle) workbook.createCellStyle();
			// configurar parametros para style
			style.setFillForegroundColor(color);
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setColor(IndexedColors.WHITE.getIndex());
			style.setFont(font);
			//
			mensaje = "Estilos agregados a hoja excel...";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// crear variable paracotador de columnas
			int rowCount = 1;
			// agregar el numero de columna
			Row row = sheet.createRow(rowCount);
			// crear listas vacias para info
			List<CifrasControlEntity> cu = new ArrayList<>();
			List<CifrasControlEntity> biometricos = new ArrayList<>();
			List<CifrasControlEntity> workflow = new ArrayList<>();
			// asignar fechas para todas las celdas
			String fecha = listBook.get(0).getFecha();
			// crear aregglo de properties
			List<CifrasControlEntity> arrayEntity = createArrayProperties(fecha);
			// reemplazar conteo
			replaceConteoArray(listBook, arrayEntity);
			// reemplazar nombre de cabeceras
			replaceHeaders(arrayEntity, cu, biometricos, workflow);
			// escribir primera cabecera
			writeHeaderBook(row, style, sheet, ConstantesCifrasControl.PROPERTIESEXCEL.CABECERA_ALTA, rowCount);
			// agregar datos para cu
			for (CifrasControlEntity cuFolio : cu) {
				++rowCount;
				row = sheet.createRow(rowCount);
				writeBook(cuFolio, row);
			}
			// agregar segunda cabecera
			++rowCount;
			++rowCount;
			row = sheet.createRow(rowCount);
			// cabecera biometricos
			writeHeaderBook(row, style, sheet, ConstantesCifrasControl.PROPERTIESEXCEL.CABECERA_BIOMETRICOS, rowCount);
			// agergar datos para biometricos
			for (CifrasControlEntity biometricosFolio : biometricos) {
				++rowCount;
				row = sheet.createRow(rowCount);
				writeBook(biometricosFolio, row);
			}
			// agregar tercr cabecera
			++rowCount;
			++rowCount;
			row = sheet.createRow(rowCount);
			// cabecera para workflow
			writeHeaderBook(row, style, sheet, ConstantesCifrasControl.PROPERTIESEXCEL.CABECERA_WORKFLOW, rowCount);
			// agregar datos para workflow
			for (CifrasControlEntity workflowFolio : workflow) {
				++rowCount;
				row = sheet.createRow(rowCount);
				writeBook(workflowFolio, row);
			}
			// ajustar tamaño de columna
			sheet.trackAllColumnsForAutoSizing();
			for (int i = 0; i < ConstantesCifrasControl.DIEZ; i++) {
				sheet.autoSizeColumn((short) i);
			}
			// escribir informacion en la hoja de excel
			workbook.write(byteArrayOutputS);
			//
			mensaje = "Informacion agregada a hoja excel...";
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
			// obtener el mes que se obtiene de response SP
			mensaje = response.getDetalleMensaje();
			//
			UtilidadesCommons.escribirMensajeEnLog("Hoja excel creada para el mes de: " + mensaje);
			// Prepara correo para envio
			HelperSendMail.sendMail(byteArrayOutputS, mensaje, propiedadDestinatarios);
		} 
		catch (Exception e) {
			// Mensaje de excepcion
			String msgExcepcion = UtilidadesCommons.getMessageException(e);
			mensaje = "Ocurrió un error al crear excel de " + "cifras de control. " + msgExcepcion;
			// Escribir en el log el error que se genero
			UtilidadesCommons.escribirMensajeEnLog(mensaje);
		}
	}

	/**
	 * Metodo para reemplazar el nombre de cabeceras
	 * 
	 * @param arrayEntity
	 * @param cu
	 * @param biometricos
	 * @param workflow
	 */
	private static void replaceHeaders(List<CifrasControlEntity> arrayEntity, List<CifrasControlEntity> cu,
			List<CifrasControlEntity> biometricos, List<CifrasControlEntity> workflow) {
		// arreglo de propiedades
		for (CifrasControlEntity registro : arrayEntity) {
			// parametro a revisar
			switch (registro.getTipoFolio()) {
			// case capta alta unica
			case "CAPTACION_CU":
				  registro.setTipoFolio(ConstantesCifrasControl.PROPERTIESEXCEL.CAPTACION_CU);
				  cu.add(registro);
				  break;
			// case capta alta unica
			case "CREDITO_CU":
				  registro.setTipoFolio(ConstantesCifrasControl.PROPERTIESEXCEL.MOC_CU);
				  cu.add(registro);
				  break;
			// case capta amigo migrante
			case "MIGRANTE":
				  registro.setTipoFolio(ConstantesCifrasControl.PROPERTIESEXCEL.MIGRANTE);
				  cu.add(registro);
				  break;
			// case biometricos
			case "CAPTACION_BIO":
				  registro.setTipoFolio(ConstantesCifrasControl.PROPERTIESEXCEL.CAPTACION_BIO);
				  biometricos.add(registro);
				  break;
			// case biometricos
			case "CREDITO_BIO":
				  registro.setTipoFolio(ConstantesCifrasControl.PROPERTIESEXCEL.CREDITO_BIO);
				  biometricos.add(registro);
				  break;
			// case workflow
			case "WORKFLOW_N":
				  registro.setTipoFolio(ConstantesCifrasControl.PROPERTIESEXCEL.CAPTACION_WORK);
				  workflow.add(registro);
				  break;
			// case workflow
			case "WORKFLOW_S":
				  registro.setTipoFolio(ConstantesCifrasControl.PROPERTIESEXCEL.CREDITO_WORK);
				  workflow.add(registro);
				  break;
			// case default
			default:
				  break;
			}

		}
	}

	/**
	 * metodo para reemplazar la porpiedad de conteo
	 * 
	 * @param listBook
	 * @param arrayEntity
	 */
	private static void replaceConteoArray(List<CifrasControlEntity> listBook, List<CifrasControlEntity> arrayEntity) {
		// arreglo de response
		for (CifrasControlEntity folio : listBook) {
			// arreglo de entidades
			for (CifrasControlEntity folioEntity : arrayEntity) {
				// verificar propiedad tipoFolio
				if (folio.getTipoFolio().equals(folioEntity.getTipoFolio())) {
					// agregar conteo
					folioEntity.setConteo(folio.getConteo());
				}
			}
		}
	}

	/**
	 * crear arreglo con propiedades
	 * 
	 * @param fecha
	 * @return
	 */
	private static List<CifrasControlEntity> createArrayProperties(String fecha) {
		// lista vacia
		List<String> properties = new ArrayList<>();
		// agregar propiedades
		properties.add("CAPTACION_CU");
		properties.add("CREDITO_CU");
		properties.add("MIGRANTE");
		properties.add("CAPTACION_BIO");
		properties.add("CREDITO_BIO");
		properties.add("WORKFLOW_N");
		properties.add("WORKFLOW_S");
		// lista ueva
		List<CifrasControlEntity> arrayEntity = new ArrayList<>();
		// agregar informacion al nuevo arreglo
		for (int i = 0; i < properties.size(); i++) {
			CifrasControlEntity entity = new CifrasControlEntity();
			entity.setTipoFolio(properties.get(i));
			entity.setFecha(fecha);
			arrayEntity.add(entity);
		}
		// return
		return arrayEntity;
	}

	/**
	 * Agregar info de cabecera a hoja exceñl
	 * 
	 * @param row
	 */
	private static void writeHeaderBook(Row row, XSSFCellStyle style, SXSSFSheet sheet, String headerExcel,
			int rowCount) {
		// combinar celdas
		sheet.addMergedRegion(
				new CellRangeAddress(rowCount, rowCount, ConstantesCifrasControl.UNO, ConstantesCifrasControl.TRES));
		// Primer header
		Cell cell = row.createCell(1);
		cell.setCellValue(headerExcel);
		cell.setCellStyle(style);
	}

	/**
	 * agregar informacion a la hoja
	 * 
	 * @param folio
	 * @param row
	 */
	private static void writeBook(CifrasControlEntity folio, Row row) {
		// Agregar celda
		Cell cell = row.createCell(ConstantesCifrasControl.UNO);
		cell.setCellValue(folio.getTipoFolio());
		// Agregar celda
		cell = row.createCell(ConstantesCifrasControl.DOS);
		cell.setCellValue(folio.getConteo());
		// Agregar celda
		cell = row.createCell(ConstantesCifrasControl.TRES);
		cell.setCellValue(folio.getFecha());
	}

}
