package Seleniumproject1_Ecommerce;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class TC1_Newuserreg {
        @Test
        public void testregister() throws InterruptedException
        {
		ChromeDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.amazon.in/");
        WebElement e1=driver.findElement(By.xpath("//span[@id='nav-link-accountList-nav-line-1']"));
        e1.click();
        WebElement firstname=driver.findElement(By.id("ap_customer_name"));
        firstname.sendKeys("Sneha");
        WebElement email=driver.findElement(By.name("email"));
        email.sendKeys("jiyasarode712@gmail.com");
        WebElement pw=driver.findElement(By.id("ap_password"));
        pw.sendKeys("jiya@123");
        WebElement pw1=driver.findElement(By.id("ap_password_check"));
        pw1.sendKeys("jiya@123");
        WebElement e3=driver.findElement(By.id("a-autoid-0"));
        e3.click();
        
        }     
	}
	
 

