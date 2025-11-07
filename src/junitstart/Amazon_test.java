package junitstart;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon_test {

	ChromeDriver ob;
	@Before
	public void setup()
	{
		ob=new ChromeDriver();
		ob.get("https://www.amazon.in/");
	}
	
	@Test
	public void testing()
	{
		ob.findElement(By.xpath("//form[@name='site-search']/div[2]/div/input")).sendKeys("phone");
		ob.findElement(By.xpath("//form[@name='site-search']/div[3]/div/span/input")).click();
		ob.findElement(By.xpath("//div[@id='nav-cart-count-container']/span")).click();
		ob.findElement(By.xpath("//*[@id='nav-xshop']/ul/li[3]/div/a")).click();
		ob.findElement(By.xpath("//a[@id='nav-hamburger-menu']/span")).click();
	}
}
