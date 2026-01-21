package pages;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateLeaveType_ListManagementPage {
	
	public WebDriver driver;
	public WebDriverWait wait;
	//declaration
	@FindBy(xpath="//input[@placeholder = 'Enter name']")
	private WebElement EnterName_textBox;
	
	@FindBy(xpath="//span[text() = 'Save']")
	private WebElement Save_button;
	
	//initialization
	
	public CreateLeaveType_ListManagementPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
	}
	
	//utilization
	public void EnterNameAndSave() {
		wait.until(ExpectedConditions.visibilityOf(EnterName_textBox));
		EnterName_textBox.sendKeys("hello");
		wait.until(ExpectedConditions.visibilityOf(Save_button));
		Save_button.click();
		
	}
	
	public void editname() {
		wait.until(ExpectedConditions.visibilityOf(EnterName_textBox));
		EnterName_textBox.sendKeys(Keys.CONTROL+"a");
		EnterName_textBox.sendKeys(Keys.BACK_SPACE);
		
		EnterName_textBox.sendKeys("hello1");
		Save_button.click();

	}
	
}
