package Pages_main;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


   public class login_main {
	   public WebDriver driver;

	    @FindBy(xpath ="//input[@name=\"username\"]" ) WebElement uname;
	   @FindBy(xpath = "//input[@name=\"password\"]")WebElement pass;
	   @FindBy(xpath ="//input[@value=\"Log In\"]" ) WebElement login;
	   @FindBy(xpath = "//a[text()='Log Out']") WebElement logoutbtn;
	 
	   public login_main(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
			 
		}
	  

		public void username(String user) {
			uname.sendKeys(user);
		}
		public void pass(String pwd1) {
			pass.sendKeys(pwd1);
		}
		 public void mylogin() {
				login.click();
				}
		 public void clickLogout() {
			 logoutbtn.click();
			 }
		 public String getPageTitle() {
		        return driver.getTitle();
		    }

		    public boolean getLoginForm() {
		        return uname.isDisplayed();
		    }


}
