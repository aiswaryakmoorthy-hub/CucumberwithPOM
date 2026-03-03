package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage {
	
	WebDriver driver;//complete verify
	
	@FindBy(css="span.title")
	WebElement TitleOverview;
	
	@FindBy(id="finish")
	WebElement btnfinish;
	
	@FindBy(css="h2.complete-header")
	
	WebElement completeHeader;
	
	@FindBy(id="checkout_complete_container")
	
	WebElement checkoutcomplete;

	public CheckoutOverviewPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	
	
	public void Finish() {
		
		if (TitleOverview.isDisplayed())
		{
			btnfinish.click();
			
		}
		
		
	}

	
	public boolean finishconfirmation() {
		
		return checkoutcomplete.isDisplayed();
	}
}
