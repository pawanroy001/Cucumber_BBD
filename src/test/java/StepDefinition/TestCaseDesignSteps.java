//package StepDefinition;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//public class TestCaseDesignSteps {
//	
//	
//	WebDriver driver;
//	
//	
//	@Given("User Should Open Chrome Browser")
//	public void user_should_open_chrome_browser() {
//	    
//	    driver = Helper.startBrowser("chrome");
//	    driver.manage().window().maximize();
//	    
//	}
//
//	@When("User Should Enter Url in Broswer")
//	public void user_should_enter_url_in_broswer() {
//		driver.get("https://accounts.saucelabs.com/am/XUI/#login/");
//		
//		
//		
//	    
//	}
//
//	@When("User Should Navigate Home Page")
//	public void user_should_navigate_home_page() {
//	   
//	}
//
//	@When("Enter Username ans Password in Edit Box")
//	public void enter_username_ans_password_in_edit_box() {
//	    
//	}
//
//	@When("Click on Login PushButton")
//	public void click_on_login_push_button() {
//	    
//	}
//
//	@Then("Message Display Swag Labs Successfully")
//	public void message_display_swag_labs_successfully() {
//	    
//	}
//
//	@Then("Place handover on Sauce Lab BackPack item and Click")
//	public void place_handover_on_sauce_lab_back_pack_item_and_click() {
//		
//	}
//
//	@Then("Click on Add To Cart PushButton")
//	public void click_on_add_to_cart_push_button() {
//	   
//	}
//
//	@Then("Click on Continue Shopping PushButton")
//	public void click_on_continue_shopping_push_button() {
//	   
//	}
//
//	@Then("User Should Place handover on Sauce Labs Bike Light item")
//	public void user_should_place_handover_on_sauce_labs_bike_light_item() {
//	    
//	}
//
//	@Then("Click On Checkout")
//	public void click_on_checkout() {
//	   
//	}
//
//	@Then("User Should Quit Swag Labs Application")
//	public void user_should_quit_swag_labs_application() {
//	    driver.quit();
//	}
//
//
//}	



package StepDefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert; 

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TestCaseDesignSteps {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    @Given("User Should Open Chrome Browser")
    public void user_should_open_chrome_browser() {
        driver = Helper.startBrowser("edge"); 
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        actions = new Actions(driver);
    }

    @When("User Should Enter Url in Broswer")
    public void user_should_enter_url_in_broswer() {
       
        driver.get("https://www.saucedemo.com/");
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
    }

    @When("User Should Navigate Home Page")
    public void user_should_navigate_home_page() {
      
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
    }

    @When("Enter Username ans Password in Edit Box")
    public void enter_username_ans_password_in_edit_box() {
        
        wait.until(ExpectedConditions.elementToBeClickable(By.id("user-name"))).sendKeys("visual_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
    }

    @When("Click on Login PushButton")
    public void click_on_login_push_button() {
        driver.findElement(By.id("login-button")).click();
    }

    @Then("Message Display Swag Labs Successfully")
    public void message_display_swag_labs_successfully() {
      
        WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".app_logo")));
        Assert.assertEquals(logo.getText().trim(), "Swag Labs", "App logo should show 'Swag Labs'");

        boolean productsVisible = wait.until(
            ExpectedConditions.textToBePresentInElementLocated(By.cssSelector(".title"), "Products")
        );
        Assert.assertTrue(productsVisible, "Products page should be visible after login");
    }

    @Then("Place handover on Sauce Lab BackPack item and Click")
    public void place_handover_on_sauce_lab_back_pack_item_and_click() {
       
        By backpackName = By.xpath("//div[normalize-space()='Sauce Labs Backpack']");
        WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(backpackName));
        actions.moveToElement(item).perform();
        item.click();
    }

    @Then("Click on Add To Cart PushButton")
    public void click_on_add_to_cart_push_button() {
        
        try {
           
            wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[data-test='add-to-cart']")
            )).click();
        } catch (TimeoutException e) {
           
            wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[data-test='add-to-cart-sauce-labs-backpack']")
            )).click();
        }

      
        wait.until(ExpectedConditions.elementToBeClickable(By.id("shopping_cart_container"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cart_list")));
    }

    @Then("Click on Continue Shopping PushButton")
    public void click_on_continue_shopping_push_button() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("continue-shopping"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".inventory_list")));
    }

    @Then("User Should Place handover on Sauce Labs Bike Light item")
    public void user_should_place_handover_on_sauce_labs_bike_light_item() {
        By bikeLightName = By.xpath("//div[normalize-space()='Sauce Labs Bike Light']");
        WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(bikeLightName));
        actions.moveToElement(item).perform();

        // (Optional) If you want to add it to cart as well, uncomment below:
        driver.findElement(By.cssSelector("button[data-test='add-to-cart-sauce-labs-bike-light']")).click();
    }

    @Then("Click On Checkout")
    public void click_on_checkout() {
       
        wait.until(ExpectedConditions.elementToBeClickable(By.id("shopping_cart_container"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();

       
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name"))).sendKeys("Pawan");
        driver.findElement(By.id("last-name")).sendKeys("Kumar");
        driver.findElement(By.id("postal-code")).sendKeys("110001");
        driver.findElement(By.id("continue")).click();

        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
    }

    @Then("User Should Quit Swag Labs Application")
    public void user_should_quit_swag_labs_application() {
        if (driver != null) {
            driver.quit();
        }
    }
}
