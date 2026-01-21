package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ListManagementPage {
	
	public WebDriver driver ;
	public WebDriverWait wait;
	
	@FindBy(xpath = " //span[text()=\"Types of Work\"]")
	private WebElement TypesOfWork_Button;
	
	@FindBy(xpath =" //span[text()=\"Leave Types\"]")
	private WebElement LeaveTypeButton;
	
	@FindBy(xpath =" //*[@class='components-Modal-closeIcon--KQNmTbOj']")
	private WebElement clickClose;
	
	public ListManagementPage(WebDriver driver) {
		 this.driver = driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	public void TypesOfWork()  {
		wait.until(ExpectedConditions.visibilityOf(TypesOfWork_Button));
		TypesOfWork_Button.click();
		
	}
	
	public void LeaveType_Button()  {
		wait.until(ExpectedConditions.visibilityOf(LeaveTypeButton));
		LeaveTypeButton.click();
		
	}
	
	public void ClickClose() throws InterruptedException {
		Thread.sleep(3000);
		clickClose.click();
	}
	
}
