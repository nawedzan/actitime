package pages;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class TypesOfWork_EnterWorkName {
	
	WebDriver driver ;
	public WebDriverWait wait;
	
	
	@FindBy (xpath="//input[@placeholder=\"Enter name\"]")
	private WebElement NameTExtbox;
	
	@FindBy (xpath = "//span[text()=\"Save\"]")
	private WebElement SaveButton;
	
	public TypesOfWork_EnterWorkName(WebDriver driver) {
		this.driver = driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	public void NameTExtboxClick() {
		wait.until(ExpectedConditions.visibilityOf(NameTExtbox));
		
		NameTExtbox.sendKeys("Hello");
		
		SaveButton.click();
	}
	
	public void editname() {
		wait.until(ExpectedConditions.visibilityOf(NameTExtbox));
		NameTExtbox.sendKeys(Keys.CONTROL +"a");
		NameTExtbox.sendKeys(Keys.DELETE);
		NameTExtbox.sendKeys("hello1");
		SaveButton.click();

	}
	
}
