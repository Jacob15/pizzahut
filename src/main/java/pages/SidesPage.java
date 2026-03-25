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

public class SidesPage {
	WebDriver driver;

	public SidesPage(WebDriver driver) {
		this.driver=driver;
        

	}
	public boolean verifySides() throws InterruptedException {
		//Thread.sleep(5000);
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(XpathRepository.SIDESPAGE))).isDisplayed();
		
	}
	public void additemsAndcheckoutprice() throws InterruptedException {
		driver.findElement(By.xpath(XpathRepository.ADDITEMS)).click();
		Thread.sleep(5000);
		try {
		WebElement element = driver.findElement(By.xpath(XpathRepository.CHECKOUTPRICE));
		if(element.isDisplayed()) {
			System.out.println("FAIL:Checkout price is show for items below 200");
		}else {
			System.out.println("PASS:Checkout price is not shown for items below 200");
		}}
		catch(NoSuchElementException e) {
			e.getStackTrace();
			System.out.println("PASS:Checkout price is not shown for items below 200");

		}
		driver.findElement(By.xpath(XpathRepository.DRINKSPAGE)).click();
		Thread.sleep(5000);
		
		
	}
}


