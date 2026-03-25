package runner;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.ExcelUtility;


public class PizzaScenario2 extends BaseClass {
	
	
    
	

	@Test
	@Parameters({"location"})

	public void userDeliveryLocation(@Optional("Kodungaiyur chennai")String locationName) throws InterruptedException {
		
		

	
		
		WebElement element=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[4]/div/div/div/div[2]/form/div/div[1]/input"));
		element.sendKeys(locationName);
		element.sendKeys(Keys.ARROW_DOWN);
		element.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
	    System.out.println("User click on the suggestion list");


	}
	
	/*
	 * @Parameters({"location"}) public void
	 * setDeliveryLocation(@Optional("Kodungaiyur chennai")String locationName)
	 * throws InterruptedException {
	 * 
	 * WebElement element=driver.findElement(By.xpath(
	 * "//*[@id=\"app\"]/div/div[4]/div/div/div/div[2]/form/div/div[1]/input"));
	 * element.sendKeys(locationName); element.sendKeys(Keys.ARROW_DOWN);
	 * element.sendKeys(Keys.ENTER); Thread.sleep(3000);
	 * System.out.println("User click on the suggestion list");
	 * 
	 * }
	 */
	
	

	

}
