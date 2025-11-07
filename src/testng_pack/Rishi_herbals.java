package testng_pack;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class Rishi_herbals {

	ChromeDriver driver;
	
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
	
	}
	
	@Test(priority=2)
	public void test()
	{
		boolean b=driver.findElement(By.xpath("//*[@id=\"logo\"]/a/img")).isDisplayed();
		if(b)
		{
			System.out.println("logo displayed");
		}
		else
		{
			System.out.println("logo not displayed");
		}
	}
	@Test(priority=3)
	public void links()
	{
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("Total no of links"+links.size());
		
		for(WebElement ele:links)
		{
			String link=ele.getAttribute("href");
			
			String linktext=ele.getText();
			System.out.println("links "+link+linktext);
		}
	}
	
	
	@Test(priority=4)
	public void testmenuprice()
	{
		String source=driver.getPageSource();
		
		if(source.contains("Health")) 
		{
			System.out.println("Text is present");
		}
		else {
			System.out.println("Text not present");
			
		}
		WebElement menu=driver.findElement(By.xpath("/html/body/div/nav/div/div/div/div[1]/ul/li[4]/a"));
		menu.click();
		
		WebElement sort = driver.findElement(By.xpath("/html/body/div/div[3]/div[2]/div/div[2]/div[3]/div/div[2]/form/select"));
		Select pricedetails=new Select(sort);
		pricedetails.selectByIndex(3);
		

		
	}

	@Parameters({"email","pswd"})
	@Test(priority=1)
	public void login(String email,String pswd) 

	{
		

		WebElement myacnt=driver.findElement(By.xpath("/html/body/div/header/div/div/div/div[1]/div[2]/div/ul/li[1]/a"));
		myacnt.click();
		
		WebElement login=driver.findElement(By.xpath("/html/body/div/header/div/div/div/div[1]/div[2]/div/ul/li[1]/ul"));
	login.click();

	driver.findElement(By.name("email")).sendKeys(email);
	driver.findElement(By.name("password")).sendKeys(pswd);
	}
}
