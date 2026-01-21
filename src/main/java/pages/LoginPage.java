package pages;

import java.io.IOException;
//import Utility.BasePage;
//import Utility.AutoConstant;

import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import autoconstant.AutoConstant;
import basepage.BasePage;
import testdata.ExcelLibrary;

//import Utility.ExcelLibrary;

//import Utility.DataProvider1;
public class LoginPage extends BasePage implements AutoConstant{
	
	WebDriver driver;
	Workbook wb;

@FindBy(id="logoContainer")
private WebElement actitime;

@FindBy(id="username")
private WebElement username_textbox;


@FindBy (name = "pwd")
private WebElement Password_textbox;


@FindBy (id = "loginButton")
private WebElement loginbutton;



public LoginPage(WebDriver driver)  {
	//the line below is about initiallizing the elements
	this.driver=driver;
//	this.wb = new XSSFWorkbook("./testdata/Demo.xlsx");
	PageFactory.initElements(driver, this);
}

public void loginMethod() throws IOException {
	
	username_textbox.sendKeys(ExcelLibrary.getStringValueFromCell("logindata", 0, 0));
	Password_textbox.sendKeys(ExcelLibrary.getStringValueFromCell("logindata", 1, 0));
	loginbutton.click();
	waitUrlMatches( driver, "https://online.actitime.com/it22/timetrack/enter.do");
	validateCurrentURL(driver, "https://online.actitime.com/it22/timetrack/enter.do");
}






}
