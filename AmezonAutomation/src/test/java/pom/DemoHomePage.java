package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoHomePage {
//	#twotabsearchtextbox

	//variable -> Declearation                          //do not give semicolan
	@FindBy(xpath = "twotabsearchtextbox")//locator
	private WebElement search;
	
	@FindBy(css ="twotabsearchtextbox")
	private WebElement cart;
	
	@FindBy(tagName ="twotabsearchtextbox")
	private WebElement signIn;
  
	//constructor --> veriable initialization
    public DemoHomePage (WebDriver driver) //arg-->WebDriver object
	{
    	//to initialize the all webElement of this class
		                      //browser //webpage
		PageFactory.initElements(driver, this);
	}
	
	//methods--> Action on webElement
	
	public void sendTextToSearch() {
		search.sendKeys("mobile");
	}
}
