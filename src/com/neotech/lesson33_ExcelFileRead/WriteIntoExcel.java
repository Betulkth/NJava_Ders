package com.neotech.lesson33_ExcelFileRead;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteIntoExcel {

	public static void main(String[] args) throws IOException {
		
		
		// lets get the location of our excel file
		
		String filePath = System.getProperty("user.dir") + "/test_data/Test (1).xlsx";
		
		
		// get the file
		FileInputStream fis = new FileInputStream(filePath);
		
		Workbook workbook = new XSSFWorkbook(fis);
	
		Sheet sheet = workbook.getSheet("TestData");
		
		// I want to add a new column called 'Country' to the first row
		
		sheet.getRow(0).createCell(0).setCellValue("Country");
		
		// I want to add a new row
		
		sheet.getRow(3).createCell(5).setCellValue("Betul");
		sheet.getRow(3).createCell(6).setCellValue("Karatas");
		
		// I want to add new sheet
		
		workbook.createSheet("Homework");
		
		// its time to save our changes to the excel file
		
		

		
		FileOutputStream fos = new FileOutputStream(filePath);
		
		workbook.write(fos);
		
		
		// close connections
				workbook.close();
				fos.close();
				fis.close();
			
		
		
		
		
		
		
		
		
		
		

	}

}
