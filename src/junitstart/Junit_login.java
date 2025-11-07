package junitstart;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junit_login {

	ChromeDriver ob;
	@Before
	
	public void setup()
	{
		ob=new ChromeDriver();
		ob.get("https://facebook.com");
	}
	
	@Test
	
	public void login()
	{
		ob.findElement(By.name("email")).sendKeys("abc@gmail.com");;
		ob.findElement(By.id("pass")).sendKeys("abc@5");
		ob.findElement(By.name("login")).click();
		
		
	}
	

}
