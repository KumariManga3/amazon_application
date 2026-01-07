package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Product_Page_Amazon extends Base_Page_Amazon{
	
	WebDriverWait wait;
   public Product_Page_Amazon(WebDriver driver) 
   {
		super(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		
	}
   
   @FindBy(xpath="//h2[normalize-space()='Logitech M186 Wireless Mouse, 2.4GHz with USB Mini Receiver, 12-Month Battery Life, 1000 DPI Optical Tracking, Ambidextrous, Compatible with PC, Mac, Laptop']")
   WebElement clickOnTheItem;
   @FindBy(xpath="//span[@class='a-size-large product-title-word-break']")
   WebElement validateTitle;
   @FindBy(xpath="//span[normalize-space()='399']")
   WebElement validatePrice; 
   
   //adding to the cart
   @FindBy(css="input#add-to-cart-button")
   WebElement AddToCart;
   
   public void clickOnTheItem()
   {
	  // wait.until(ExpectedConditions.elementToBeClickable(clickOnTheItem)).click();
	   clickOnTheItem.click();
	  // wait.until(ExpectedConditions.visibilityOf(clickOnTheItem));
   }
   
//   public String getProductTitle() {
//       WebElement titleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
//           By.cssSelector("span#productTitle")
//       ));
//       return titleElement.getText();
//   } 
      //    (or)
 
   public String getTitle() throws InterruptedException
   {
	   return wait.until(ExpectedConditions.visibilityOf( validateTitle)).getText();
   }
   public String getPrice() throws InterruptedException
   {
	   return wait.until(ExpectedConditions.visibilityOf(validatePrice)).getText();
	   
   }
   
   public void clickAddToCartButton()
   {
	   AddToCart.click();
   }

}
