package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Lmp_Types_OfWork_newType {
    public WebDriver driver;
	public WebDriverWait wait;
	
	@FindBy(xpath = "//div[text()=\"New Type\"] ")
	private WebElement NewTypeButton;
	
	@FindBy(xpath ="//span[text()=\"Hello\"]")
	private WebElement Hello_workType;
	
	@FindBy(xpath="//span[text()=\"hello1\"]/../../../../../..//div[@class=\"components-ItemListPage-ItemActions-trigger--P344Z4vy\"]")
	private WebElement listDropdownClick;
	
	@FindBy(xpath="//span[text()=\"Delete\"]")
	private WebElement DeleteButton;
//	
	public Lmp_Types_OfWork_newType(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	public void NewTypeClick()  {
		
		
		wait.until(ExpectedConditions.visibilityOf(NewTypeButton));
		NewTypeButton.click();
	}
	
	public void EditName() {
		wait.until(ExpectedConditions.visibilityOf(Hello_workType));
		Hello_workType.click();
		
	}
	
	public void ListDropDownClick1() {
		
		wait.until(ExpectedConditions.visibilityOf(listDropdownClick));
		listDropdownClick.click();
		wait.until(ExpectedConditions.visibilityOf(DeleteButton));
		DeleteButton.click();
	}
	
	
	
	
}
