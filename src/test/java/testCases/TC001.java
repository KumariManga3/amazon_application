package testCases;



import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddToCart_Page;
import pageObjects.Cart_Page;
import pageObjects.Home_Page_Amazon;
import pageObjects.Product_Page_Amazon;
import testBase.Base_Class;
  
  public class TC001 extends Base_Class {

      @Test
      public void home() throws InterruptedException {
          System.out.println(driver.getCurrentUrl());

          // Step 1: Search for product
          Home_Page_Amazon hp = new Home_Page_Amazon(driver);
          hp.clickSearchBox();
          hp.setSearchData("wireless mouse");
          hp.submitData();
          hp.waitForSearchResults();

          System.out.println(driver.getCurrentUrl());

          // Step 2: Click on a product
          Product_Page_Amazon np = new Product_Page_Amazon(driver);
          np.clickOnTheItem();
          Thread.sleep(2000);

          // Step 3: Switch to new tab
          String originalTab = driver.getWindowHandle();
          for (String handle : driver.getWindowHandles()) {
              if (!handle.equals(originalTab)) {
                  driver.switchTo().window(handle);
                  break;
              }
          }

          // Step 4: Capture product details
          String title = np.getTitle();
          System.out.println("Product Title: " + title);
          String price = np.getPrice();
          System.out.println("Product Price: " + price);
          String productPageUrl = driver.getCurrentUrl();
          System.out.println(productPageUrl);

          // Step 5: Add to cart first time
          np.clickAddToCartButton();

          AddToCart_Page ap = new AddToCart_Page(driver);
          Assert.assertTrue(ap.isAddedToCartMessageVisible(), "'Added to Cart' message should be visible");

          System.out.println("'Added to Cart' message is visible");
          driver.get(productPageUrl);

          // Step 6: Add same product again
          np.clickAddToCartButton();
          Thread.sleep(3000);

          // Step 7: Go to cart
          Cart_Page cp = new Cart_Page(driver);
          cp.clickGoToCart();
          Thread.sleep(3000);

          // Step 8: Verify product not duplicated and quantity incremented
          int productCount = cp.getProductCountByName(title);
          int quantity = cp.getProductQuantity(title);

          System.out.println("Product count: " + productCount);
          System.out.println("Quantity: " + quantity);

          // Assertion 1: Product should appear only once
          Assert.assertEquals(productCount, 1, "Product should not be duplicated in cart");

          // Assertion 2: Quantity should be >= 2 (since we added twice)
          Assert.assertTrue(quantity >= 2, "Quantity should increment when the same product is added again");

          System.out.println("✅ Product is not duplicated, quantity increment verified.");

       // 1️⃣ Validate product title
       String expectedTitle = "Logitech M186 Wireless Mouse";
       String actualTitle = cp.getProductTitle();
       Assert.assertTrue(actualTitle.contains(expectedTitle), 
           "Product title mismatch. Expected to contain: " + expectedTitle + ", but found: " + actualTitle);

       // 2️⃣ Validate quantity = 2
       int quantity2 = cp.getProductQuantity();
       Assert.assertEquals(quantity2, 2, "Quantity should be 2 after adding twice");

       // 3️⃣ Validate subtotal = price × quantity
       double unitPrice = cp.getProductPrice();
       double subtotal = cp.getProductSubtotal();
       double expectedSubtotal = unitPrice * quantity2;

       // Sometimes rounding issues happen, so compare with delta
       Assert.assertEquals(subtotal, expectedSubtotal, 0.01, 
           "Subtotal mismatch. Expected: " + expectedSubtotal + ", but found: " + subtotal);

       System.out.println("✅ Product title, quantity, and subtotal verified successfully!");

//  public void home() throws InterruptedException
//  {
//	  System.out.println(driver.getCurrentUrl());
//	 
//	  Home_Page_Amazon hp=new Home_Page_Amazon(driver);
//	  hp.clickSearchBox();
//	  hp.setSearchData("wireless mouse");
//	  hp.submitData();
//	 // hp.waitForSearchResults(); (or)
//      hp.waitForSearchResults();
//      
//      System.out.println(driver.getCurrentUrl());
//	  
//      Product_Page_Amazon np=new Product_Page_Amazon(driver);
//      np.clickOnTheItem();
//      Thread.sleep(2000);
//  	  
//      // Store current tab
//	  String originalTab = driver.getWindowHandle();
//
//	  // Switch to the new tab
//	  for (String handle : driver.getWindowHandles()) {
//	      if (!handle.equals(originalTab)) {
//	          driver.switchTo().window(handle);
//	          break;
//	      }
//	  }
////      String title = np.getProductTitle();
////      System.out.println("Product Title: " + title); (or)
//      
//      String title = np.getTitle();
//      System.out.println("Product Title: " + title);
//
//      String price = np.getPrice();
//      System.out.println("Product Price: " + price);
//      String productPageUrl=driver.getCurrentUrl();
//      System.out.println(productPageUrl);
//      
//      np.clickAddToCartButton();
//     
//      AddToCart_Page ap=new AddToCart_Page(driver);
//      ap.isAddedToCartMessageVisible();
//
//      if (ap.isAddedToCartMessageVisible()) {
//          System.out.println("'Added to Cart' message is visible");
//      } else {
//          System.out.println("'Added to Cart' message NOT visible");
//      }
//      
//      System.out.println(driver.getCurrentUrl());
//      driver.get(productPageUrl);
//      System.out.println(driver.getCurrentUrl());
//      
//      np.clickAddToCartButton();
//      Thread.sleep(3000);
//      
//      Cart_Page cp=new Cart_Page(driver);
//      cp.clickGoToCart();
//      System.out.println(driver.getCurrentUrl());
//      Thread.sleep(3000);
  
  
	  
  }  
  }
