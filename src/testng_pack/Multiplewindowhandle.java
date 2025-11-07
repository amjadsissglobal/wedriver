package testng_pack;

import java.util.ArrayList;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Multiplewindowhandle {

	ChromeDriver driver;

	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
	}
	
	@Test
	public void test()
	{
		driver.get("http://demo.guru99.com/popup.php");
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("http://www.ebay.com");
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("http://www.google.com");
		
		ArrayList<String> li=new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(li.get(0));
		
	}
	
	
	
}
