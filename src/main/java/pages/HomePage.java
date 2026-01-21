package pages;

//import java.time.Duration;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import autoconstant.AutoConstant;
import basepage.BasePage;



public class HomePage extends BasePage implements AutoConstant {
	
	
	public WebDriver driver;
//	public WebDriverWait wait;
	public JavascriptExecutor js;

	@FindBy(xpath="//span[text()=\"Tasks\"]")
	private WebElement Tasks_button;
	
	@FindBy(xpath="//div[@class=\"pages-navigation-Popups-ProfilePopup-userProfileButton--A8YEuKGx\"]")
	private WebElement ACcountButton;
	
	@FindBy(xpath="//span[text()=\"List Management\"]")
	private WebElement lm;
	
	@FindBy(xpath="//span[text()=\"Users\"]")
	private WebElement users;
	
	
	
	
	@FindBy(xpath="//div[text()=\"Logout\"]")
	private WebElement Logout;
	

	
	public HomePage(WebDriver driver) {
		//the line below is about initiallizing the elements
		this.driver=driver;
//		this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		this.js= (JavascriptExecutor)driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public void TasksClickMethod()  {
		
//		wait.until(ExpectedConditions.visibilityOf(Tasks_button));
		waitElementVisibility( driver,  Tasks_button);
		js.executeScript("arguments[0].click()", Tasks_button);
		Tasks_button.click();
	}
	
	public void UsersClickMethod() {
		waitElementVisibility( driver, users);
		users.click();
	}
	
	public void Logout() {
		waitElementVisibility( driver, ACcountButton);
		ACcountButton.click();
		waitElementVisibility( driver,  Logout);
		Logout.click();
	}
	
	public void List_Management_method()  {
		waitElementVisibility( driver,  lm);
		lm.click();
	}
	
//	public void List_Management_method() throws InterruptedException {
//		Thread.sleep(4000);
//		List_Management_button.click();
//	}
//	
//	public void USersButton() throws InterruptedException {
//		Thread.sleep(4000);
//		Users_Button.click();
//	}
//	
//	public void Logout() throws InterruptedException {
//		Thread.sleep(4000);
//		ACcountButton.click();
//		Thread.sleep(4000);
//		Logout.click();
//	}
	
	
}
