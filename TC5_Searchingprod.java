package Seleniumproject1_Ecommerce;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class TC5_Searchingprod {
   @Test
   public static void search() throws InterruptedException
   {
	   ChromeDriver driver=new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.amazon.in/");
       WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
       wait.until(ExpectedConditions.urlContains("amazon"));
       Thread.sleep(2000);
       WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
       WebDriverWait wait1=new WebDriverWait(driver, Duration.ofSeconds(10));
       wait1.until(ExpectedConditions.elementToBeClickable(search));
 
       search.sendKeys("shoe");
       Thread.sleep(2000);
       search.sendKeys(Keys.ARROW_DOWN);
    
       search.sendKeys(Keys.ARROW_DOWN);
     
       wait1.until(ExpectedConditions.visibilityOf(search));
       search.sendKeys(Keys.ENTER);
   }
}
