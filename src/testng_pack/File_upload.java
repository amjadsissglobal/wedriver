package testng_pack;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class File_upload {

	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();
		
	}
	
	@Test (priority=1)
	public void terms()
	{
			WebElement terms=driver.findElement(By.xpath("//*[@id=\"terms\"]"));
			if(terms.isSelected())
			{
				System.out.println("terms checked");
			}
			else
			{
				System.out.println("not checked");
			}
			
	}
	
	@Test (priority=2)
	public void submit()
	{
		WebElement submit=driver.findElement(By.xpath("//*[@id=\"submitbutton\"]"));
		submit.isEnabled();
		Assert.assertTrue(true);
	}
	
	@Test (priority=3)
	public void upload()
	{
		driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).sendKeys("C:\\Users\\HP\\Desktop\\Book1.xlsx");
		driver.findElement(By.xpath("//*[@id=\"terms\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"submitbutton\"]")).click();
	}
	
	@AfterTest
	public void quit()
	{
		driver.quit();
	}
}
