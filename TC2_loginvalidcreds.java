package Seleniumproject1_Ecommerce;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TC2_loginvalidcreds {
          @Test
	public static void login() throws InterruptedException {
		// TODO Auto-generated method stub
        ChromeDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://spcentral.amazon.in/ap/signin?clientContext=261-7445246-3919161&openid.return_to=https%3A%2F%2Fspcentral.amazon.in%2F&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=amzn_spc_desktop_in&openid.mode=checkid_setup&language=en_US&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&pageId=amzn_spc_desktop_in&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0");
        Thread.sleep(2000);
        WebElement email=driver.findElement(By.name("email"));
        email.sendKeys("9209406339");
        WebElement button=driver.findElement(By.id("continue"));
        button.click();	
       // WebElement pw1=driver.findElement(By.id("ap_password"));
       // pw1.sendKeys("Sneha@123");
        WebElement signin=driver.findElement(By.id("auth-signin-button"));
        signin.click();	
        }

}
