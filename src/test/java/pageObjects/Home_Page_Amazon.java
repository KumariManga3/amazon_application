package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Home_Page_Amazon extends Base_Page_Amazon {
	WebDriverWait wait;
    public Home_Page_Amazon(WebDriver driver)
    {
    	super(driver);
    	this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }
    
    @FindBy(xpath="//input[@id='twotabsearchtextbox']")
    WebElement SearchBox;
    
    @FindBy(xpath="//span[text()='Showing products with fast delivery']")
    WebElement ElementFound;    
    public void clickSearchBox()
    {
    	SearchBox.click();
    }
    
    public void setSearchData(String data)
    {
    	SearchBox.sendKeys(data);
    }
    
    public void submitData()
    {
    	//wait.until(ExpectedConditions.elementToBeClickable(SearchBox)).submit();
    	SearchBox.submit();
    }
    public void waitForSearchResults() 
    {
    	ElementFound.isDisplayed(); 
    	
        // (or) wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='a-size-medium a-color-base']")));
    }
}//span[@class='a-size-medium a-color-base']
// div.s-main-slot

// //button[@id='a-autoid-1-announce']

//    //h2[@aria-label='Sponsored Ad - Amazon Basics 2.4 Ghz Wireless Optical Computer Mouse with USB Nano Receiver, Black']//span[contains(text(),'Amazon Basics 2.4 Ghz Wireless Optical Computer Mouse with USB Nano Receiver, Black')]