package Seleniumproject1_Ecommerce;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC7_productdetailspage {
     @Test
     public void productdetails() throws InterruptedException
     {
    	ChromeDriver driver=new ChromeDriver();
 	    driver.get("https://www.flipkart.com/");
 	    driver.manage().window().maximize();
 	    Thread.sleep(2000);
         
 	    WebElement search=driver.findElement(By.name("q"));
 	    search.sendKeys("toys");
 	    Thread.sleep(2000);
 	    List<WebElement> li=driver.findElements(By.xpath("//form/ul/li"));
 	 	
 	    int count=li.size();
 	    System.out.println(count);
 	    li.get(count-1).click();
 	    
 	   WebElement w1=driver.findElement(By.cssSelector(".UCc1lI"));
 	   w1.click();
   
       if(w1.isDisplayed())
	     {
	    	w1.sendKeys("price");
	    	System.out.println("price sucessfully displayed");
	     }
	     else
	     {
	    	System.out.println("Sorry price is not displayed");
	     }
     
}
}