package Seleniumproject1_Ecommerce;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC9_Itemaddtoshoppingcart {
     @Test
     public void Additemtocart() throws InterruptedException
     {
    	 ChromeDriver driver=new ChromeDriver();
    	    driver.get("https://www.amazon.in/");
    	    driver.manage().window().maximize();
    	    Thread.sleep(2000);
    	    WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
    	    search.sendKeys("shoes"+Keys.ENTER);
    	    Thread.sleep(2000);
    	    List<WebElement> list1=driver.findElements(By.xpath("//div[@class='two-pane-results-container']"));
    	 	WebElement list2=driver.findElement(By.xpath("(//div[@class=\"two-pane-results-container\"])[1]"));
    	 	list2.click();
    	 	Thread.sleep(2000);
    		
    		 Set<String> ids=        driver.getWindowHandles();
             System.out.println(ids);
             Iterator<String> parentchilid=                        ids.iterator();
             String parentbrowserid=        parentchilid.next();
             String childbrowserid=parentchilid.next();
             
             driver.switchTo().window(childbrowserid);
             list1.get(0).click();
    	/*     WebElement btn=driver.findElement(By.xpath("//button[text()='Add to cart']"));
    	     
    	      Point p=btn.getLocation();
        	  int x=  p.getX();
        	  int y=  p.getY();
        	  System.out.println(x);
        	  System.out.println(y);
    	      JavascriptExecutor js=driver;
        	  js.executeScript("window.scrollBy(0,600)",btn);
        	  Thread.sleep(4000);
        	 
        	  btn.click();*/
    	     
     }
}
