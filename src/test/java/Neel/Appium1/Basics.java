package Neel.Appium1;
import org.testng.annotations.Test;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;


import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URISyntaxException;


public class Basics {
	
	
	@Test
	public void appiumtest()  throws MalformedURLException , URISyntaxException  {
		
		
		
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("Medium Phone API 36.0");
		options.setApp("C:\\Users\\neele\\eclipse-workspace\\Appium1\\src\\test\\java\\resources\\univest-Uat-1.1.229-679.apk");
		
		 AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
		 driver.quit();

		
	}
}
