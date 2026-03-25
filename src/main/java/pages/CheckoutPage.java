package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import locators.XpathRepository;

public class CheckoutPage {
	WebDriver driver;
	
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
        

	}
	public boolean verifyUPIRadio() throws InterruptedException {
		//Thread.sleep(5000);
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(XpathRepository.UPIRADIOBUTTON))).isDisplayed();
		
	}
	public void validatingUPIAndCash() throws InterruptedException {
		WebElement element=driver.findElement(By.xpath(XpathRepository.UPIRADIOBUTTON));
		if(element.isSelected()) {
			System.out.println("PASS: UPI Radio button is selected by default");
		}
		else {
			System.out.println("FAIL: UPI Radio button is not selected by default");
		}
		WebElement elementCheck=driver.findElement(By.xpath(XpathRepository.IAGREECHECKBOX));
		if(elementCheck.isSelected()) {
			System.out.println("PASS: I Agree Checkbox is selected by default");
		}
		else {
			System.out.println("FAIL: I Agree checkbox is not selected by default");
		}
		
		
		WebElement cashLink=driver.findElement(By.xpath(XpathRepository.PAYBYCASHLINK));
		if(cashLink.isDisplayed()) {
			System.out.println("PASS: Sign in to pay by cash link is found");
		}else {
			System.out.println("Fail: Sign in to pay by cash is not found");
		}
			
		Thread.sleep(5000);
		
		
		
	}
	public void enteringNameAndEmailAddress() {
		driver.findElement(By.xpath(XpathRepository.CHECKOUTNAME)).sendKeys("Jacob Abraham");
		driver.findElement(By.xpath(XpathRepository.CHECKOUTMOBILE)).sendKeys("99463564122");
		driver.findElement(By.xpath(XpathRepository.CHECKOUTEMAIL)).sendKeys("xyz@gmail.com");
		
		//Apply gift card link
		driver.findElement(By.xpath(XpathRepository.APPLYGIFTCARD)).click();;

		
		
	}
}
