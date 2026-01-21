package testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Utility.BaseTest;
import Pages.AddUsers;
import Pages.HomePage;
import Pages.ListManagementPage;
import Pages.LoginPage;
import Pages.UsersPage;

public class TC_4_Create_Edit_Delete_Users extends BaseTest{
	

	/*
	 * @Test(priority=1) public void login() {
	 * 
	 * driver.manage().window().maximize();
	 * driver.get("https://online.actitime.com/it22/login.do");
	 * 
	 * LoginPage loginpage = new LoginPage(driver); loginpage.loginMethod();
	 * loginpage.getUrl(); }
	 */
	
	@Test(priority=2)
	public void lmclick() {
		
		HomePage hp = new HomePage(driver);
		hp.UsersClickMethod();
		}
	
	
	
	@Test(priority = 3)
	public void addUsers() throws InterruptedException {
		UsersPage up = new UsersPage(driver);
		up.UserButton_Click();
	}
	
	@Test(priority=4)
	public void enterDetails() throws InterruptedException {
		AddUsers au = new AddUsers(driver);
		au.enterdetails();
	}
	
	@Test(priority=5)
	public void editName() throws InterruptedException {
		UsersPage up = new UsersPage(driver);
		up.editUser();
		AddUsers au = new AddUsers(driver);
		au.reEnterDetails();
	}
	
//	@Test(priority=6)
//	public void deleteName() {
//		
//	}
	
	
	
}
