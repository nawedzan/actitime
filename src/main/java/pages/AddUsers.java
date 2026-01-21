package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddUsers {
	
	public WebDriver driver;
	public WebDriverWait wait;
	//private static final WebElement EmailTextBox = null;

	@FindBy(xpath="(//input[@placeholder=\"First Name\"])[3]")
	private WebElement NameTextBox;
	
	@FindBy(xpath = " (//input[@placeholder=\"Last Name\"])[3]")
	private WebElement LasTNameTextBox;
	
	@FindBy(xpath = "(//input[@placeholder=\"Email\"])[3]")
	private WebElement EmailTextbox;
	
	@FindBy(xpath = " (//div[text()=\"Save & Send Invitation\"])")
	private WebElement clickSave;
	
	@FindBy(xpath="//div[@class=\"closeButton hideButton_panelContainer\"]")
	private  WebElement close;
	
	
	
	
	//initialization
	public AddUsers(WebDriver driver) {
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		PageFactory.initElements(driver, this);
	}
	
	public void enterdetails() throws InterruptedException 
	{
		
		Thread.sleep(9000);
		NameTextBox.sendKeys("nawed");
		LasTNameTextBox.sendKeys("zan");
		EmailTextbox.sendKeys("nawedzan2016@gmail.com");
		clickSave.click();
		Thread.sleep(3000);
		close.click();
	}
	
	 public void reEnterDetails() throws InterruptedException {
		 
		Thread.sleep(2000);
		NameTextBox.sendKeys(Keys.CONTROL + "a");
		NameTextBox.sendKeys(Keys.BACK_SPACE);
		NameTextBox.sendKeys("nawed1");
		LasTNameTextBox.sendKeys(Keys.CONTROL + "a");
		LasTNameTextBox.sendKeys(Keys.BACK_SPACE);
		LasTNameTextBox.sendKeys("zan1");
		EmailTextbox.sendKeys(Keys.CONTROL + "a");
		EmailTextbox.sendKeys(Keys.BACK_SPACE);
		EmailTextbox.sendKeys("nawedzan20161@gmail.com");
		clickSave.click();
		Thread.sleep(3000);
		close.click();
		
		
		
		 
	 }
		
		
	
	
}
