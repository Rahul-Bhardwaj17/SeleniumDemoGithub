package com.automation.data;

import com.automation.utils.ExcelUtils;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.DataProvider;

import java.io.IOException;
import org.apache.poi.ss.usermodel.Row;

public class TestDataProvider {

    @DataProvider(name = "excelData")
    public static Object[][] excelData() throws IOException {
        Sheet sheet = ExcelUtils.getSheet("test-data/testdata.xlsx", "LoginData");
        DataFormatter formatter = new DataFormatter();
        int rowCount = sheet.getPhysicalNumberOfRows();
        int columnCount = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rowCount - 1][columnCount];

        for (int rowIndex = 1; rowIndex < rowCount; rowIndex++) {
            Row row = sheet.getRow(rowIndex);
            for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
                data[rowIndex - 1][columnIndex] = formatter.formatCellValue(row.getCell(columnIndex));
            }
        }
        return data;
    }
}
