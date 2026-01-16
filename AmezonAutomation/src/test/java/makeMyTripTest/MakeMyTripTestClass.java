package makeMyTripTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pom.TrainTicketBookingHomePage;

public class MakeMyTripTestClass {

	public static void main(String[] args) {
		
		WebDriver driver_1=new ChromeDriver();
		
		TrainTicketBookingHomePage trainTicketHomePage=new TrainTicketBookingHomePage(driver_1);

	}

}
