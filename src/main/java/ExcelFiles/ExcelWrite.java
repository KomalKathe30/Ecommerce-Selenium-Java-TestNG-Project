package ExcelFiles;
import java.io.FileOutputStream;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;

public class ExcelWrite {
    public static void main(String[] args) {
        try {
            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Sheet1");

            Row row = sheet.createRow(0);
            Cell cell = row.createCell(0);
            cell.setCellValue("Hello Komal");

            FileOutputStream file = new FileOutputStream("Testng.xlsx");
            workbook.write(file);
            file.close();
            workbook.close();

            System.out.println("Excel file created successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}