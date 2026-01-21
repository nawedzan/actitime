package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LeaveTypePage {

		public WebDriver driver;
		public WebDriverWait wait;
	//declaration
		// TODO Auto-generated method stub
		@FindBy(xpath="//button[@class=\"components-Buttons-button--IKM9MApF components-Buttons-default--g7RfRZ_H components-ItemListPage-newOptionBtn--Jy1UjtMw components-Buttons-container--s28hMSMm\"]")
		private WebElement NewTypeButton;
		
		@FindBy(xpath="//span[text()=\"hello\"]")
		private WebElement hello_LeaveType;
		
		@FindBy(xpath="//span[text()=\"hello1\"]/../../../../../..//div[@class=\"components-Dropdown-trigger--SPOLzjyM\"]")
		private WebElement Dropdown;
		
		@FindBy(xpath="//span[text()=\"Delete\"]")
		private WebElement DeleteButton;
		
		@FindBy(xpath="//button[text()=\"OK, Delete\"]")
		private WebElement DeleteButton1;
		
	//initialization
		public LeaveTypePage(WebDriver driver) {
			 this.driver = driver;
			 this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			PageFactory.initElements(driver, this);
		}
		
	//declaration
		public void NewTypeClick()  {
			wait.until(ExpectedConditions.visibilityOf(NewTypeButton));
			NewTypeButton.click();
		}
		
		public void editLeaveType() {
			wait.until(ExpectedConditions.visibilityOf(hello_LeaveType));
			hello_LeaveType.click();
			
		}
		
		public void deleteButton() {
			wait.until(ExpectedConditions.visibilityOf(Dropdown));
			Dropdown.click();
			wait.until(ExpectedConditions.visibilityOf(DeleteButton));
			DeleteButton.click();
			wait.until(ExpectedConditions.visibilityOf(DeleteButton1));
			DeleteButton1.click();

		}
		
		
		
		
		
	

}
