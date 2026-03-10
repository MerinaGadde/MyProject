package pom_Files;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Product_Page {
	WebDriver wd;
	public Product_Page(WebDriver wd){
		this.wd = wd; 
		PageFactory.initElements(wd, this);		
	}
	
	@FindBy(xpath="//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[2]/a")WebElement productPage;
	@FindBy(id="search_product")WebElement search;
	@FindBy(id="submit_search")WebElement submitSearch;
	
	@FindBy(xpath="/html/body/section[2]/div/div/div[2]/div/div[3]/div/div[2]/ul/li/a")WebElement viewProduct;
	@FindBy(xpath="/html/body/section/div/div/div[2]/div[2]/div[2]/div/span/button")WebElement prod;
	@FindBy(xpath="//*[@id=\"cartModal\"]/div/div/div[2]/p[2]/a/u")WebElement viewCart;

	
	public void productPage() {
		productPage.click();
	}	
	
	public void EnterProduct(String pro) {
		search.sendKeys(pro);
	}
	
	public void searchBtn() {
		submitSearch.click();
	}
	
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
	
	public void view() { 
		viewCart.click(); 
		}
	
	public void ProductSearch() throws InterruptedException {
		productPage();
		EnterProduct("Top");
		searchBtn();
		viewpro();
		addprod();
		view();
	}

}
