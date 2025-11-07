package testng_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Assertionpgm {

	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		
		
	}
	
	@Test
	public void test()
	{
		String actualtitle=driver.getTitle();
		String exp="Ebay";
		Assert.assertEquals(actualtitle, exp, "title verification failed");
	}
	
	@Test
	public void testt()
	{
		WebElement logo=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]"));
		logo.isDisplayed();
		Assert.assertTrue(true, "logo present");
		
	}
	
	@Test
	public void testtt()
	{
		WebElement search=driver.findElement(By.xpath("//*[@id=\"gh-ac\"]"));
		String actualtext=search.getText();
		String exp="search";
		Assert.assertEquals(actualtext, exp);
	}
}
