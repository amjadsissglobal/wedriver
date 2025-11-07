package junitstart;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junit_demo {

	ChromeDriver ob;
	@Before 
	public void setup()
	{
		ob=new ChromeDriver();
		ob.get("https://www.google.com");
			
	}
	@Test
	public void titleverification()
	{
		String actualtitle=ob.getTitle();
		String exp="Google";
		if (actualtitle.equals(exp))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}
	@After
	public void teardown()
	{

		ob.quit();
		
	}
	
	
}
