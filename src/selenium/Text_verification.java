package selenium;

import org.openqa.selenium.chrome.ChromeDriver;

public class Text_verification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://google.com");
		String source=driver.getPageSource();
		if(source.contains("Gmail"))
		{
			System.out.println("text present");
		}
		else
		{
			System.out.println("not present");
		}
		
		driver.quit(); //to close the browser
		//driver.close();
	}

}
