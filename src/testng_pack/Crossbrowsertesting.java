package testng_pack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowsertesting {
	
	WebDriver driver;
	
	@Parameters ("browser")
	@BeforeTest
	public void setup(String browser)
	{
		if(browser.equalsIgnoreCase("Chrome"))
		{
			driver=new ChromeDriver();
			
		}
		else 
		{
			driver=new EdgeDriver();
			
		}
		
	}
	
	@Test
	
	public void test()
	{
		driver.get("http://www.facebook.com");
	}
	
}
