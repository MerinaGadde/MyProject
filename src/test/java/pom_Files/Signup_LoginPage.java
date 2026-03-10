package pom_Files;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Signup_LoginPage {
	public Signup_LoginPage(WebDriver wd) {
		PageFactory.initElements(wd, this);		
	}
	//Repository of elements
		@FindBy(xpath="//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[1]/a")WebElement home;
		@FindBy(xpath="//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[4]/a")WebElement signUp;
		
		@FindBy(xpath="//*[@id=\"form\"]/div/div[1]/div[1]/div/form/input[2]")WebElement email_Login;
		@FindBy(xpath="//*[@id=\"form\"]/div/div[1]/div[1]/div/form/input[3]")WebElement password_Login;
		@FindBy(xpath="//*[@id=\"form\"]/div/div[1]/div[1]/div/form/button")WebElement Btn_Login;
		
		@FindBy(xpath="//*[@id=\"form\"]/div/div[1]/div[3]/div/form/input[2]")WebElement name_signup;
		@FindBy(xpath="//*[@id=\"form\"]/div/div[1]/div[3]/div/form/input[3]")WebElement email_signup;
		@FindBy(xpath="//*[@id=\"form\"]/div/div[1]/div[3]/div/form/button")WebElement btn_signup;
		
		
		//Repositories of method
		public void signUp_button(){
			signUp.click();
		}
		
		public void enterName(String name) {
			name_signup.sendKeys(name);
		}		
		public void enterEmail(String em) {
			email_signup.sendKeys(em);
		}		
		public void signup() {
			btn_signup.click();
		}	
		
		public void emailLogin(String email) {
			email_Login.sendKeys(email);
		}		
		public void password(String pass) {
			password_Login.sendKeys(pass);
		}
		public void BtnLogin() {
			Btn_Login.click();;
		}
		
		public void Signup_Process(String name,String em) {
			signUp_button();
			enterName(name);
			enterEmail(em);
			signup();
		}
		
		public void Login_Process() {
			emailLogin("mery@gmail.com");
			password("Mery123");
			BtnLogin();
		}

}
