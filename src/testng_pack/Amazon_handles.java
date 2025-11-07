package testng_pack;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Amazon_handles {

	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void test() throws Exception 
	{
		String parentwindow=driver.getWindowHandle();
		driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("mobile phones");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("winidow.scrollBy(0,1000)");
		driver.findElement(By.xpath("//*[@id=\"ab366a56-2938-402a-b0bf-4d6b8c9e1acf\"]/div/div/div/div/span/div/div/div/div[2]/div/div/div[1]/a")).click();
		Set<String> tabdetails=driver.getWindowHandles();
		for(String handle:tabdetails)
		{
			if(!handle.equals(parentwindow));
			{
				driver.switchTo().window(handle);
				driver.findElement(By.xpath("//*[@id=\"add-to-cart-button\"]"));
				Thread.sleep(2000);
				driver.close();
				
			}
		}
	}
	
}
