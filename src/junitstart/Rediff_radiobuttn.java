package junitstart;

import java.awt.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Rediff_radiobuttn {

ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void test()
	{
		WebElement ele=driver.findElement(By.xpath("//html/body/div[2]/div[2]/form/div/div[9]/div/label[1]/input"));
		boolean isSelected=ele.isSelected();
	
		if(isSelected)
		{
			System.out.println("button selected");
			
		}
		else
		{
			System.out.println("bot not selcted");
		}
	}
	
}
