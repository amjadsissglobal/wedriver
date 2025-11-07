package testng_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Copy_paste {

	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?ref_id=&amjad.5555");
		driver.manage().window().maximize();  //to maximise the screen
	}
	
	@Test
	public void test()
	{
		WebElement fullname=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[2]/input"));
		fullname.sendKeys("amjadkhan");
		WebElement reddifid=driver.findElement(By.xpath("//input[contains(@name,'login')]"));
		Actions act=new Actions(driver);
		act.keyDown(fullname,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
		act.keyDown(fullname,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
		act.keyDown(reddifid,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		act.perform();
		}
	
}
