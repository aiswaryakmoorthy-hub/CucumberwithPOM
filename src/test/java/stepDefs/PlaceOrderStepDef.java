package stepDefs;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.TestBase;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import pages.CheckoutOverviewPage;
import pages.CheckoutPage;

import pages.LoginPage;
import pages.ProductListPage;

public class PlaceOrderStepDef {

WebDriver driver;
LoginPage loginPage;
ProductListPage listPage;
CheckoutPage checkoutpage;
CheckoutOverviewPage checkoutoverviewpage;
CartPage cartpage ;


public PlaceOrderStepDef() //constructor 

{
	driver=TestBase.getDriver();
	loginPage=new LoginPage(driver);
	listPage= new ProductListPage(driver);
	checkoutpage=new CheckoutPage(driver);
	checkoutoverviewpage=new CheckoutOverviewPage(driver);
	cartpage=new CartPage(driver);
	
}


@Given("User is on login Page")
public void user_is_on_login_page() {
	
   TestBase.openUrl("https://www.saucedemo.com/");
}


@When("User enters {string} and {string}")
public void user_enters_and(String strUsr, String strPwd)

{
	loginPage.loginIntoApp(strUsr, strPwd);
	
	
}


@Then("User should be on Home Page")
public void user_should_be_on_home_page() {
    
	Assert.assertTrue(listPage.isHeaderDisp());
	
}



@When("User add item to cart")
public void user_add_item_to_cart() {
	
	 listPage.addItems("Sauce Labs Backpack", "Sauce Labs Bike Light");
	 
    
}


@Then("item must be added")
public void item_must_be_added() {
	 listPage.navigateToCartPage();
	 Assert.assertTrue(cartpage.isItemsAdded());
	
}





@Given("User is on cart page")
public void user_is_on_cart_page() {
	
	listPage.navigateToCartPage();
    
}


@When("User do checkout")
public void user_do_checkout() {
   cartpage.chkoutOrder();
}


@Then("Should navigate to Checkout page")
public void should_navigate_to_checkout_page() {
	
	 checkoutpage.enterprofiledetails("Test", "Test", "Test");
	 checkoutpage.continueclick();
	 checkoutoverviewpage.Finish();
	 Assert.assertTrue(checkoutoverviewpage.finishconfirmation());
	 System.out.println("items purchased");
	 
}


@Given("Cart must have items")
public void cart_must_have_items() {
	  cartpage.isItemsAdded();
}


@When("User delete an item")
public void user_delete_an_item() {
    
	cartpage.deleteitemsfromcart("Sauce Labs Backpack","Sauce Labs Bike Light");
	
	
}


@Then("Should delete item from cart")
public void should_delete_item_from_cart() {

	Assert.assertTrue(cartpage.isItemsAdded());
	System.out.println("Items deleted");

	
	
		
	}
	
  
}









	
	

