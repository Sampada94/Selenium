package TestNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotations {

	@BeforeSuite
	public void Setup() {
		System.out.println("@beforSuite--> Setup System.setProperty");
	}
	@BeforeTest
	public void URL() {
		System.out.println("@BeforeTest--> Enter URL");
	}
	@Test
	public void Title1() {
		System.out.println("@Test--> GoogleTitle1");
	}
	@BeforeClass
	public void LaunchBrowser() {
		System.out.println("@BeforeClass--> LaunchBrowser");
	}
	@Test
	public void Title2() {
		System.out.println("@Test--> GoogleTitle2");
	}
	@Test
	public void Title3() {
		System.out.println("@Test--> GoogleTitle3");
	}
	//Postcondition annotation
	
	@AfterSuite
	public void Logout1() {
		System.out.println("@AfterSuite--> Logout1");
	}
	@AfterClass
	public void CloseBrowser() {
		System.out.println("@AfterClass--> CloseBrowser");
	}
	@AfterTest
	public void DeletCoockies() {
		System.out.println("@AfterTest--> DeletCoockies");
	}
	@AfterSuite
	public void Logout2() {
		System.out.println("@AfterSuite--> Logout2");
	}
	@Test
	public void Title4() {
		System.out.println("@Test--> GoogleTitle4");
	}
}
