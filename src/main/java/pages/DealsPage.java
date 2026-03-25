package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import locators.XpathRepository;

public class DealsPage {
	WebDriver driver;

	public DealsPage(WebDriver driver) {
		this.driver=driver;
        PageFactory.initElements(driver, this); 

	}
	public boolean verifyDeals() throws InterruptedException {
		//Thread.sleep(5000);
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(XpathRepository.DEALSPAGE))).isDisplayed();
		
	}
	public void validateDealsAndNavigateSidePage() throws InterruptedException {
		String expected=driver.getCurrentUrl();
		if(expected.contains("deals")) {
			System.out.println("PASS: Deals Page has Deals URL");
		}else {
			System.out.println("FAIL:Deals page doesn't have deals URL");
		
		
	}
		driver.findElement(By.xpath(XpathRepository.SIDESPAGE)).click();
		Thread.sleep(5000);
}
}
