
package testcases;

import java.io.IOException;

import org.testng.annotations.Test;

import basetest.BaseTest;
//import Utility.BaseTest;
import pages.CreateNewCustomer;
import pages.EditCustomerPage;
import pages.EnterNamePlusClickButton;
import pages.HomePage;
import pages.LoginPage;

public class TC_1_Create_Edit_Delete_Customer extends BaseTest {

	
	  @Test(priority=1) 
	  public void login() throws IOException  {
	  
		  LoginPage loginpage = new LoginPage(driver);
			loginpage.loginMethod();
//			loginpage.getUrl();
	  }
	 
	@Test(dependsOnMethods = "login")	
	public void create() {

		HomePage hp = new HomePage(driver);
		hp.TasksClickMethod();

		CreateNewCustomer cp = new CreateNewCustomer(driver);
		cp.TasksClickMethod();

		EnterNamePlusClickButton ep = new EnterNamePlusClickButton(driver);
		ep.TasksEnterAndClickMethod();

	}

	@Test(dependsOnMethods = "create")
	public void edit() throws InterruptedException {
//		Assert.fail();
		CreateNewCustomer cp = new CreateNewCustomer(driver);
		cp.clickEditButton();
		EditCustomerPage edc = new EditCustomerPage(driver);
		edc.changeName();
	}

	@Test(dependsOnMethods = "edit")
	public void delete() {
		EditCustomerPage edc = new EditCustomerPage(driver);

		edc.clickActionsButton();
		edc.DeleteButton();
	}

	@Test(dependsOnMethods = "delete")
	public void deleteCustomer() {
		HomePage hp = new HomePage(driver);
		hp.Logout();
	}

}
