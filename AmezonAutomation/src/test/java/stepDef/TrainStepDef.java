package stepDef;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.BookTrainHomePage;

public class TrainStepDef {

	private BookTrainHomePage bookTrainHomePage;
	private WebDriver driver;
	
	@Given ("User hit the URL")	
	public void hit_the_URL() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
	}
	@Given ("User click on close login popup")
	 public void close_popup() throws InterruptedException  {
	  this.bookTrainHomePage = new BookTrainHomePage(driver);
	  this.bookTrainHomePage.clickClosePopup(); 
	}     
	  @Given ("User select on Trains option")
	  public void select_Trains_Option() {
	  this.bookTrainHomePage = new BookTrainHomePage(driver);	
	this.bookTrainHomePage.clickTrainsTab();
			}

		@Given ("User close Ai popup") 
		public void close_Ai_Popup() {
			this.bookTrainHomePage = new BookTrainHomePage(driver);
			this.bookTrainHomePage.clickAiPopUp();
			
			this.bookTrainHomePage.verifyTrainsHomePageTitle();
			this.bookTrainHomePage.verifyTrainHomePageUrl();
		}
		
		@Given ("User click on {string} option")
		public void click_Book_Train_Tickets_Option(String type) {
			this.bookTrainHomePage = new BookTrainHomePage(driver);
			this.bookTrainHomePage.verifyTrainButtonTypes(type);

		}
		
		@When ("User click and enter {string} as a source city and select matched city {string}")
		public void click_and_Enter_and_Select_Source_City(String enterCity,String expCity)
		{
			this.bookTrainHomePage = new BookTrainHomePage(driver);
			this.bookTrainHomePage.verifySourceCity(enterCity, expCity);
		}
		
		@When ("User enter {string} as a destination city and select matched city {string}")
		public void click_and_Enter_and_Select_Destination_City(String enterCity,String expCity) {
			this.bookTrainHomePage = new BookTrainHomePage(driver);
			this.bookTrainHomePage.verifyToCity(enterCity, expCity);
		}
		
		@When ("User select the travel date {int} days from today")
		public void select_Travel_Date(int date) {
			this.bookTrainHomePage = new BookTrainHomePage(driver);
			this.bookTrainHomePage.selectAndVerifyJourneyDateFromCalender(date);
		}
		
		@When ("User select the travel class")
		public void select_Travel_Class() {
			this.bookTrainHomePage = new BookTrainHomePage(driver);
			this.bookTrainHomePage.selectAllClass();
		}
		
		@Then ("User click on search button")
		public void click_Search_Button() {
			this.bookTrainHomePage = new BookTrainHomePage(driver);
			this.bookTrainHomePage.clickOnSearch();
		}
	}

