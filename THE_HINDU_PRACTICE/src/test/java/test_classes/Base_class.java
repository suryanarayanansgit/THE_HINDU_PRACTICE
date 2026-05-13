package test_classes;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;

public class Base_class {
	Properties p;
	WebDriver driver;
	
	@BeforeMethod
	public void setup() throws IOException {
		p=new Properties();
//		FileReader f= new FileReader("/src//test//resources//config.properties");
		FileReader f = new FileReader(System.getProperty("user.dir")
		        + "\\src\\test\\resources\\config.properties");
		p.load(f);
		
		driver=new ChromeDriver();
		
		driver.get(p.getProperty("App_Url_1"));
		driver.manage().window().maximize();
		
		
	}

}
