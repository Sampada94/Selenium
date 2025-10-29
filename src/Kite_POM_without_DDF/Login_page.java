package Kite_POM_without_DDF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_page {

	WebDriver driver;
	
	// Declaration
	
	@FindBy(xpath="//input[@id=\"userid\"]")
	public WebElement UserID;
	
	@FindBy(xpath="//input[@type=\"password\"]")
	public WebElement Password;
	
	@ FindBy(xpath="//button[@type=\"submit\"]")
	public WebElement Button;
	
	//Initalization 
	
	public Login_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	// Usages
	
	public void USERID(String ID) {
		UserID.sendKeys(ID);
	}
	public void PASSWORD(String Pass) {
		Password.sendKeys(Pass);
	}
	public void LOGIN() {
		Button.click();
	}
	
}
