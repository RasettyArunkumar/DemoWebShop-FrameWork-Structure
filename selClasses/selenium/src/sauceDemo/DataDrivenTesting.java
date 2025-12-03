package sauceDemo;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataDrivenTesting {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");

		String filepath = "./TestData_Assignments/sauceloginData.xlsx";

		int rows = Utility_DDT.getRowCount(filepath, "loginData");

		String exp_url = "https://www.saucedemo.com/inventory.html";

		Sauce_Pom sp = new Sauce_Pom(driver);
		for (int i = 1; i <= rows; i++) {
			String userName = Utility_DDT.getCellData(filepath, "loginData", i, 0);
			String password = Utility_DDT.getCellData(filepath, "loginData", i, 1);

			System.out.println("the username is : " + userName);
			sp.getUserName().sendKeys(userName);
			Thread.sleep(2000);

			System.out.println("the password is : " + password);
			sp.getPwd().sendKeys(password);
			Thread.sleep(3000);
			sp.getLoginBtn().click();

			// validation
			if (driver.getCurrentUrl().equals(exp_url)) {
				sp.getMenu().click();

				sp.getLogout().click();

				System.out.println(i + ".test passed");
				Utility_DDT.setCellData(filepath, "loginData", i, 2, "passed");

			} else {
				System.out.println(i + ".test failed");
				Utility_DDT.setCellData(filepath, "loginData", i, 2, "failed");

				sp.getUserName().clear();
				Thread.sleep(3000);
				sp.getPwd().clear();
				Thread.sleep(2000);
			}
		}

		driver.quit();
	}
}
