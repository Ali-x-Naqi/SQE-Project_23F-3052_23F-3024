/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class ExcelUtil {
    
    private static DataFormatter formatter = new DataFormatter();

    public static Map<String, String> getTestData(String fileName, String sheetName, int rowNum) throws IOException {
        String path = "src/test/resources/testData/" + fileName;
        FileInputStream fis = new FileInputStream(path);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet(sheetName);
        
        if (sheet == null) {
            workbook.close();
            throw new RuntimeException("Sheet '" + sheetName + "' not found in " + fileName);
        }

        Row row = sheet.getRow(rowNum);
        if (row == null) {
            workbook.close();
            throw new RuntimeException("Row " + (rowNum + 1) + " is empty!");
        }
        
        Map<String, String> data = new HashMap<>();
        
        // --- EXISTING COLUMNS (Used by Register Test) ---
        data.put("firstName", getCellValue(row, 0)); 
        data.put("lastName",  getCellValue(row, 1)); 
        data.put("address",   getCellValue(row, 2)); 
        data.put("email",     getCellValue(row, 3)); 
        data.put("phone",     getCellValue(row, 4)); 
        data.put("password",  getCellValue(row, 5)); 
        
        // --- NEW COLUMNS (Used by Contact Us Test) ---
        data.put("subject",   getCellValue(row, 6)); // Column G
        data.put("message",   getCellValue(row, 7)); // Column H
        
        workbook.close();
        return data;
    }

    private static String getCellValue(Row row, int cellIndex) {
        Cell cell = row.getCell(cellIndex);
        if (cell == null) {
            return ""; 
        }
        return formatter.formatCellValue(cell);
    }
}

