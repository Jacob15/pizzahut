package runner;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Optional;

import pages.DealsPage;

public class UserSuggestion {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"app\"]/div/div[4]/div/div/div/div[2]/form/div/div[1]/input")
    WebElement suggestionList;
	public UserSuggestion(WebDriver driver) {
		this.driver=driver;
        PageFactory.initElements(driver, this); 

	}
	public DealsPage userDeliveryLocation(String LocationName) throws InterruptedException {
    	suggestionList.sendKeys(LocationName);
		Thread.sleep(5000);
		suggestionList.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(3000);
		suggestionList.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
	    System.out.println("User click on the suggestion list");
	    return new DealsPage(driver);
    }
	

}
