package testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Utility.BaseTest;
import Pages.CreateLeaveType_ListManagementPage;
import Pages.HomePage;
import Pages.LeaveTypePage;
import Pages.ListManagementPage;
import Pages.LoginPage;

public class TC_3_Create_Edit_delete_LeaveType extends BaseTest{
	
	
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
		hp.List_Management_method();
		}
	
	@Test(priority=3)
	public void lmp_options_click() {
		ListManagementPage lmp = new ListManagementPage(driver);
		lmp.LeaveType_Button();
	}
	
	@Test(priority=4)
	public void LeaveTypes() {
		LeaveTypePage ltp= new LeaveTypePage(driver);
		ltp.NewTypeClick();
		CreateLeaveType_ListManagementPage clt_lmp= new CreateLeaveType_ListManagementPage(driver);
		clt_lmp.EnterNameAndSave();
	}
	
	
	
	@Test(priority=6)
		public void editLeaveType() {
			LeaveTypePage ltp= new LeaveTypePage(driver);
			ltp.editLeaveType();
			CreateLeaveType_ListManagementPage clt_lmp= new CreateLeaveType_ListManagementPage(driver);
			clt_lmp.editname();
			
		}
	
	@Test(priority=7)
	public void deleteLeaveType() {
		LeaveTypePage ltp= new LeaveTypePage(driver);
		ltp.deleteButton();
	}
	
	
}
