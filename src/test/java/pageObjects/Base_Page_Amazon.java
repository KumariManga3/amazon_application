package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Base_Page_Amazon {
     WebDriver driver;
     public Base_Page_Amazon(WebDriver driver)
     {
    	 this.driver=driver;
    	 PageFactory.initElements(driver,this);
    	 
     }
}





