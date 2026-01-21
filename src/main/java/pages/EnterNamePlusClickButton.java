package pages;

import java.time.Duration;
import java.util.Random;

//import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import basepage.BasePage;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import basepage.BasePage;

//import Utility.BasePage;

public class EnterNamePlusClickButton extends BasePage{
	
	public WebDriver driver;
	
//	public JavascriptExecutor js;
	
	@FindBy (xpath ="(//input[@placeholder=\"Enter Customer Name\"])[2]")
	private WebElement NameTextbox;
	
	@FindBy (xpath ="(//div[text()=\"Create Customer\"])")
	private WebElement CreateButton;
	
	public EnterNamePlusClickButton(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	public void TasksEnterAndClickMethod()  {
		waitElementVisibility( driver,  CreateButton);	
		NameTextbox.sendKeys("nawedd");
		CreateButton.click();
	}
	
}
