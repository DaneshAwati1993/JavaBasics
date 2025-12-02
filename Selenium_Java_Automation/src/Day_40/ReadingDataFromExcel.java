package Day_40;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//Excel file -- WorkBook --- Sheets --- Row -- cells

public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException {

		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\DataFiles\\Testing.xlsx");
		
		XSSFWorkbook workbook=new XSSFWorkbook(file);
		
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		
		int TotalRows=sheet.getLastRowNum();
		int TotalCells=sheet.getRow(1).getLastCellNum();
		
		System.out.println("Total Number of Rows : "+TotalRows);
		System.out.println("Total Number of Cells : "+TotalCells);

		
		
		
		
		
	}

}
