package com.irctc.utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelReader {

    private Workbook workbook;
    private Sheet sheet;

    // Open the Excel file and select the sheet
    public ExcelReader(String filePath, String sheetName) {
        try {
            FileInputStream file = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(file);
            sheet = workbook.getSheet(sheetName);
        } catch (Exception e) {
            System.out.println("Excel file not found: " + e.getMessage());
        }
    }

    // Get total number of rows (excluding header)
    public int getRowCount() {
        return sheet.getLastRowNum();
    }

    // Get cell value by row and column number
    public String getCellValue(int rowNum, int colNum) {
        Row row = sheet.getRow(rowNum);
        Cell cell = row.getCell(colNum);
        if (cell == null) return "";
        return cell.toString().trim();
    }

    // Close the workbook
    public void close() {
        try {
            workbook.close();
        } catch (Exception e) {
            System.out.println("Error closing Excel: " + e.getMessage());
        }
    }
}