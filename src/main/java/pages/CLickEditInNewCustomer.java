package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CLickEditInNewCustomer {
	
	public WebDriver driver;
	public WebDriverWait wait;
	public JavascriptExecutor js;

	//declaration
	@FindBy(xpath="//div[@class='itemsContainer']//div[text()='Nawed']/../..//div[@class='editButton']")
	private WebElement editButton;
	
	//initialization
	public CLickEditInNewCustomer(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		this.js= (JavascriptExecutor)driver;
		PageFactory.initElements(driver, this);

	}
	
	public void clickEditButton(){
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		js.executeScript("arguments[0].click()", editButton);

		
//		editButton.click();
	}
	
}
