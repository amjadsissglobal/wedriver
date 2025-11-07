package junitstart;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Rediff {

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
		driver.findElement(By.xpath("//form[@name='register_mail']/div/div[2]/input")).sendKeys("amjadkhan");
		driver.findElement(By.xpath("//form[@name='register_mail']/div/div[3]/div/input")).sendKeys("AK");
		driver.findElement(By.xpath("//form[@name='register_mail']/div/div[6]/div/input")).sendKeys("amajdkhan");
		driver.findElement(By.xpath("//form[@name='register_mail']/div/div[7]/div/input")).sendKeys("amjad khan");
		//driver.findElement(By.xpath("//input[contains[@name,'login')]")).sendKeys("amjad");
	
		WebElement day=driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
		Select daydetails=new Select(day);
		daydetails.selectByValue("02");
		
		WebElement month=driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
		Select monthdetails=new Select(month);
		monthdetails.selectByValue("04");
		
		WebElement year=driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));
		Select yeardetails=new Select(year);
		yeardetails.selectByValue("1999");
		
	}
	@After
	public void stop()
	{
		//driver.quit();
		
	}
	
}
