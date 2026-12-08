package com.company.framework.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public final class ExcelUtils {

    private ExcelUtils() {}

    public static Object[][] getTestData(String sheetName) {
        String filePath = System.getProperty("user.dir")
                + "/src/test/resources/testdata/testdata.xlsx";

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetName + "' not found in " + filePath
                        + ". Found sheets: " + workbook.getSheetName(0));
            }
            
            int rowCount = sheet.getLastRowNum();
            int colCount = sheet.getRow(0).getLastCellNum();

            Object[][] data = new Object[rowCount][1];
            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= rowCount; i++) {
                Map<String, String> rowMap = new HashMap<>();
                for (int j = 0; j < colCount; j++) {
                    String key = formatter.formatCellValue(sheet.getRow(0).getCell(j));
                    String value = formatter.formatCellValue(sheet.getRow(i).getCell(j));
                    rowMap.put(key, value);
                }
                data[i - 1][0] = rowMap;
            }
            return data;

        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel sheet '" + sheetName + "'", e);
        }
    }
}