package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import locators.XpathRepository;

public class DrinksPage {
	WebDriver driver;
	
	public DrinksPage(WebDriver driver) {
		this.driver=driver;
        

	}
	public boolean verifyDrinks() throws InterruptedException {
		//Thread.sleep(5000);
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(XpathRepository.DRINKSPAGE))).isDisplayed();
		
	}
	public void addtwoDrinksAndNavigatetoCheckout() throws InterruptedException {
		driver.findElement(By.xpath(XpathRepository.DRINKSONE)).click();
		driver.findElement(By.xpath(XpathRepository.DRINKSTWO)).click();
		
		driver.findElement(By.xpath(XpathRepository.CHECKOUTBUTTON)).click();
		Thread.sleep(5000);
		
		
		
	}

}
