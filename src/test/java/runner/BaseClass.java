package runner;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ExcelUtility;


public class BaseClass {
	public WebDriver driver ;
	
    @BeforeMethod
    public void setup() {
        // Initialize the driver (consider using a Factory Pattern for multiple browsers)
        // System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
		System.setProperty("webdriver.chrome.driver", "D:\\jacob\\softwares\\chromedriver-win64\\chromedriver.exe");

        driver = new ChromeDriver();
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        
        //driver.get("https://www.pizzahut.co.in");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

	

	/*
	 * @Factory(dataProvider = "loginData")
	 * 
	 * 
	 * public BaseClass(String URL,String Name,WebDriver driver) throws
	 * InterruptedException { this.URL=URL; this.Name=Name; this.driver=driver;
	 * System.out.println("Login with: "+URL+"/"+Name);
	 * System.setProperty("webdriver.chrome.driver",
	 * "D:\\jacob\\softwares\\chromedriver-win64\\chromedriver.exe");
	 * 
	 * //WebDriverManager.chromedriver().setup(); driver=new ChromeDriver();
	 * driver.get(Name); driver.manage().window().maximize(); Thread.sleep(3000);
	 * 
	 * 
	 * 
	 * }
	 * 
	 * @DataProvider(name="loginData") public Object[][] getData() throws
	 * IOException{ String filePath = "LoginData.xlsx"; return
	 * ExcelUtility.getExcelData(filePath, "Sheet1"); }
	 * 
	 * @Test public void tearDown() { if(driver!=null) { driver.quit(); } }
	 */	

}
