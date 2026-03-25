package base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ExcelUtility;

public class BaseTest {
	public WebDriver driver;
	@BeforeMethod
	public void setup() throws InterruptedException, IOException {
		//WebDriverManager.chromedriver().setup();
		//System.setProperty("webdriver.chrome.driver", "D:\\jacob\\softwares\\chromedriver-win64\\chromedriver.exe");

		driver=new ChromeDriver();
		driver.manage().deleteAllCookies();

		driver.manage().window().maximize();

		String url=ExcelUtility.getData(1, 0);

		
		driver.get(url);
		Thread.sleep(5000);		
	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
