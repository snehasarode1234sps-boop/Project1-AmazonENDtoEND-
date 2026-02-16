package Seleniumproject1_Ecommerce;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC4_Editprofileinfo {
           @Test
           public void infoedit() throws InterruptedException
           {
        	   ChromeDriver driver=new ChromeDriver();
               driver.manage().window().maximize();
               driver.get("https://www.amazon.in/");
               Thread.sleep(2000);
           //    WebElement accountlist=driver.findElement(By.xpath("//span[normalize-space()='Account & Lists']"));
          //     accountlist.click();
               WebElement addedit=driver.findElement(By.xpath("//span[normalize-space()='Your Account']"));
               addedit.click();  
               
               Thread.sleep(2000);
               Point p1=     addedit.getLocation();
               int x=        p1.getX();
               int y=        p1.getY();
               System.out.println(x);
               System.out.println(y);
               ChromeDriver js=        driver;
               js.executeScript("window.scrollBy(0,150)",addedit);
        //       WebElement addedit=driver.findElement(By.xpath("//span[normalize-space()='Your Account']"));
        //       addedit.click();  
               
           
           }
}
