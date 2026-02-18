package Pages_main;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Register_main {
	public WebDriver driver;
	@FindBy(xpath ="//a[text()='Register']") WebElement reg;
	@FindBy(xpath = "//input[@id=\"customer.firstName\"]")WebElement fname;
	@FindBy(xpath ="//input[@id=\"customer.lastName\"]" ) WebElement lname;
	@FindBy(xpath ="//input[@id=\"customer.address.street\"]" ) WebElement address;
	@FindBy(xpath ="//input[@id=\"customer.address.city\"]" ) WebElement city;
	@FindBy(xpath ="//input[@id=\"customer.address.state\"]" ) WebElement state;
	
	@FindBy(xpath ="//input[@id=\"customer.address.zipCode\"]" ) WebElement zipcode;
	@FindBy(xpath ="//input[@id=\"customer.phoneNumber\"]" ) WebElement phonenumber;
	
	@FindBy(xpath = "//input[@id=\"customer.ssn\"]")WebElement ssn;
	@FindBy(xpath = "//input[@id=\"customer.username\"]")WebElement uname1;
	@FindBy(xpath ="//input[@id=\"customer.password\"]" ) WebElement pass1;
	
	@FindBy(xpath ="//input[@id=\"repeatedPassword\"]" ) WebElement conpass;
	@FindBy(xpath ="//input[@value=\"Register\"]" ) WebElement regclick;
	
	public Register_main(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void myregister() {
	reg.click();
	 

	}
	
	
	
		
	public void first(String namefirst) {
		fname.sendKeys(namefirst);
	}
	public void last(String namelast) {
		lname.sendKeys(namelast);
	}
		
			public void addr(String address1) {
				address.sendKeys(address1);
			}
			
			public void city1(String cityy) {
				city.sendKeys(cityy);
			}
			public void state1(String statee) {
				state.sendKeys(statee);
			}
			public void zipcode1(String zipcodee) {
				zipcode.sendKeys(zipcodee);
			}
			public void phone(String number) {
				phonenumber.sendKeys(number);
			}
			public void ssn1(String ssnn) {
				ssn.sendKeys(ssnn);
			}
			
			public void username(String uname) {
				uname1.sendKeys(uname);
			}
			public void password(String pwd) {
				pass1.sendKeys(pwd);
			}
			public void confirm(String cpwd) {
				conpass.sendKeys(cpwd);
			}
			
			
			public void register1() {
				regclick.click();
			}
			public String getPageTitle() {
		        return driver.getTitle();
		    }

			
			
		
	}




