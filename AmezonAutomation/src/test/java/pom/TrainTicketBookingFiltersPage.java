package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TrainTicketBookingFiltersPage {

	@FindBy(xpath=("//p[text()='Available']"))
	private WebElement availableBtn;
	
	@FindBy(xpath=("//p[text()='Free Cancellation']"))
	private WebElement freeCancllation ;
	
	@FindBy(xpath=("//p[text()='1st Class AC - 1A']"))
	private WebElement class1stAC;
	
	@FindBy(xpath=("//p[text()='Duronto - D']"))
	private WebElement Duronto;
	
	@FindBy(xpath=("//div[@class='flexOne makeFlex alignItemsCenter']"))
	WebElement trainName;
	
	public TrainTicketBookingFiltersPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	public void availableCheckBoxInQuickFilter() {
		this.availableBtn.click();
	}
	
	public void freeCancllationCheckBox() {
		this.freeCancllation.click();
	}
	
	public void class1stACcheckBox() {
		this.class1stAC.click();	
	}
	
	public void DurontoCheckBox() {
		Duronto.click();
	}
	
	public void clickOnDurontoTrainFound() {
		trainName.click();	
	}
	
	
	
	
}
