package junitpkg;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;

public class Responsecode {
	
	String link="https://www.facebook.com";
	
	@Test
	public void responseCode() throws URISyntaxException, Exception, IOException
	{
		URI ob=new URI(link);
		HttpURLConnection con =(HttpURLConnection)ob.toURL().openConnection();
		System.out.println(con.getResponseCode());
		
	}
	
	

}


//float fl=3.5f;
//double value=(double)fl;