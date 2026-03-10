package pom_Files;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class AddProduct {
	
	WebDriver wd;
	public AddProduct(WebDriver wd) {
		this.wd = wd; 
		PageFactory.initElements(wd, this);		
	}

	@FindBy(xpath="/html/body/section[2]/div/div/div[2]/div[1]/div[2]/div/div[2]/ul/li/a")WebElement viewProduct;
	@FindBy(xpath="/html/body/section/div/div[1]/div[2]/div[2]/div[2]/div/span/button")WebElement prod;
	@FindBy(xpath="//*[@id=\"cartModal\"]/div/div/div[3]/button")WebElement contBtn;
	@FindBy(xpath="//*[@id=\"cartModal\"]/div/div/div[2]/p[2]/a/u")WebElement viewCart;

	public void scrollToViewBtn() {
	    JavascriptExecutor js = (JavascriptExecutor) wd;
	    js.executeScript("arguments[0].scrollIntoView(true);", viewProduct);
	}
	
	public void viewpro() throws InterruptedException { 
		scrollToViewBtn();
		Thread.sleep(2000);
		viewProduct.click(); 
		}
	
	public void addprod() { 
		prod.click(); 
		}
	
	public void cont() { 
		contBtn.click(); 
		} 
	
//	public void view() { 
//		viewCart.click(); 
//		}
//	
	public void productsAdd() throws InterruptedException {
		viewpro();
		addprod();
		cont();
		addprod();
		//view();
	}

}
