package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import autoconstant.AutoConstant;
import basepage.BasePage;

//import Utility.AutoConstant;
//import Utility.BasePage;

public class EditCustomerPage extends BasePage implements AutoConstant {
	
	public WebDriver driver;
	
	
	//declaration
	@FindBy(xpath="(//div[@class='nameLabel'])[1]")
	private WebElement editname1;
	
	@FindBy(xpath="(//input[@placeholder=\"Enter Customer Name\"])[1]")
	private WebElement editname2;
	
	@FindBy(xpath="(//div[@class=\"action\"])[1]")
	private WebElement action1;
	
	@FindBy(xpath="(//div[ text()=\"Delete\" ])[2]")
	private WebElement deleteButton;
	
	@FindBy(xpath="(//div[ text()=\"Delete\" ])[2]")
	private WebElement deletePermanently;
	
	public EditCustomerPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void changeName() throws InterruptedException {
		waitElementVisibility( driver,  editname1);
		javascriptClick(driver,editname1 );
		editname2.sendKeys(Keys.CONTROL, "a");
		editname2.sendKeys(Keys.DELETE);
		editname2.sendKeys("Nawed");
		}
	
	public void clickActionsButton() {
		waitElementVisibility( driver,  action1);
		action1.click();
	}
	public void DeleteButton() {
		waitElementVisibility( driver,deleteButton);
		deleteButton.click();
	}
}
