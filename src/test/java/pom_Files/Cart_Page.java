package pom_Files;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart_Page {
	WebDriver wd;
	public Cart_Page(WebDriver wd) {
		 this.wd = wd;
		PageFactory.initElements(wd, this);	
	}
	
	@FindBy(css="a[href='/view_cart']")WebElement cartPage;
	@FindBy(xpath="//*[@id=\"do_action\"]/div[1]/div/div/a")WebElement proceedCheckout;
	@FindBy(xpath="//*[@id=\"cart_items\"]/div/div[7]/a")WebElement orderPlaceBtn;
	
	//Payment section details
	@FindBy(name="name_on_card")WebElement cardName;
	@FindBy(name="card_number")WebElement cardNumber;
	@FindBy(name="cvc")WebElement cardCVC;
	@FindBy(name="expiry_month")WebElement expiryMonth;
	@FindBy(name="expiry_year")WebElement expiryYear;
	@FindBy(id="submit")WebElement ConfirmOrderBtn;
	
	@FindBy(xpath="//*[@id=\"form\"]/div/div[1]/div/a")WebElement invoice;
	@FindBy(xpath="//*[@id=\"form\"]/div/div[1]/div/div/a")WebElement contBtn;

	public void CartPage() {
		cartPage.click();
	}
	public void checkout() {
		proceedCheckout.click();
	}
	
	public void scrollToOrderButton() {
	    JavascriptExecutor js = (JavascriptExecutor) wd;
	    js.executeScript("arguments[0].scrollIntoView(true);", orderPlaceBtn);
	}
	
	public void order() throws InterruptedException {
		scrollToOrderButton();
		Thread.sleep(2000);
		orderPlaceBtn.click();
	}
	
	public void paymentSection(String name, String num, String cvc, String month, String year) throws InterruptedException {
		cardName.sendKeys(name);
		Thread.sleep(2000);
		cardNumber.sendKeys(num);
		Thread.sleep(2000);
		cardCVC.sendKeys(cvc);
		expiryMonth.sendKeys(month);
		expiryYear.sendKeys(year);
		Thread.sleep(2000);
		ConfirmOrderBtn.click();
		invoice.click();
		Thread.sleep(3000);
		contBtn.click();
	}
	
	
	
	public void OrderPlace() throws InterruptedException {
		CartPage();
		checkout();
		order();
		paymentSection("Abc","123456789","266","11","2029");
		
	}
	
}
