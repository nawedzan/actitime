package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsersPage {
	//global variable
	
	public WebDriver Driver;
	public WebDriverWait wait;
	
	//declaration
	
	@FindBy(xpath="//div[text()=\"New User\"]")
	private WebElement NewUSerButton;
	
	@FindBy(xpath="//span[text()='Zan, Nawed']")
	private WebElement NawedZanuserButton;
	
	
	//initialization
	
	public UsersPage(WebDriver driver) {
		
		this.Driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
		
	}
	
	//utilization
	
	public void UserButton_Click() throws InterruptedException {
		Thread.sleep(5000);
		NewUSerButton.click();
	}
	 
	public void editUser() {
		wait.until(ExpectedConditions.visibilityOf(NawedZanuserButton));
		NawedZanuserButton.click();
		
	}
	
	
}
