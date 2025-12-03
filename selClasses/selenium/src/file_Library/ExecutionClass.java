package file_Library;

import java.io.IOException;

import org.testng.annotations.Test;

public class ExecutionClass {
	@Test
	public void Demo1() throws IOException {
		File_Lib f=new File_Lib();
		f.readDataProperty("./TestData/DemoCommonData.properties", "url");
		
		f.readDataExcel("./TestData/demoTestScript.xlsx", "sheet1", 1, 2);
		
		f.readDataExcel("./TestData/demoTestScript.xlsx", "sheet2", 1, 2);
		
		f.setCellData("./TestData/demoTestScript.xlsx", "sheet1", 2, 1, "t-shirt");
		
		f.setCellData("./TestData/demoTestScript.xlsx", "sheet2", 2, 2, "Electronics");
	}
}
