package dataproviders;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.reporters.jq.Main;

public class ReadDataFromExcel {
	@DataProvider(name="readdata")
	public String[][] readdatafrmfile() throws Exception{
		File create=new File("C:/Users/HOME/Pictures/Screenshots/Book1.xlsx");
		//System.out.println(create.exists());
		FileInputStream input=new FileInputStream(create);
		XSSFWorkbook workbook=new XSSFWorkbook(input);
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		int noofrows=sheet.getPhysicalNumberOfRows();
		int noofcolumns=sheet.getRow(0).getLastCellNum();
		System.out.println(noofrows+","+noofcolumns);
		String[][] sheetdata = new String[noofrows-1][noofcolumns]; 
		for(int i=0;i<noofrows-1;i++){
			for(int j=0;j<noofcolumns;j++) {
				DataFormatter data=new DataFormatter();
				sheetdata[i][j]=data.formatCellValue(sheet.getRow(i+1).getCell(j));
				//System.out.println(sheet.getRow(i).getCell(j).getStringCellValue());
				//System.out.println(sheetdata[i][j]);
			}
			//System.out.println();
		}
		
		
		
		workbook.close();
		input.close();
		/*
		 * for(String[] dataarr:sheetdata) {
		 * System.out.println(Arrays.toString(dataarr)); }
		 */
		return sheetdata;
		
	}

}
