package page;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class BookTrainHomePage {
	@FindBy (xpath = "(//div[@class='tp-dt-header-icon'])[2]")
	private	WebElement aiPopup;
	
	@FindBy (xpath = "//span[@data-cy='closeModal']")	
	private	WebElement close;	
	
	@FindBy (xpath = "//span[text()='Trains']")
	private	WebElement trains;

	@FindBy (xpath = "//span[@data-cy='bookTrainTickets']")
	private	WebElement bookTrainTickets;

	@FindBy (xpath = "//span[@class='appendRight10']")
	private WebElement checkPNRStatus;

	@FindBy (xpath = "//span[text()='Live Train Status']")
	private WebElement liveTrainStatus;

	@FindBy (css = "#fromCity")
	private	WebElement fromCity;

	@FindBy (xpath = "//input[@placeholder='From']")
	private	WebElement searchFromCity;

	@FindBy (xpath = "//ul[@class='react-autosuggest__suggestions-list']//li//div/span")
	List<WebElement> suggestionList;

	@FindBy (xpath = "//input[@placeholder='To']")
	private	WebElement searchToCity;

	@FindBy (xpath = "//ul//li[contains(text(),'All Class')]")
	private	WebElement classSelect;

	@FindBy (xpath = "//a[text()='Search']")
	private	WebElement search;

	private WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;

	public BookTrainHomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	    this.wait = new WebDriverWait(driver, Duration.ofSeconds(120));
	    this.js = (JavascriptExecutor) driver;
	    }

	public void clickClosePopup() throws InterruptedException  {
		Thread.sleep(5000);
		//this.js.executeScript("document.body.style.zoom='60%'");
		this.aiPopup.click();
		
		this.wait.until(ExpectedConditions.elementToBeClickable(this.close));
		Thread.sleep(5000);
		this.close.click();
		Assert.assertTrue(this.close.isDisplayed(),"Close icon is not visible on popup");
	}
	public void clickTrainsTab() {
		this.wait.until(ExpectedConditions.elementToBeClickable(this.trains));
		this.trains.click();
		Assert.assertTrue(this.trains.getAttribute("class").contains("active"),"Trains tab is not selected");
	 }
	public void clickAiPopUp() {
			this.aiPopup.click();
		}
	public void verifyTrainsHomePageTitle() {
		String actualTitle = driver.getTitle();
		String expectedTitle = "MakeMyTrip - #1 Travel Website 50% OFF on Hotels, Flights & Holiday";
		Assert.assertEquals(actualTitle,expectedTitle,"Trains home page title does not match expected value");
	}
	public void verifyTrainHomePageUrl() {
		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://www.makemytrip.com/railways/";
		Assert.assertEquals(actualUrl, expectedUrl,"Page URL does not match expected value");
	}

	public void verifyTrainButtonTypes(String type) {
		this.js.executeScript("document.body.style.zoom='60%'");
		boolean status = false;
		if(type.equalsIgnoreCase("Book Train Tickets")) {
			status = this.bookTrainTickets.isEnabled();
		}
		if(type.equalsIgnoreCase("Check PNR Status")) {
			status = this.checkPNRStatus.isSelected();
		}
		if(type.equalsIgnoreCase("Live Train Status")) {
			status = this.liveTrainStatus.isSelected();
		
			Assert.assertEquals(status, true,"Fail to verify "+type+" radio button is selected");
			//OR
			//Assert.assertTrue(status, "Button should be selected");
		}
	}
	  //OR Separate method

	/*public void verifyPNRStatusButton() {
		if(this.checkPNRStatus.isSelected()) {
			System.out.println(this.checkPNRStatus.getText());
		}else {
				this.checkPNRStatus.click();
		}
		Assert.assertEquals(this.checkPNRStatus.isSelected(), true, "Check PNR status button should be selected after clicking");
	}
	public void verifyLiveTrainStatusButton() {
		if(this.liveTrainStatus.isSelected()) {
			System.out.println(this.liveTrainStatus.getText());
		}else {
			this.liveTrainStatus.click();
		}
		Assert.assertEquals(this.liveTrainStatus.isSelected(), true, "Live train status button should be selected after clicking");
	}
	public void verifyBookTrainTicketsButton() {
		if(this.bookTrainTickets.isEnabled()){
	  	     System.out.println(this.bookTrainTickets.getText());
	  	   }else{
	  		this.bookTrainTickets.click();
	  	   }
		Assert.assertEquals(this.bookTrainTickets.isEnabled(),true, "Book Train ticket option should be selected after clicking");
	}*/

	public void verifySourceCity(String enterCity,String expCity) {
		this.js.executeScript("document.body.style.zoom='50%'");
		this.fromCity.click();
		
		this.wait.until(ExpectedConditions.visibilityOf(this.searchFromCity));
		this.searchFromCity.sendKeys(enterCity);
		
		Assert.assertEquals(this.searchFromCity.getAttribute("Value"),enterCity,"Fail to verify enter city search as expected city");
		
		this.wait.until(ExpectedConditions.visibilityOfAllElements(this.suggestionList));
		for(WebElement e : this.suggestionList) {
			String list = e.getText().trim();
			Assert.assertFalse(list.isEmpty(),enterCity +"is not found in suggestions list");     //isBlank gives false only when text is present for whitespace TRUE
			
		  	if(list.toUpperCase().contains(expCity)) {
			        e.click();
		        
		Assert.assertTrue(list.toUpperCase().contains(expCity.toUpperCase()),"Expected city"+expCity+ "this city is not found in suggestion list");     
			        break;
		  	    }
	  	}
	}	
	public void verifyToCity(String enterCity,String expCity) {
		this.wait.until(ExpectedConditions.visibilityOf(this.searchToCity));
		this.searchToCity.sendKeys(enterCity);

		this.wait.until(ExpectedConditions.visibilityOfAllElements(this.suggestionList));
		for(WebElement e : this.suggestionList) {
			String list = e.getText().trim();
			Assert.assertFalse(list.isEmpty(),enterCity+"is not found in suggestions list");
			
	  	  if(list.toUpperCase().contains(expCity)) {
		        e.click();
		        
		    Assert.assertTrue(list.toUpperCase().contains(expCity.toUpperCase()),"expected city"+expCity+ "this city is not found in suggestion list");   
		   Assert.assertTrue(e.getAttribute("value").contains(enterCity),"entter city in not display");     
		  
		        break;
	  	   }
	  	}
	}

	public void selectAndVerifyJourneyDateFromCalender(int date) {
		
	    LocalDate  CurrentDate = LocalDate.now();
	    LocalDate journeyStartDate = CurrentDate.plusDays(date);
	    
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EE MMM dd yyyy"); 
	    String formattedJourneyDate = journeyStartDate.format(formatter);
	    System.out.println("Journey stars from date : "+formattedJourneyDate);
	      
	    WebElement dateSelect = driver.findElement(By.xpath("//div[@aria-label='"+formattedJourneyDate+"']"));
	    dateSelect.click();
	   //verify right date is selected
	    
	    String selectedClass = dateSelect.getAttribute("class");
	    
	    Assert.assertTrue(selectedClass.contains("selected"), "the date you expect to be select is not selected in calender");
	}

	public void selectAllClass() {
	  this.classSelect.click();
	 Assert.assertTrue(this.classSelect.getText().contains("All Class"),"the class you selected is not matching with All Class");
	}
	public void clickOnSearch() {
		this.search.click();
	Assert.assertEquals(this.search.getText(), "Search","Search button text is should be as 'Search'");	
	}
	}

