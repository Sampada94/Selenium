package Page_object_without_DDF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page {

	/* PageFactory is a class provided by selenium WebDriver to to support page object design pattern.
	initElements  is static method in page factory class .
	 initElements method used to inialized webElements located by @FindBy annovation
	 @FindBy is an annovation used in page factory to locate and declare WebElements using differnt locators.
	*/
	
	WebDriver driver;
	
	public Login_page(WebDriver driver) {
		
		//Initialization
		//
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
			
	}
	//Pagefactory  
	
	
	@FindBy(xpath="//input[@name=\"username\"]")
	public WebElement usermail;
	

	@FindBy(xpath="//input[@type=\"password\"]")
	public WebElement password;
	

	@FindBy(xpath="//button[@type=\"submit\"]")
	public WebElement button;
	
	public void usermail1(String mail) {
		usermail.sendKeys(mail);	
	}
	public void password1(String pass) {
		password.sendKeys(pass);
		
	}
	public void login() {
		button.click();
		
	}
	public void GoTo() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
}
