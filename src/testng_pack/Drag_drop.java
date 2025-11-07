package testng_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Drag_drop {

	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void test()
	{
	
		WebElement price=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
		WebElement bank=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
		WebElement sale=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
		WebElement debacc=driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
		WebElement debamt=driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
		WebElement credacc=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
		WebElement credamt=driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
		
		Actions act=new Actions(driver);
		act.dragAndDrop(price, debamt).perform();
		act.dragAndDrop(price, credamt).perform();
		act.dragAndDrop(sale, credacc).perform();
		act.dragAndDrop(bank, debacc).perform();
		
		WebElement perfect=driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
		perfect.isDisplayed();
		
		


	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}
	
}
