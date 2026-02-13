package Demo_Pkg;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Demo {

	public static void main(String[] args) throws MalformedURLException {
		
		
		//When we RemoteWebDriver() we need to declare the desired capabilities because constructor should not be empty
		//Here RemoteWebDriver() is an interface and it is a constructor
		//In Constructor, we have to give path- ip address of hub machine and desired capabilities
		//RemoteWebDriver(new URL("http://192.168.1.3:4444"),dc);  here constructor URL(String) is deprecated since version 20
		//So we have to use URI instead of URL, In Java, URI and URL are both used for working with web addresses
		//  WebDriver driver = new RemoteWebDriver(URI.create("path of hub").toURL(),dc);
		//RemoteWebDriver will distribute the tests into different machines
		//Node machine will ddecide on which browser should execute the test but not RemoteWebDriver Eg:Firefox, Chrome, IE
		//DesiredCapabilities is predefined class used to create desired capabilities for machine
		
		//Here in Hub machine will write code and we run and but will execute in Node machine
		
		DesiredCapabilities dc=new DesiredCapabilities();
		dc.setPlatform(Platform.WINDOWS);
		dc.setBrowserName("chrome");
		
		// Use URI instead of URL
		
        WebDriver driver = new RemoteWebDriver(URI.create("http://192.168.1.3:4444/wd/hub").toURL(),dc);
        
        driver.get("https://www.ssgrbccmockonlineexams.com/"); //here web page is launched and main window
	     
	     driver.manage().window().maximize(); //maximize window
	     
	     //Selenium implicit wait and also Global wait
	     //global wait can be waits for all elements
	     //Global wait means it will wait for maximum of given seconds to every element/all elements.
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); //Waits 15 seconds by implicitly
	     
	     //Then we will write normal code and continues as previous 
        
		
	}

}
