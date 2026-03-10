package pom_Files;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class Project_TestCase {
	public WebDriver wd;
	
	@BeforeMethod
	 public void setup() {
        wd = new EdgeDriver();
        wd.manage().window().maximize();
        wd.get("https://automationexercise.com/");
        wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
	
  @Test
  public void testcases() throws InterruptedException {
	  Home_Page home=new Home_Page(wd);
	  home.Home_Page();
	  
	  Signup_LoginPage log=new Signup_LoginPage(wd);
	  log.Login_Process();
	  
	  AddProduct add=new AddProduct(wd);
	  add.productsAdd();
	  
	  Product_Page pro= new Product_Page(wd);
	  pro.ProductSearch();
	  
	  Cart_Page cart=new Cart_Page(wd);
	  cart.OrderPlace();
	  
	  home.LogOut();
  }
  
  @AfterMethod
  public void teardown() {
	  wd.close();
  }
  
  
}
