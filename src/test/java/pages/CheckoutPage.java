package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	
	
	
   @FindBy(id="continue")
	WebElement btncontinue;
	
	@FindBy(id="last-name")
	WebElement inpLastName;
	
	@FindBy(id="postal-code")
	WebElement inpPostalCode;
	
	@FindBy(id="first-name")
	WebElement inpFirstName;
   

   public CheckoutPage(WebDriver driver)
   {
	   PageFactory.initElements(driver,this);
   }

   public void enterprofiledetails(String Fname,String Lname,String Postalcode) 
   {
	   inpFirstName.sendKeys(Fname);
	   inpLastName.sendKeys(Lname);
	   inpPostalCode.sendKeys(Postalcode);
	   
   }
  
   
   public void continueclick() 
   {
	   btncontinue.click();
	   
   }
}