package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import locators.XpathRepository;

public class VoucherPopupPage {
WebDriver driver;
	
	public VoucherPopupPage(WebDriver driver) {
		this.driver=driver;
        

	}
	public void enterVoucherCode() throws InterruptedException {
		driver.findElement(By.xpath(XpathRepository.GIFTCARDNUMBER)).sendKeys("123456");
		driver.findElement(By.xpath(XpathRepository.GIFTCARDPIN)).sendKeys("123456");
		driver.findElement(By.xpath(XpathRepository.APPLYGIFTCARDBUTTON)).click();
		Thread.sleep(5000);
	}
	public void errormessageValidation() {
		WebElement element=driver.findElement(By.xpath(XpathRepository.ERRORMESSAGE));
		if(element.isDisplayed()) {
			System.out.println("PASS: INCORRECT PIN AND CARD NUMBER Combination");
		}
		else {
			System.out.println("FAIL:INCORRECT PIN AND CARD NUMBER COMBINATION doesn't appear");
			
		}
		driver.findElement(By.xpath(XpathRepository.CANCELBUTTON)).click();
		
	}
	public boolean verifyBasket() throws InterruptedException {
		//Thread.sleep(5000);
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(XpathRepository.YOURBASKET))).isDisplayed();
		
	}


}
