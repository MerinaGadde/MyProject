package pom_Files;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_Page {
	public Home_Page(WebDriver wd) {
		PageFactory.initElements(wd, this);		
	}
	
	//Repository of elements
	//@FindBy(xpath="//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[1]/a")WebElement home;
	//@FindBy(xpath="//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[2]/a")WebElement product;
	//@FindBy(xpath="//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[3]/a")WebElement viewCart;
	@FindBy(xpath="//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")WebElement signUp;
	@FindBy(xpath="//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")WebElement lgout;
	
	//Repositories of method
	public void signUp_button(){
		signUp.click();
	}
	public void logoutBtn() {
		lgout.click();
	}
	
	public void Home_Page() throws InterruptedException{
		signUp_button();
		Thread.sleep(2000);
	}
	public void LogOut() throws InterruptedException {
		Thread.sleep(2000);
		logoutBtn();
	}

}
