package stepdefinitions;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition {
	//private static WebDriver driver;
	WebDriver driver=new ChromeDriver();

	/*
	 * public void beforeScenario() { openBrowser("chrome"); } public static
	 * WebDriver openBrowser(String browserType) {
	 * if(browserType.equalsIgnoreCase("chrome")){ Map<String, Object> prefs = new
	 * HashMap<>(); // 1 = Allow, 2 = Block
	 * prefs.put("profile.default_content_setting_values.geolocation", 1);
	 * 
	 * ChromeOptions options = new ChromeOptions();
	 * options.setExperimentalOption("prefs", prefs);
	 * 
	 * // If using Selenium 4.6+, the driver management is automatic driver = new
	 * ChromeDriver(options);
	 * 
	 * } return driver;
	 	}*/
	@Given("User launch pizzahut application with {string}")
	public void user_launch_pizzahut_application_with(String string) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions

        //driver.get("https://website-that-asks-for-location.com");
		driver.get(string);
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		Thread.sleep(2000);
	    
	}

	@When("User wait for auto location black pop up screen")
	public void user_wait_for_auto_location_black_pop_up_screen() {
	    // Write code here that turns the phrase above into concrete actions
		try {
			
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Alert alert =driver.switchTo().alert(); // Wait for the alert to appear
		System.out.println("Alert is present");
		alert.accept();
		}
		catch(NoAlertPresentException e) {
			e.printStackTrace();
		}
		catch(TimeoutException e){
			System.out.println("Alert is not present");
			e.printStackTrace();
			
		}
		finally {
			//user_see_pop_up_for_delivery_asking_for_enter_location();
			System.out.println("Finally executing the cases");
		}
        
		
	    
	}

	@Then("User close the pop up screen")
	public void user_close_the_pop_up_screen() {
	    // Write code here that turns the phrase above into concrete actions
	    //driver.switchTo().alert().accept();
		System.out.println("User in close the pop up screen");
	}

	@Then("User see pop up for delivery asking for enter location")
	public void user_see_pop_up_for_delivery_asking_for_enter_location() {
	    // Write code here that turns the phrase above into concrete actions
		String mainWindowHandle = driver.getWindowHandle();

		Set<String> allWindowHandles = driver.getWindowHandles();

		for (String handle : allWindowHandles) {
		    if (!handle.equals(mainWindowHandle)) {
		        driver.switchTo().window(handle); // Switch to the new window
		        // Perform actions in the new window
		        // driver.findElement(By.id("someElement")).click();
		         // Close the new window
		        
		    }
		}
		System.out.println("User entering into the popup");
		
	    
	}

	@Then("User type address as {string}")
	public void user_type_address_as(String string) throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		WebElement element=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[4]/div/div/div/div[2]/form/div/div[1]/input"));
		element.click();
		element.sendKeys(string);
		System.out.println("User entered the address as string");
		Thread.sleep(5000);
	    
	}

	@Then("User select first auto populate drop down option")
	
	public void user_select_first_auto_populate_drop_down_option() throws InterruptedException {
		System.out.println("User wait for the suggestion list");
		WebElement element=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[4]/div/div/div/div[2]/form/div/div[1]/input"));
		element.sendKeys(Keys.ARROW_DOWN);
		element.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
	    System.out.println("User click on the suggestion list");
	}

	@When("User navigate to details page")
	public void user_navigate_to_details_page() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		Thread.sleep(5000);
		System.out.println(("User in the deals page"));
		Thread.sleep(5000);
		
	    
	}

	@Then("User validate vegetarian radio button flag is off")
	public void user_validate_vegetarian_radio_button_flag_is_off() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("User validating the radio button flag is off");
		WebElement element=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div[3]/div[2]/div[1]/div/div/span[2]/span"));
		if(element.isSelected()) {
			System.out.println("Vegetarian radio button flag is on");
			
		}
		else {
			System.out.println("Vegetarian radio button flag is off");
		}
	    
	}

	@Then("User clicks on Pizzas menu bar option")
	public void user_clicks_on_pizzas_menu_bar_option() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div[3]/div[1]/div/a[2]/span")).click();
		System.out.println("User clicked the pizza menu");
	    Thread.sleep(5000);
	}

	@When("User select add button of any pizza from recommended")
	public void user_select_add_button_of_any_pizza_from_recommended() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		
		driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[1]/div[3]/div[2]/div[2]/span/div[1]/a[1]/div[3]/div/button/span[1]/span")).click();
	    System.out.println("User selected add button of any pizza");
	    Thread.sleep(3000);
	}

	@Then("User see that the pizza is getting added under your basket")
	public void user_see_that_the_pizza_is_getting_added_under_your_basket() {
	    // Write code here that turns the phrase above into concrete actions
		//Scroll to the specified element
		
	 String actual="Your Basket";
	 String text=   driver.findElement(By.xpath("//*[@id=\"basket\"]/h2/span")).getText();
	 if(text.equals(actual)) {
		 System.out.println("User see that the pizza is getting added under basket");
	 }
	 else {
		 System.out.println("Pizza is not getting added under basket");
	 }
	}

	@Then("User validate pizza price plus Tax is checkout price")
	public void user_validate_pizza_price_plus_tax_is_checkout_price() {
	    // Write code here that turns the phrase above into concrete actions
		String actual="Subtotal";
		String text=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[2]/div/div[2]/div[2]/div/div[1]/span[1]/span")).getText();
	    if(text.equals(actual)) {
	    	System.out.println("Total amount is present");
	    }
	    else {
	    	System.out.println("Total amount is not present");
	    }
	    String taxActual="Total Tax";
	    String taxText=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[2]/div/div[2]/div[2]/div/div[3]/div/span[1]/span")).getText();
	    if(taxActual.equals(taxText)) {
	    	System.out.println("Total Tax is present");
	    }else {
	    	System.out.println("Total Tax is not present");
	    }
	}

	@Then("User validate checkout button contains Item count")
	public void user_validate_checkout_button_contains_item_count() {
	    // Write code here that turns the phrase above into concrete actions
		WebElement element=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[2]/div/div[2]/div[3]/div/div/div/a/span[1]/span"));
		
		if(element.getText().equals("1 item")) {
			System.out.println("Element 1 item present in the checkout");
		}
		else {
			System.out.println("Element 1 item is not present in the checkout");
		}
	    
	}

	@Then("User validate checkout button contains total price count")
	public void user_validate_checkout_button_contains_total_price_count() {
	    // Write code here that turns the phrase above into concrete actions
	    WebElement element=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[2]/div/div[2]/div[3]/div/div/div/a/span[3]/span"));
	    if(!element.getText().isEmpty()) {
	    	System.out.println("Total price amount is present in the check out button");
	    }else {
	    	System.out.println("Total price amount in the check out button is not present");
	    }
	}

	@Then("User clicks on drinks option")
	public void user_clicks_on_drinks_option() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		WebElement carousel=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[2]/div/div[2]/div[1]/div[2]/div[3]/button/div[2]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", carousel);
		Thread.sleep(2000);
		
		

	}

	@Then("User select pepsi option to add into the basket")
	public void user_select_pepsi_option_to_add_into_the_basket() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[2]/div/div[2]/div[1]/div[2]/div[3]/button/div[2]/div/div/span")).click();
		
	    
	}

	@Then("User see two items are showing under checkout button")
	public void user_see_items_are_showing_under_checkout_button() {
	    // Write code here that turns the phrase above into concrete actions
		String items=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[2]/div/div[2]/div[3]/div/div/div/a/span[1]/span")).getText();
		String expected="2 items";
		if(items.equals(expected)) {
			System.out.println("User see two items are showing under checkout button");
		}
		else {
			System.out.println("User see two items are not showing under checkout button");
		}
	    
	}

	@Then("User see total price is more than before")
	public void user_see_total_price_is_more_than_before() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		String actual="₹356.00";
		String expected=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[2]/div/div[2]/div[2]/div/div[1]/span[2]")).getText();
		if(actual.equals(expected)) {
			System.out.println("Total price is more than before");
		}
		else {
			System.out.println("Total price is not more than before");
		}
	    Thread.sleep(3000);
	}

	@Then("User remove the pizza item from basket")
	public void user_remove_the_pizza_item_from_basket() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		
		//WebElement element = driver.findElement(By.id("elementId"));
		//driver.findElement(By.xpath("//*[@id=\"basket\"]/div[4]/div/div[1]/button[2]")).click();

        WebElement element = driver.findElement(By.xpath("//*[@id=\"basket\"]/div[3]/div/div[1]/a"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // Scrolls until the element is in view
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        if(element.isDisplayed()) {
        System.out.println("Pizza item is displayed in the scroll bar");	
        Thread.sleep(5000);
		driver.findElement(By.xpath("//*[@id=\"basket\"]/div[3]/div/div[1]/button[2]")).click();
		System.out.println("User removed the pizza item from basket");
        }
        else {
        	System.out.println();
        }
        Thread.sleep(5000);
	}

	@Then("see Price tag got removed from the checkout button")
	public void see_price_tag_got_removed_from_the_checkout_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		try {
		WebElement element=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[2]/div/div[2]/div[3]/div/div/div/a/span[3]/span"));
		if(element.isDisplayed()) {
			System.out.println("Price tag got removed from the checkout button");
			
		}
		else {
			System.out.println("Price tag not removed from the checkout button");
		}
		}
		catch(NoSuchElementException e){
			System.out.println("Price tag is removed from the checkout button");
		}
	}

	@Then("User see one item showing in checkout button")
	public void user_see_item_showing_in_checkout_button() {
	    // Write code here that turns the phrase above into concrete actions
		String expected=driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[2]/div/div[2]/div[3]/div[2]/div/div/button/span[1]/span")).getText();
		String actual="1 item";
		if(expected.equals(actual))
		{
			System.out.println("User see 1 item showing in checkout button");
		}
		else {
			System.out.println("User doesn't see 1 item showing in checkout button");
		}
		
	    
	}

	@Then("User clicks on Checkout button")
	public void user_clicks_on_checkout_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[1]/div[2]/div/div[2]/div[3]/div[2]/div/div/button")).click();
		System.out.println("User clicked on the checkout button");
		Thread.sleep(3000);
	    
	}

	@Then("User see the minimum order required pop up is getting displayed")
	public void user_see_the_minimum_order_required_pop_up_is_getting_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		String element=driver.findElement(By.xpath("/html/body/div[6]/div/div/div/h3/span")).getText();
		if(element.equals("You're only ₹143.00 away from minimum delivery spend")) {
			System.out.println("Minimum delivery spend alert is present");
		}
		else {
			System.out.println("No such alert present");
		}
		driver.quit();
	    
	}



}
