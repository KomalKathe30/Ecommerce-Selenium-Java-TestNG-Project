package ExcelFiles;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Read_Excel {
	public static void main (String [] args) {
		File file = new File ("C:\\Automation2025\\Data_Driven_Testing/File1.xlsx");
		XSSFWorkbook wkbook;
		XSSFSheet sheet;
		
		try {
			FileInputStream excel = new FileInputStream (file);
			wkbook = new XSSFWorkbook(excel);
			sheet = wkbook.getSheet("Sheet1");
		    System.out.println(sheet.getRow(2).getCell(2));
		}catch(IOException e) {
			System.out.println(e.getMessage());
		}
	
	}

}
