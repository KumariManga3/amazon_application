package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddToCart_Page extends Base_Page_Amazon {
	
	WebDriverWait wait;
	
	public AddToCart_Page (WebDriver driver)
	{
		super(driver);
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	
	
	 @FindBy(xpath ="//*[@id='sw-atc-details-single-container']//h1[contains(text(),'Added to cart')]")
	   WebElement addedToCartMessage;
	 //*[@id='sw-atc-details-single-container']//h1[contains(text(),'Added to cart')] (or)
//	  @FindBy(xpath="//NATC_SMART_WAGON_CONF_MSG_SUCCESS")
//	 WebElement addedToCartContainer;
	 
	/*  public boolean isAddedToCartMessageVisible() {
     try {
         // Wait for the container to appear
         WebElement container = wait.until(ExpectedConditions.visibilityOf(addedToCartContainer));
         
         // Find the h1 inside the container
         WebElement message = container.findElement(By.tagName("h1"));
         
         // Return true if it contains "Added to cart"
         return message.getText().trim().equalsIgnoreCase("Added to cart");
     } catch (Exception e) {
         return false;
     }
     }*/
	 
/*  public boolean isAddedToCartMessageVisible() {
   try {
       WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(
           By.xpath("//h1[contains(text(),'Added to Cart')]")
       ));
       return message.isDisplayed();
   } catch (Exception e) {
       return false;
   }
   (or)
   public boolean isAddedToCartMessageVisible() {
	    try {
	        return wait.until(ExpectedConditions.visibilityOf(AddToCart)).isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	}*/
	 
/*public boolean isAddedToCartMessageVisible() {
    try {
        // Wait for the overlay container first
        WebElement overlay = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[@id='sw-atc-details-single-container']")  // overlay container ID
        ));

        // Then check the message inside
        WebElement message = overlay.findElement(By.tagName("h1"));
        return message.getText().contains("Added to Cart");
    } catch (Exception e) {
        return false;
    }
}*/
	 
	   public boolean isAddedToCartMessageVisible() {
	       try {
	           return wait.until(ExpectedConditions.visibilityOf(addedToCartMessage)).isDisplayed();
	       } catch (Exception e) {
	           return false;
	       }
	   }

	   

}
