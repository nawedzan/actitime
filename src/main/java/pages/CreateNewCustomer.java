package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import basepage.BasePage;

//import Utility.BasePage;

public class CreateNewCustomer extends BasePage{
	
	public WebDriver driver;
//	public WebDriverWait wait;
	
	@FindBy(xpath = "//div[@class=\"addNewButton\"]")
	private WebElement addNewButton;
	
	@FindBy(xpath = "//div[text()=\"New Customer\"]")
	private WebElement NewCustomerButton;
	
	@FindBy(xpath="//div[@class=\"itemsContainer\"]//div[contains(@class,'customer')]")
	private List<WebElement> usersList;
//	
	@FindBy(xpath="//div[@class='itemsContainer']//div[text()='nawedd']/../..//div[@class='editButton']")
	private WebElement editButton;
	
	public CreateNewCustomer(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void TasksClickMethod() {
		waitElementVisibility( driver,  addNewButton);
		addNewButton.click();
		NewCustomerButton.click();
	}
	
	public void clickEditButton() throws InterruptedException{	
		waitElementVisibility( driver,  editButton);
		editButton.click();
	}
	//validation
	
	public void validateCustomer(){
		for(WebElement e:usersList){
			if(e.getText().equals("Nawed")){
				System.out.println("Customer has been added");
			}else{
				System.out.println("Customer Not added");
			}
		}
	}
}
