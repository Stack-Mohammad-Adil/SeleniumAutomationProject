package com.inetBankingTestData;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	private Sheet sheet;

	public ExcelUtils(String excelpath, String sheetName) {
		try {
			FileInputStream fis = new FileInputStream(excelpath);
			Workbook wb = new XSSFWorkbook(fis);
			sheet = wb.getSheet(sheetName);
			fis.close();
			wb.close();

		} catch (IOException e) {
			e.printStackTrace();// TODO: handle exception
		}
	}

	public int getRowCount() {
		return sheet.getPhysicalNumberOfRows();
	}

	public int getCellCount(int rowNum) {

		try {
			Row row = sheet.getRow(rowNum);
			return row.getPhysicalNumberOfCells();
		} catch (Exception e) {
			return 0;// TODO Auto-generated catch block
		}
	}

	public String getCellData(int rowNum, int colNum) {
		try {
			DataFormatter formatter = new DataFormatter();
			Row row = sheet.getRow(rowNum);
			Cell cell = row.getCell(colNum);
			return formatter.formatCellValue(cell); // handles string, numeric, etc.
		} catch (Exception e) {
			return ""; // return empty if cell is null
		}
	}

	public Map<String, String> getRowData(int rowNum) {
		Map<String, String> rowData = new HashMap<>();
		Row headerRow = sheet.getRow(0);
		Row currentRow = sheet.getRow(rowNum);

		for (int col = 0; col < headerRow.getPhysicalNumberOfCells(); col++) {
			String header = headerRow.getCell(col).getStringCellValue();
			String value = new DataFormatter().formatCellValue(currentRow.getCell(col));
			rowData.put(header, value);
		}
		return rowData;
	}

}
