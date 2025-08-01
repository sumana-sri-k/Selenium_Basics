package com.cts.selenium.t17_excel_poi;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtil {
    public static void readExcelData(String testcaseName){
        try(FileInputStream fis=new FileInputStream("testdata/purchaseapp.testdata.xlsx")){
            Workbook wb= WorkbookFactory.create(fis);
            Sheet s=wb.getSheet("Sheet1");
            //Sheet s=wb.getSheetAt(0);
            int rowCount=s.getPhysicalNumberOfRows();
            for(int eachRow=1;eachRow<rowCount;eachRow++){
                Row r=s.getRow(eachRow);
                int cellCount=r.getPhysicalNumberOfCells();
                String tcn=r.getCell(2).getStringCellValue().trim();
                String tcrunStatus=r.getCell(3).getStringCellValue().trim();
                if(tcn.equalsIgnoreCase(testcaseName) && tcrunStatus.equalsIgnoreCase("y")){
                    for(int eachCell=4;eachCell<cellCount;eachCell++){
                        String celldata=r.getCell(eachCell).getStringCellValue();
                        System.out.println(celldata+"\t");
                    }
                    System.out.println();
                }
            }
        }catch(IOException ioe){

        }
    }

    public static void main(String[] args) {
        ExcelUtil.readExcelData("VerifyHomePageTitle");
    }
}
