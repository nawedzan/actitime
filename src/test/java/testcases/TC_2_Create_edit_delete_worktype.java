package testcases;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.testng.annotations.Test;

import Utility.BaseTest;
import Pages.TypesOfWork_EnterWorkName;
import Pages.Lmp_Types_OfWork_newType;
import Pages.LoginPage;
import Pages.HomePage;
import Pages.ListManagementPage;

public class TC_2_Create_edit_delete_worktype extends BaseTest{
	
	
	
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
		lmp.TypesOfWork();
	}
	
	@Test(priority=4)
	public void Types_Of_Work() {
		Lmp_Types_OfWork_newType newTypeClick = new Lmp_Types_OfWork_newType(driver);
		newTypeClick.NewTypeClick();
	}
	
	@Test(priority=5)
	public void EnterWorkName() {
		TypesOfWork_EnterWorkName EnterAndSave = new TypesOfWork_EnterWorkName(driver);
		EnterAndSave.NameTExtboxClick();
	}
	
	
	  @Test(priority=6) 
	  public void editName() {
		  Lmp_Types_OfWork_newType newTypeClick = new Lmp_Types_OfWork_newType(driver);
		  newTypeClick.EditName();
	 }
	  
	  @Test(priority=7)
	  public void EnterWorkName1() {
		  TypesOfWork_EnterWorkName EnterAndSave = new TypesOfWork_EnterWorkName(driver);
		  EnterAndSave.editname();
	  }
	 
	
	@Test(priority=8)
	public void Deletetype() {
		Lmp_Types_OfWork_newType newTypeClick = new Lmp_Types_OfWork_newType(driver);
		newTypeClick.ListDropDownClick1();
	}
	
	
	
	
	
}	
