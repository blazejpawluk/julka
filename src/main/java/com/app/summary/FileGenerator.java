package com.app.summary;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FileGenerator {
	public static void summary(List<ReportDTO> list, File file) throws Exception {
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Raporty");

		Row headerRow = sheet.createRow(10);
		String[] headers = {
			"ID",
			"produkt",
			"data",
			"zmiana produkcyjna",
			"wygląd zewnętrzny",
			"struktura miękiszu",
			"smak",
			"zapach",
			"opakowanie",
			"poprawność opakowania",
			"technolog",
			"zmiana technologa",
			"średnia masa",
			"zwolnione do wydania",
			"pomiar 1",
			"pomiar 2",
			"pomiar 3",
			"pomiar 4",
			"pomiar 5",
			"pomiar 6",
			"pomiar 7",
			"pomiar 8",
			"pomiar 9",
			"pomiar 10"
		};
		for(int i = 0; i < headers.length; i++) {
			Cell cell = headerRow.createCell(i);
			cell.setCellValue(headers[i]);
		}

		int rowNum = 11;
		for(ReportDTO reportDTO : list) {
			Row row = sheet.createRow(rowNum++);
			row.createCell(0).setCellValue(reportDTO.id);
			row.createCell(1).setCellValue(reportDTO.name);
			row.createCell(2).setCellValue(reportDTO.date);
			row.createCell(3).setCellValue(reportDTO.productionShift);
			row.createCell(4).setCellValue(reportDTO.appearance);
			row.createCell(5).setCellValue(reportDTO.structre);
			row.createCell(6).setCellValue(reportDTO.taste);
			row.createCell(7).setCellValue(reportDTO.smell);
			row.createCell(8).setCellValue(reportDTO.packaging ? "TAK" : "NIE");
			row.createCell(9).setCellValue(reportDTO.packageValidation);
			row.createCell(10).setCellValue(reportDTO.user);
			row.createCell(11).setCellValue(reportDTO.userShift);
			row.createCell(12).setCellValue(reportDTO.averageMass);
			row.createCell(13).setCellValue(reportDTO.accepted ? "TAK" : "NIE");
			row.createCell(14).setCellValue(reportDTO.mass1);
			row.createCell(15).setCellValue(reportDTO.mass2);
			row.createCell(16).setCellValue(reportDTO.mass3);
			row.createCell(17).setCellValue(reportDTO.mass4);
			row.createCell(18).setCellValue(reportDTO.mass5);
			row.createCell(19).setCellValue(reportDTO.mass6);
			row.createCell(20).setCellValue(reportDTO.mass7);
			row.createCell(21).setCellValue(reportDTO.mass8);
			row.createCell(22).setCellValue(reportDTO.mass9);
			row.createCell(23).setCellValue(reportDTO.mass10);
		}

		for(int i = 0; i < headers.length; i++) {
			sheet.autoSizeColumn(i);
		}

		try (FileOutputStream fileOut = new FileOutputStream(file)) {
			workbook.write(fileOut);
		}
		workbook.close();
	}
}