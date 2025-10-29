package Byjus_assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Portal_login {

	WebDriver driver;
	

	@FindBy(xpath="//input[@placeholder=\"Enter your mobile number\"]")public WebElement Mob;
	
	@FindBy(xpath="//input[@name=\"fullName\"]")public WebElement Fullname;
	

	@FindBy(xpath="//input[@placeholder=\"Enter your mobile number\"]")public WebElement MobileNo;
	
	@FindBy(xpath="//input[@name=\"email\"]")public WebElement Email ;
	
	@FindBy(xpath="//input[@name=\"date_of_birth\"]")public WebElement DOB ;
	
	@FindBy(xpath="//input[@id=\"react-select-3-input\"]")	public WebElement Gender ;
	
	@FindBy(xpath="//input[@id=\"react-select-4-input\"]")public WebElement City ;
	
	public Portal_login(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void FULLNAME(String name) {
		Fullname.sendKeys(name);
	}
	public void MOBILENO(String mob) {
		MobileNo.sendKeys(mob);
	}
	public void BIRTH(String dob) {
		DOB.sendKeys(dob);
	}
	public void GENDER(String gender) {
		Select S1=new Select(Gender);
		S1.selectByVisibleText(gender);
	//	Gender.sendKeys(gender);
	}
	public void CITY(String Text) {
		Select S2=new Select(City);
		S2.selectByVisibleText(Text);
	//	City.sendKeys(Text);
	}
	public void MOB1(String MOB) {
		Mob.sendKeys(MOB);
	}
	
}
