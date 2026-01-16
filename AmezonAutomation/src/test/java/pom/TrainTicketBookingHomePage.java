package pom;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class TrainTicketBookingHomePage {

	@FindBy(xpath=("//img[@alt='minimize']"))
	private WebElement closePopup1 ;
	
	@FindBy(xpath=("//span[@data-cy='closeModal']"))
	private WebElement closePopup2 ;

	@FindBy(xpath=("//span[text()='Trains']"))
	private WebElement trainsButton;
			
	@FindBy(xpath=("//span[@data-cy='bookTrainTickets']"))
	private WebElement bookTrainsTicket ;
						
	@FindBy(xpath=("//input[@id='fromCity']"))
	private WebElement fromCity;
			
	 @FindBy(xpath=("//input[@placeholder='From']"))
	 private WebElement cityName;
						
     @FindBy(xpath=("//li[@id='react-autowhatever-1-section-0-item-0']//p[1]/span"))
	private WebElement stationSelect ;
						
	 @FindBy(xpath=("//input[@title='To']"))
	private WebElement cityToName ;
			
	 @FindBy (xpath=("//li[@id='react-autowhatever-1-section-0-item-0']//p"))
	 WebElement destinationStation ;
	
	 @FindBy(xpath=("//a[text()='Search']"))
	 private WebElement search ;
	 
	 private WebDriver driver;
	private WebDriverWait wait;
	
   public TrainTicketBookingHomePage(WebDriver driver)//driver=driver_1=new ChrimeDriver();// from test class
   {
	   
	   	PageFactory.initElements(driver, this);	
	   	
	   	this.driver=driver;
	   	this.wait=new WebDriverWait(driver, Duration.ofSeconds(60));
   }
	
	public void closePopups() {
		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
		wait.until(ExpectedConditions.visibilityOf(closePopup1));
		wait.until(ExpectedConditions.visibilityOf(closePopup2));

		this.closePopup1.click();
		this.closePopup2.click();
	}
	
    public void trainsButton() {
    	//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(60));
    	wait.until(ExpectedConditions.elementToBeClickable(trainsButton));
		this.trainsButton.click();
		
		Assert.assertEquals(this.trainsButton.getText(),"Trains","Trains button text should be as'Trains'");
		
	}
    
    public boolean bookTrainTicketsRadiobtn() {
		
 boolean active =  bookTrainsTicket.getAttribute("class").contains("active");
     return active;
	}
	
	public void sourceCity(String fromCityName) {
		this. fromCity.click();	
		 this.cityName.sendKeys(fromCityName); 
		 this.stationSelect.click();
	}
	
    public void destinationCity(String toCityName) {
		this.cityToName.sendKeys(toCityName);
		this.destinationStation.click();	
	}
    public void selectDate() {
    	LocalDate date = LocalDate.now(); 
		LocalDate futureDate = date.plusDays(15); 
		String formatDate = futureDate.format(DateTimeFormatter.ofPattern("EE MMM dd yyyy"));
		System.out.println(formatDate);
		WebElement selectDate = driver.findElement(By.xpath("//div[@aria-label='"+formatDate+"']")); 
		selectDate.click();
    }
    
    public void searchButton() {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(120));
    	wait.until(ExpectedConditions.elementToBeClickable(search));
		search.click();
    }
}
