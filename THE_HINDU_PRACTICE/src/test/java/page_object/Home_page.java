package page_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Home_page extends Base_page{
	
	public Home_page(WebDriver driver){
		super(driver);
		
	}
	
	@FindBy(xpath="//div[contains(@class,'btns-handeler')]//button[@type='button']")WebElement sign_btn;
	@FindBy(xpath="//span[normalize-space()='Search']")WebElement srch_btn;
	@FindBy(xpath="//input[@name='email' and @type=\"text\"]")WebElement email_fld;
	
	public void clk_login() {
		sign_btn.click();
		
	}
	public Enter_cred() {
		
	}

}
