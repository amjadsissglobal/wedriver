package junitstart;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Linkverification {

	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
	}
	
	@Test
	public void test()
	{
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println("Total no of links"+links.size());
		
		for(WebElement ele:links)
		{
			String link=ele.getAttribute("href");
			verifylink(link);
			
		}
	}

	private void verifylink(String link) {
		// TODO Auto-generated method stub
		try {
			URI ob=new URI(link);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			con.connect();
			if(con.getResponseCode()==200)
			{
				System.out.println("Successful ---- "+link);
				
			}
			else if(con.getResponseCode()==400)
			{
				System.out.println("broken link ---- "+link);
			}
			else
			{
				System.out.println("opther resoponse code");
			}
		
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
	}
	
	
}
