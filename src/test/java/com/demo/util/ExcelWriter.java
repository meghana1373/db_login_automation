package com.demo.util;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelWriter {
    private static Workbook workbook = new XSSFWorkbook();
    private static Sheet sheet = workbook.createSheet("Login Results");
    private static int rowCount = 0;

    public static void writeResult(String username, String result) {
        Row row = sheet.createRow(rowCount++);
        row.createCell(0).setCellValue(username);
        row.createCell(1).setCellValue(result);

        try (FileOutputStream fos = new FileOutputStream("LoginResults.xlsx")) {
            workbook.write(fos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
