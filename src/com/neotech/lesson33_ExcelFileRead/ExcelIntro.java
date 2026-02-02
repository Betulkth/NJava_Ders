package com.neotech.lesson33_ExcelFileRead;

import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelIntro {

	public static void main(String[] args) throws IOException {
		//String filePath = "C:/Users/betul/eclipse-workspace_b3/JavaDersler/test_data/Test (1).xlsx";

		// lets get the location of our excel file
		String projectPath = System.getProperty("user.dir");
		System.out.println(projectPath);
		
		String filePath = projectPath + "/test_data/Test (1).xlsx";
		System.out.println(filePath);

		// Create a workbook object (the excel file)
		Workbook book = new XSSFWorkbook(filePath);

		// create a sheet object
		Sheet testData = book.getSheet("TestData");

		// Access certain row within the sheet
		Row firstRow = testData.getRow(0);

		// lets create a certain cell within the row
		Cell cell = firstRow.getCell(1);

		// lets get the data inside the cell object
		String infoInCell = cell.toString();
		System.out.println(infoInCell);

		// how do i get NY?
    	Row rowNy = testData.getRow(2);
		Cell nyCell = rowNy.getCell(3);
		String cellValue = nyCell.toString();
		System.out.println(cellValue);

		// lets get Garfield using method chaining
		String cellValue2 = testData.getRow(1).getCell(2).toString();
		System.out.println(cellValue2);

		// how do i get a numeric value from the cell?
		double cellDoubleValue = testData.getRow(1).getCell(4).getNumericCellValue();
		System.out.println(cellDoubleValue);

		// we can convert it into an integer  double -> int oldu
		int intValue = (int) cellDoubleValue;
		System.out.println(intValue);
	}

}
