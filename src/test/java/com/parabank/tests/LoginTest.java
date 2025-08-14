package com.parabank.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import com.parabank.pages.LoginPage;
import com.parabank.utilities.ExcelFileUtility;
import com.parabank.utilities.PropertyFileUtility;
import com.parabank.utilities.WebDriverUtility;

public class LoginTest {

	@Test
	 public static void main(String[] args) throws Exception {
	        PropertyFileUtility pUtil = new PropertyFileUtility();
	        WebDriverUtility wUtil = new WebDriverUtility();
	        ExcelFileUtility eUtil = new ExcelFileUtility();

	        String browser = pUtil.readDataFromPropertyFile("browser");
	        String url = pUtil.readDataFromPropertyFile("url");

	        WebDriver driver = wUtil.launchBrowser(browser);
	        driver.get(url);

	        String username = eUtil.readDataFromExcel("Sheet1", 0, 0);
	        String password = eUtil.readDataFromExcel("Sheet1", 0, 1);

	        LoginPage lp = new LoginPage(driver);
	        lp.login(username, password);
	    }
}
