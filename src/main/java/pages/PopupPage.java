package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import locators.XpathRepository;


public class PopupPage {
	WebDriver driver;
	public PopupPage(WebDriver driver) {
		this.driver=driver;
	}
	public boolean verifySuggestion() throws InterruptedException {
		Thread.sleep(5000);
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(XpathRepository.SUGGESTION))).isDisplayed();
		
	}
	public void userDeliveryLocation(String LocationName) throws InterruptedException {
    	driver.findElement(By.xpath(XpathRepository.SUGGESTION)).sendKeys(LocationName);
		Thread.sleep(5000);
		driver.findElement(By.xpath(XpathRepository.SUGGESTION)).sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		driver.findElement(By.xpath(XpathRepository.SUGGESTION)).sendKeys(Keys.ENTER);
		Thread.sleep(3000);
	    System.out.println("User click on the suggestion list");
	    
    }
}
