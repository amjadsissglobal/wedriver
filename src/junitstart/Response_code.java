package junitstart;

import java.net.HttpURLConnection;
import java.net.URI;

import org.junit.Test;

public class Response_code {

	String links="https://www.facebook.com";
	
	
	@Test
	public void test() throws Exception
	{
		URI ob=new URI(links);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		con.connect();
		int code=con.getResponseCode();
		System.out.println(code);
		if(code==200)
		{
			System.out.println("Successful"+links);
		}
	}
	
}
