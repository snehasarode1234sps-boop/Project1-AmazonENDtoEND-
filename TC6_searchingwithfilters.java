package Seleniumproject1_Ecommerce;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class TC6_searchingwithfilters {
	 @Test
	   public static void searchwithfilter() throws InterruptedException
	   {
		   ChromeDriver driver=new ChromeDriver();
	       driver.manage().window().maximize();
	       driver.get("https://www.amazon.in/");
	       Thread.sleep(2000);
	       WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
	       search.sendKeys("shoe");
	       Thread.sleep(2000);
	       search.sendKeys(Keys.ARROW_DOWN);
	       Thread.sleep(1000);
	       search.sendKeys(Keys.ARROW_DOWN);
	       Thread.sleep(1000);

	       search.sendKeys(Keys.ENTER);
	       
	       WebElement filter=driver.findElement(By.xpath("//span[@class='a-dropdown-label']"));
	       filter.click();
	       Thread.sleep(2000);
	       filter.sendKeys(Keys.ARROW_DOWN);
	       Thread.sleep(1000);
	       filter.sendKeys(Keys.ARROW_DOWN);
	       Thread.sleep(1000);
	       filter.sendKeys(Keys.ENTER);
	 
	  //      ChromeDriver js=        driver;
	  //      js.executeScript("window.scrollBy(0,150)",filter);*/
}
}