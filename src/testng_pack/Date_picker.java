package testng_pack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Date_picker {

	ChromeDriver driver;
	
	@BeforeTest 
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
	}
	
	@Test
	public void test()
	{
		driver.findElement(By.xpath("/html/body/section/div[1]/div/div/form/div[2]/div[2]/img")).click();
		while(true)
		{
		String monthyear=driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/div")).getText();
		String exp="April 2025";
	
			if(monthyear.equals(exp))
			{
				System.out.println("monthyear");
				break;
			}
			else
			{
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[1]/span")).click(); 
			}
		}
		
		List<WebElement> dates=driver.findElements(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr/td/a"));
		for(WebElement dateelement:dates)
		{
			String date=dateelement.getText();
			if(date.equals("20"))
			{
				dateelement.click();
				break;
			}
		}
		
	}
	
}
