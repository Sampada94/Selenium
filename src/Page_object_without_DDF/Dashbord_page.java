package Page_object_without_DDF;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashbord_page {

	WebDriver driver;
	
	//1 Initialization 
	@FindBy(xpath="//p[@class=\"oxd-userdropdown-name\"]")
	WebElement name;
	
	@FindBy(xpath="//p[@class=\"oxd-text oxd-text--p\"]")
	WebElement time;
	
	// PageFactory
	
	public Dashbord_page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void Namevalidation() {
		String Text=name.getText();
		
		if(Text.equals("Paul Collings")) {
			System.out.println("Correct name");
		}
		else {
			System.out.println("Incorrect name");
		}
	}
	public void Timevalidation() {
		boolean time1=time.isDisplayed();	
		System.out.println(time1);
		}
}
