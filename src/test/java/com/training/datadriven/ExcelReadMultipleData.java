package com.training.datadriven;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReadMultipleData {

    public static void main(String[] args) throws Exception {

        FileInputStream file = new FileInputStream("test-data/LoginData.xlsx");
        Workbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheet("Login");

        // Get total number of rows
        int rowCount = sheet.getLastRowNum();
        System.out.println("Total Data Rows: " + rowCount);

        // Loop through all data rows
        for (int i = 1; i <= rowCount; i++) {
            Row row = sheet.getRow(i);
            
            if (row != null && row.getCell(0) != null &&  row.getCell(1) != null) {
                String username = row.getCell(0).getStringCellValue();
                String password = row.getCell(1).getStringCellValue();

                System.out.println("Username: " + username);
                System.out.println("Password: " + password);
                System.out.println("--------------------");
            }
        }

        workbook.close();
        file.close();
    }
}