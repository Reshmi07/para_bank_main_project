package Pages_main;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class BankOperations_main {

    public WebDriver driver;

    // -------- Bill Payment 
    @FindBy(xpath = "//a[text()='Bill Pay']") WebElement billPayLink;
    @FindBy(name = "payee.name") WebElement payeeName;
    @FindBy(name = "payee.address.street") WebElement payeeAddress;
    @FindBy(name = "payee.address.city") WebElement payeeCity;
    @FindBy(name = "payee.address.state") WebElement payeeState;
    @FindBy(name = "payee.address.zipCode") WebElement payeeZip;
    @FindBy(name = "payee.phoneNumber") WebElement payeePhone;
    @FindBy(name = "payee.accountNumber") WebElement payeeAccount;
    @FindBy(name = "verifyAccount") WebElement verifyAccount;
    @FindBy(name = "amount") WebElement billAmount;
    @FindBy(name = "fromAccountId") WebElement billFromAccount;
    @FindBy(xpath = "//input[@value='Send Payment']") WebElement sendPaymentBtn;

    // -------- Update Contact Info 
    @FindBy(xpath = "//a[text()='Update Contact Info']") WebElement updateContactLink;
    @FindBy(id = "customer.firstName") WebElement firstName;
    @FindBy(id = "customer.lastName") WebElement lastName;
    @FindBy(id = "customer.address.street") WebElement street;
    @FindBy(id = "customer.address.city") WebElement city;
    @FindBy(id = "customer.address.state") WebElement state;
    @FindBy(id = "customer.address.zipCode") WebElement zipCode;
    @FindBy(id = "customer.phoneNumber") WebElement phoneNumber;
    @FindBy(xpath = "//input[@value='Update Profile']") WebElement updateBtn;

    // -------- Request Loan --------
    @FindBy(xpath = "//a[text()='Request Loan']") WebElement requestLoanLink;
    @FindBy(id = "amount") WebElement loanAmount;
    @FindBy(id = "downPayment") WebElement downPayment;
    @FindBy(id = "fromAccountId") WebElement loanFromAccount;
    @FindBy(xpath = "//input[@value='Apply Now']") WebElement applyBtn;

    // -------- Logout --------
    @FindBy(xpath = "//a[text()='Log Out']") WebElement logoutLink;

    public BankOperations_main(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // -------- Bill Payment methods --------
    public void clickBillPay() {
    	billPayLink.click();
    	}
    public void enterPayeeName(String val) {
    	payeeName.sendKeys(val);
    	}
    
    public void enterPayeeAddress(String val) {
    	payeeAddress.sendKeys(val);
    	}
    public void enterPayeeCity(String val) {
    	payeeCity.sendKeys(val); 
    	}
    public void enterPayeeState(String val) { 
    	
    	payeeState.sendKeys(val);
    	}
    public void enterPayeeZip(String val) { 
    	payeeZip.sendKeys(val); 
    	}
    public void enterPayeePhone(String val) {
    	payeePhone.sendKeys(val);
    	}
    public void enterPayeeAccount(String val) {
    	payeeAccount.sendKeys(val);
    	}
    public void enterVerifyAccount(String val) {
    	verifyAccount.sendKeys(val);
    	}
    public void enterBillAmount(String val) {
    	billAmount.sendKeys(val);
    	}
    public void selectBillFromAccount() {
        Select s = new Select(billFromAccount);
        s.selectByIndex(0);
    }
    public void submitBillPayment() {
    	sendPaymentBtn.click(); 
    	}

    // -------- Update Contact Info methods --------
    public void clickUpdateContact() { 
    	updateContactLink.click(); 
    	}
    public void clearAndEnterFirstName(String val) {
    	
    	firstName.clear(); firstName.sendKeys(val); 
    	}
    public void clearAndEnterLastName(String val) { 
    	lastName.clear(); lastName.sendKeys(val); 
    	}
    public void clearAndEnterStreet(String val) { 
    	street.clear(); street.sendKeys(val);
    	}
    public void clearAndEnterCity(String val) {
    	city.clear(); city.sendKeys(val); 
    	}
    public void clearAndEnterState(String val) {
    	state.clear(); state.sendKeys(val); 
    	}
    public void clearAndEnterZip(String val) {
    	zipCode.clear(); zipCode.sendKeys(val); 
    	}
    public void clearAndEnterPhone(String val) { 
    	phoneNumber.clear(); phoneNumber.sendKeys(val); 
    	}
    public void submitUpdateContact() { 
    	updateBtn.click(); 
    	}

    // -------- Request Loan methods 
    public void clickRequestLoan() { 
    	requestLoanLink.click(); 
    	}
    public void enterLoanAmount(String val) {
    	loanAmount.sendKeys(val);
    	}
    public void enterDownPayment(String val) { 
    	downPayment.sendKeys(val); 
    	}
    public void selectLoanFromAccount() {
        Select s = new Select(loanFromAccount);
        s.selectByIndex(0);
    }
    public void submitLoan() {
    	applyBtn.click();
    	}

    // -------- Logout method 
    public void clickLogout() { 
    	logoutLink.click();
    	}
    //Assertion methods for billpayment, updatecontact, requestloan
    public String getPageTitle() {
        return driver.getTitle();
    }
}