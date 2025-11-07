package testng_pack;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandles {

	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/popup.php");
		driver.manage().window().maximize();
	}
	
	@Test
	public void test() throws InterruptedException
	{
		String parentwindow=driver.getWindowHandle();
		driver.findElement(By.xpath("/html/body/p[1]/a")).click();	
		Set<String> tabdetails=driver.getWindowHandles();
		for(String handle:tabdetails)
		{
			if(!handle.equals(parentwindow))
			{
			driver.switchTo().window(handle);
			driver.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("abc@gmail.com");
			Thread.sleep(2000);
			driver.close();
			}
			
		}
		
	}
	
}
