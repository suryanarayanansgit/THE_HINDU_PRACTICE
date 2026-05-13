package test_classes;

import org.testng.annotations.Test;

import page_object.Home_page;

public class TC001_Login extends Base_class {
	
	@Test
	public void login() {
	Home_page hp=new Home_page(driver);
	
	}
}
