package Com.training.selenium;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileReading {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		//Reading the file path
		FileInputStream file=new FileInputStream("C:\\sheet1.xlsx");
		
		//create workbook object
		
		XSSFWorkbook workbook=new XSSFWorkbook(file);
		
		XSSFSheet sheet=workbook.getSheet("sheet1");
		
		Row row=sheet.getRow(2);
		System.out.println(row.getCell(1));
		
		int rowcount=sheet.getPhysicalNumberOfRows();
		System.out.println(rowcount);
		
		for(int i=0;i<rowcount;i++) {
			Row row1=sheet.getRow(i);
			
			for(int j=0;j<row1.getPhysicalNumberOfCells();j++) {
				Cell cell=row1.getCell(j);
				System.out.print(cell.getStringCellValue() + "\t");
			}
			System.out.println();
		}
		
		
	}

}
