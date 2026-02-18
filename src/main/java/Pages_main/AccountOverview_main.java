package Pages_main;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AccountOverview_main {

    public WebDriver driver;

    //  Accounts Overview 
    @FindBy(xpath = "//a[text()='Accounts Overview']") WebElement overviewLink;
    @FindBy(xpath = "//table[@id='accountTable']//child::a") WebElement firstAccountLink;
    @FindBy(id = "accountTable") WebElement accountTable;


    // -------- Transfer Funds 
    @FindBy(xpath = "//a[text()='Transfer Funds']") WebElement transferLink;
    @FindBy(id = "amount") WebElement transferAmount;
    @FindBy(id = "fromAccountId") WebElement transferFromAccount;
    @FindBy(id = "toAccountId") WebElement transferToAccount;
    @FindBy(xpath = "//input[@value='Transfer']") WebElement transferBtn;

    public AccountOverview_main(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // -------- Accounts Overview methods 
    public void clickAccountsOverview() {
    	overviewLink.click();
    	}
    public void clickFirstAccount() { 
    	firstAccountLink.click(); 
    	}

    // -------- Transfer Funds methods 
    public void clickTransferFunds() { 
    	transferLink.click(); 
    	}

    public void enterTransferAmount(String val) { 
    	transferAmount.sendKeys(val);
    	}

    public void selectTransferFromAccount() {
        Select s = new Select(transferFromAccount);
        s.selectByIndex(0);
    }

    public void selectTransferToAccount() {
        Select s = new Select(transferToAccount);
        s.selectByIndex(1);
    }

    public void submitTransfer() {
    	transferBtn.click(); 
    	}
    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean getAccountTable() {
        return accountTable.isDisplayed();
    }
}
