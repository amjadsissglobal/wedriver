package junitstart;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediff_links {

ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void login()
	{
	
		List<WebElement> Links=driver.findElements(By.tagName("a"));
		System.out.println(Links.size());
		for(WebElement ele:Links)
		{
			String url=ele.getAttribute("href");
			String text=ele.getText();
			System.out.println(url+"-------"+text);
		}
		
	}
	@After
	public void stop()
	{
		driver.quit();
	
}}
