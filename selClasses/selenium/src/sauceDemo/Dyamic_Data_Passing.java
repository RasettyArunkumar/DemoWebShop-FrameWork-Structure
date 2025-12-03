package sauceDemo;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Dyamic_Data_Passing {
	public static void main(String[] args) throws IOException {
		FileOutputStream file = new FileOutputStream("./TestData/myfile.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook();

		Sheet sheet = wb.createSheet("dynamic data");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no of rows: ");
		int rows = sc.nextInt();
		System.out.println("Enter no of cells: ");
		int cells = sc.nextInt();
		System.out.println("Enter the data: ");

		for (int r = 0; r < rows; r++) {
			Row current_Row = sheet.createRow(r);
			for (int c = 0; c < cells; c++) {
				Cell current_cell = current_Row.createCell(c);
				current_cell.setCellValue(sc.next());
			}
		}
	
		wb.write(file);
		wb.close();
		file.close();
		System.out.println("Data entered successfully see in excel sheet");
	}
}
