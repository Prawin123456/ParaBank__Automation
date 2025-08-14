package com.parabank.utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	
	public String readDataFromExcel(String sheet, int row, int cell) throws Exception {
        FileInputStream fis = new FileInputStream("testdata/credentials.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        String value = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
        wb.close();
        return value;
    }

}
