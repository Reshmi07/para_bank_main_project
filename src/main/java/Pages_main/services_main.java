

package Pages_main;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class services_main {

    public WebDriver driver;

    @FindBy(xpath = "//a[text()='Open New Account']") WebElement openNewAccountLink;
    @FindBy(id = "type") WebElement accountType;
    @FindBy(id = "fromAccountId") WebElement fromAccount;
    @FindBy(xpath = "//input[@value='Open New Account']") WebElement submitbtn;

    public services_main(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickOpenNewAccount() { 
    	
    	openNewAccountLink.click();
    	}

    public void selectType(String type) {
        Select s = new Select(accountType);
        s.selectByVisibleText(type);   // "CHECKING" or "SAVINGS"
    }

    public void selectFromAccount() {
        Select s = new Select(fromAccount);
        s.selectByIndex(0);            
    }

    public void submit() {
    	
    	submitbtn.click();
    	}
    public String getPageTitle() {
        return driver.getTitle();
    }
}




