package com.automation.utils;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import java.io.File;
import java.io.IOException;

public class ExcelUtils {
    public static Sheet getSheet(String filePath, String sheetName) throws IOException {
        File dest = new File(filePath);
        Workbook wb = WorkbookFactory.create(dest);
        return wb.getSheet(sheetName);
    }
}
