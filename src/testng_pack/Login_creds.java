package testng_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Login_creds {

	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		
	}
	
	@Test
	public void test() throws Exception 
	{
		driver.findElement(By.xpath("//*[@id=\"ulogin\"]")).sendKeys("rugma@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"upass\"]")).sendKeys("123456");
		driver.findElement(By.xpath("//*[@id=\"sub_logbtn\"]")).click();
		Thread.sleep(2000);
		String actualurl=driver.getCurrentUrl();
		String expurl="https://keralaproperty.in/member/myhome/";
		Assert.assertEquals(actualurl, expurl, "url not correct");
	
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
		
	}
	
}
