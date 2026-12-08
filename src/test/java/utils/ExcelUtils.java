package utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;

public class ExcelUtils {


    public static Object[][] getTestData(String filePath, String sheetName) throws Exception {


        FileInputStream file = new FileInputStream(filePath);

        Workbook workbook = WorkbookFactory.create(file);

        Sheet sheet = workbook.getSheet(sheetName);

        int rowCount = sheet.getLastRowNum();

        System.out.println("Rows found: " + rowCount);

        int colCount = sheet.getRow(0).getLastCellNum();


        Object[][] data = new Object[rowCount][colCount];
        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i <= rowCount; i++) {
            Row row = sheet.getRow(i);

            for (int j = 0; j < colCount; j++) {
                Cell cell = row == null ? null : row.getCell(j);

                data[i - 1][j] = formatter.formatCellValue(cell);
            }
        }

        workbook.close();
        return data;
    }
}