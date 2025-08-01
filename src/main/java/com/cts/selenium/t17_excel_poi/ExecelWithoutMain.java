package com.cts.selenium.t17_excel_poi;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;

public class ExecelWithoutMain {
    @DataProvider(name="pagedata")
    public static String[][] readExcelData(Method testCaseName) {
        ArrayList<String[]> allRowsTestData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream("testdata/purchaseapp.testdata.xlsx")) {
            Workbook wb = WorkbookFactory.create(fis);
            Sheet s = wb.getSheet("Sheet1");
            //wb.getSheetAt(0);   ->  This also works instead of the above line.
            //Sheet s=wb.getSheetAt(0);
            int rowCount = s.getPhysicalNumberOfRows();
            for (int eachRow = 1; eachRow < rowCount; eachRow++) {
                Row r = s.getRow(eachRow);
                int cellCount = r.getPhysicalNumberOfCells();
                String tcn = r.getCell(2).getStringCellValue().trim().replaceAll(" ", "").toLowerCase();
                String tcnrunStatus = r.getCell(3).getStringCellValue();
                if (tcn.equalsIgnoreCase(testCaseName.getName().toLowerCase()) && tcnrunStatus.equalsIgnoreCase("Y")) {
                    ArrayList<String> allCellsData = new ArrayList<>();

                    for (int eachCell = 4; eachCell < cellCount; eachCell++) {
                        String celldata = r.getCell(eachCell).getStringCellValue();
                        allCellsData.add(celldata);
                    }
                    allRowsTestData.add(allCellsData.toArray(new String[0]));
                }
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());;
        }
        return allRowsTestData.toArray(new String[0][0]);
    }

    @Test(dataProvider="pagedata", dataProviderClass=ExecelWithoutMain.class)
    public void verifyHomePageTitle(String[] eachRowData){
        System.out.println(Arrays.toString(eachRowData));
    }

    @Test(dataProvider="pagedata", dataProviderClass=ExecelWithoutMain.class)
    public void verifyThePriceValueInTextMessageWhenHideSelected(String[] eachRowData){
        System.out.println(Arrays.toString(eachRowData));
    }
}

