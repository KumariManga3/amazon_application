package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Cart_Page extends Base_Page_Amazon{
  public Cart_Page(WebDriver driver) {
	  super(driver);
	  
  }
  @FindBy(xpath="//span[@class='a-button a-button-span11 a-button-base a-button-small']//a[contains(text(),'Go to Cart')]")
  WebElement GoToCart;
  
  @FindBy(xpath="//span[@class='a-truncate-cut' and contains(text(),'Logitech M186 Wireless Mouse')]")
  List<WebElement> productNames;

  @FindBy(xpath="//fieldset[@name='sc-quantity']//span[@data-a-selector='value']")
  List<WebElement> productQuantities;
  
  
  @FindBy(xpath = "//span[@class='a-truncate-cut' and contains(text(),'Logitech M186 Wireless Mouse')]")
  WebElement cartProductTitle;

  @FindBy(xpath="//span[@class='a-price a-text-price sc-product-price sc-white-space-nowrap a-size-medium']/span[contains(@aria-hidden,'true')]")  // Adjust if Amazon uses different selector
  WebElement cartProductPrice;

  @FindBy(xpath = "//fieldset[@name='sc-quantity']//span[@data-a-selector='value']")
  WebElement cartProductQuantity;

  @FindBy(xpath="//div[@data-name='Subtotals']//span[@id='sc-subtotal-amount-buybox']//span[contains(@class,'sc-price')]") // Subtotal element in cart
  WebElement cartProductSubtotal;
  
  public void clickGoToCart()
  {
	  GoToCart.click();
  }
  public int getProductCountByName(String productName) {
      int count = 0;
      for (WebElement product : productNames) {
          if (product.getText().equalsIgnoreCase(productName)) {
              count++;
          }
      }
      return count;
  }

  public int getProductQuantity(String productName) {
      for (int i = 0; i < productNames.size(); i++) {
          if (productNames.get(i).getText().equalsIgnoreCase(productName)) {
              return Integer.parseInt(productQuantities.get(i).getText());
          }
      }
      return 0; // product not found
  }
  // Methods
  public String getProductTitle() {
      return cartProductTitle.getText().trim();
  }

  public double getProductPrice() {
      String priceText = cartProductPrice.getText().replaceAll("[^0-9.]", ""); // remove ₹, $ etc
      return Double.parseDouble(priceText);
  }

  public int getProductQuantity() {
      return Integer.parseInt(cartProductQuantity.getText().trim());
  }

  public double getProductSubtotal() {
      String subtotalText = cartProductSubtotal.getText().replaceAll("[^0-9.]", "");
      return Double.parseDouble(subtotalText);
  }
  
}

