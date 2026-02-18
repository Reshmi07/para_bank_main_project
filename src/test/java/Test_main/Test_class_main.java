

package Test_main;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Base_main.Base_class_main;
import Pages_main.AccountOverview_main;
import Pages_main.BankOperations_main;
import Pages_main.Register_main;
import Pages_main.login_main;
import Pages_main.services_main;

public class Test_class_main extends Base_class_main {

	@org.testng.annotations.Test(priority = 0)
	public void reg() {
		test = extent.createTest("Register New User");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Register_main r = new Register_main(driver);

		r.myregister();

		r.first("reshmi");
		r.last("kr");
		r.addr("ernakulam");
		r.city1("kochi");
		r.state1("kerala");
		r.zipcode1("1234567");
		r.phone("9876533345");
		r.ssn1("324");
		r.username("shiny7");
		r.password("*123456*");
		r.confirm("*123456*");
		r.register1();

		//  page title check using getTitle()
		String actual = r.getPageTitle();
		System.out.println("PAGE TITLE = " + actual);
		Assert.assertEquals(actual, "ParaBank | Customer Created",
				"Registration failed!");
	}

	@org.testng.annotations.Test(priority = 1)
	public void lo() {
		test = extent.createTest("Login");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		login_main l = new login_main(driver);

		l.clickLogout();
		l.username("shiny7");
		l.pass("*123456*");
		l.mylogin();

		//  page title check using getTitle()
		String actual = l.getPageTitle();
		System.out.println("PAGE TITLE AFTER LOGIN = " + actual);
		Assert.assertEquals(actual, "ParaBank | Accounts Overview",
				"Login failed!");
	}

	@org.testng.annotations.Test(priority = 2)
	public void openccount() {
		test = extent.createTest("Open New Account");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		services_main s = new services_main(driver);

		s.clickOpenNewAccount();
		s.selectType("SAVINGS");
		s.selectFromAccount();
		s.submit();

		//  page title check using getTitle()
		String actual = s.getPageTitle();
		System.out.println("PAGE TITLE = " + actual);
		Assert.assertEquals(actual, "ParaBank | Open Account",
				"Open Account failed!");
	}

	@org.testng.annotations.Test(priority = 3)
	public void accountoverview() {
		test = extent.createTest("Account Overview");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		AccountOverview_main a = new AccountOverview_main(driver);

		a.clickAccountsOverview();


		

		//assertion
		String actual = a.getPageTitle();
		System.out.println("PAGE TITLE = " + actual);
		Assert.assertEquals(actual, "ParaBank | Accounts Overview",
				"Account Overview failed!");
		
		boolean isDisplayed = a.getAccountTable();
		System.out.println("ACCOUNT TABLE DISPLAYED = " + isDisplayed);
		Assert.assertTrue(isDisplayed,
				"Account Overview failed — table not visible!");
		a.clickFirstAccount();
	}

	@org.testng.annotations.Test(priority = 4)
	public void transferfunds() {
		test = extent.createTest("Transfer Funds");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		AccountOverview_main a = new AccountOverview_main(driver);

		a.clickTransferFunds();
		a.enterTransferAmount("100");
		a.selectTransferFromAccount();
		a.selectTransferToAccount();
		a.submitTransfer();

		//   a.getPageTitle() calls getPageTitle() in AccountOverview_main
		String actual = a.getPageTitle();
		System.out.println("PAGE TITLE AFTER TRANSFER = " + actual);
		Assert.assertEquals(actual, "ParaBank | Transfer Funds",
				"Transfer Funds failed!");
	}

	@org.testng.annotations.Test(priority = 5)
	public void billpayment() {
		test = extent.createTest("Bill Payment");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		BankOperations_main m = new BankOperations_main(driver);

		m.clickBillPay();
		m.enterPayeeName("John");
		m.enterPayeeAddress("MG Road");
		m.enterPayeeCity("Kochi");
		m.enterPayeeState("Kerala");
		m.enterPayeeZip("682001");
		m.enterPayeePhone("9876543210");
		m.enterPayeeAccount("12345");
		m.enterVerifyAccount("12345");
		m.enterBillAmount("50");
		m.selectBillFromAccount();
		m.submitBillPayment();

		//  m.getPageTitle() calls getPageTitle() in BankOperations_main
		String actual = m.getPageTitle();
		System.out.println("PAGE TITLE AFTER BILL PAY = " + actual);
		Assert.assertEquals(actual, "ParaBank | Bill Pay",
				"Bill Payment failed!");
	}

	@org.testng.annotations.Test(priority = 6)
	public void updatecontact() {
		test = extent.createTest("Update Contact Info");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		BankOperations_main m = new BankOperations_main(driver);

		m.clickUpdateContact();
		m.clearAndEnterFirstName("Reshmi");
		m.clearAndEnterLastName("KR");
		m.clearAndEnterStreet("MG Road");
		m.clearAndEnterCity("Kochi");
		m.clearAndEnterState("Kerala");
		m.clearAndEnterZip("682001");
		m.clearAndEnterPhone("9876543210");
		m.submitUpdateContact();

		//  m.getPageTitle() calls getPageTitle() in BankOperations_main
		String actual = m.getPageTitle();
		System.out.println("PAGE TITLE AFTER UPDATE = " + actual);
		Assert.assertEquals(actual, "ParaBank | Update Profile",
				"Update Contact failed!");
	}

	@org.testng.annotations.Test(priority = 7)
	public void requestloan() {
		test = extent.createTest("Request Loan");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		BankOperations_main m = new BankOperations_main(driver);

		m.clickRequestLoan();
		m.enterLoanAmount("1000");
		m.enterDownPayment("100");
		m.selectLoanFromAccount();
		m.submitLoan();

		//  m.getPageTitle() calls getPageTitle() in BankOperations_main
		String actual = m.getPageTitle();
		System.out.println("PAGE TITLE AFTER LOAN = " + actual);
		Assert.assertEquals(actual, "ParaBank | Loan Request",
				"Request Loan failed!");
	}

	@org.testng.annotations.Test(priority = 8)
	public void logout() {
		test = extent.createTest("Logout");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		BankOperations_main m = new BankOperations_main(driver);

		m.clickLogout();

		// check login form visible using isDisplayed()
		login_main l = new login_main(driver);
		boolean isDisplayed = l.getLoginForm();
		System.out.println("LOGIN FORM VISIBLE = " + isDisplayed);
		Assert.assertTrue(isDisplayed,
				"Logout failed — login form not visible!");
	}
}
/*package Test_main;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Base_main.Base_class_main;
import Pages_main.AccountOverview_main;
import Pages_main.BankOperations_main;
import Pages_main.Register_main;
import Pages_main.login_main;
import Pages_main.services_main;

public class Test_class_main extends Base_class_main {

	@org.testng.annotations.Test(priority = 0)
	public void reg() throws InterruptedException {
		test = extent.createTest("Register New User");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Register_main r = new Register_main(driver);

		r.myregister();

		r.first("reshmi");
		r.last("kr");
		r.addr("ernakulam");
		r.city1("kochi");
		r.state1("kerala");
		r.zipcode1("1234567");
		r.phone("9876533345");
		r.ssn1("324");
		r.username("shiny4");
		r.password("*123456*");
		r.confirm("*123456*");
		r.register1();

		// ✅ Wait for page to load
		Thread.sleep(3000);

		// page title check using getTitle()
		String actual = r.getPageTitle();
		System.out.println("PAGE TITLE = " + actual);
		Assert.assertEquals(actual, "ParaBank | Customer Created",
				"Registration failed!");
	}

	@org.testng.annotations.Test(priority = 1)
	public void lo() {
		test = extent.createTest("Login");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		login_main l = new login_main(driver);

		l.username("shiny4");
		l.pass("*123456*");
		l.mylogin();

		// page title check using getTitle()
		String actual = l.getPageTitle();
		System.out.println("PAGE TITLE AFTER LOGIN = " + actual);
		Assert.assertEquals(actual, "ParaBank | Accounts Overview",
				"Login failed!");
	}

	@org.testng.annotations.Test(priority = 2)
	public void openccount() {
		test = extent.createTest("Open New Account");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		services_main s = new services_main(driver);

		s.clickOpenNewAccount();
		s.selectType("SAVINGS");
		s.selectFromAccount();
		s.submit();

		// page title check using getTitle()
		String actual = s.getPageTitle();
		System.out.println("PAGE TITLE = " + actual);
		Assert.assertEquals(actual, "ParaBank | Open Account",
				"Open Account failed!");
	}

	@org.testng.annotations.Test(priority = 3)
	public void accountoverview() {
		test = extent.createTest("Account Overview");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		AccountOverview_main a = new AccountOverview_main(driver);

		a.clickAccountsOverview();

		// assertion
		String actual = a.getPageTitle();
		System.out.println("PAGE TITLE = " + actual);
		Assert.assertEquals(actual, "ParaBank | Accounts Overview",
				"Account Overview failed!");

		boolean isDisplayed = a.getAccountTable();
		System.out.println("ACCOUNT TABLE DISPLAYED = " + isDisplayed);
		Assert.assertTrue(isDisplayed,
				"Account Overview failed — table not visible!");
		a.clickFirstAccount();
	}

	@org.testng.annotations.Test(priority = 4)
	public void transferfunds() throws InterruptedException {
		test = extent.createTest("Transfer Funds");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		AccountOverview_main a = new AccountOverview_main(driver);

		a.clickTransferFunds();

		// ✅ Wait for page to load
		Thread.sleep(2000);

		a.enterTransferAmount("100");
		a.selectTransferFromAccount();
		a.selectTransferToAccount();
		a.submitTransfer();

		// page title check using getTitle()
		String actual = a.getPageTitle();
		System.out.println("PAGE TITLE AFTER TRANSFER = " + actual);
		Assert.assertEquals(actual, "ParaBank | Transfer Funds",
				"Transfer Funds failed!");
	}

	@org.testng.annotations.Test(priority = 5)
	public void billpayment() throws InterruptedException {
		test = extent.createTest("Bill Payment");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		BankOperations_main m = new BankOperations_main(driver);

		m.clickBillPay();

		// ✅ Wait for page to load
		Thread.sleep(2000);

		m.enterPayeeName("John");
		m.enterPayeeAddress("MG Road");
		m.enterPayeeCity("Kochi");
		m.enterPayeeState("Kerala");
		m.enterPayeeZip("682001");
		m.enterPayeePhone("9876543210");
		m.enterPayeeAccount("12345");
		m.enterVerifyAccount("12345");
		m.enterBillAmount("50");
		m.selectBillFromAccount();
		m.submitBillPayment();

		// page title check using getTitle()
		String actual = m.getPageTitle();
		System.out.println("PAGE TITLE AFTER BILL PAY = " + actual);
		Assert.assertEquals(actual, "ParaBank | Bill Pay",
				"Bill Payment failed!");
	}

	@org.testng.annotations.Test(priority = 6)
	public void updatecontact() {
		test = extent.createTest("Update Contact Info");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		BankOperations_main m = new BankOperations_main(driver);

		m.clickUpdateContact();
		m.clearAndEnterFirstName("Reshmi");
		m.clearAndEnterLastName("KR");
		m.clearAndEnterStreet("MG Road");
		m.clearAndEnterCity("Kochi");
		m.clearAndEnterState("Kerala");
		m.clearAndEnterZip("682001");
		m.clearAndEnterPhone("9876543210");
		m.submitUpdateContact();

		// page title check using getTitle()
		String actual = m.getPageTitle();
		System.out.println("PAGE TITLE AFTER UPDATE = " + actual);
		Assert.assertEquals(actual, "ParaBank | Update Profile",
				"Update Contact failed!");
	}

	@org.testng.annotations.Test(priority = 7)
	public void requestloan() {
		test = extent.createTest("Request Loan");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		BankOperations_main m = new BankOperations_main(driver);

		m.clickRequestLoan();
		m.enterLoanAmount("1000");
		m.enterDownPayment("100");
		m.selectLoanFromAccount();
		m.submitLoan();

		// page title check using getTitle()
		String actual = m.getPageTitle();
		System.out.println("PAGE TITLE AFTER LOAN = " + actual);
		Assert.assertEquals(actual, "ParaBank | Loan Request",
				"Request Loan failed!");
	}

	@org.testng.annotations.Test(priority = 8)
	public void logout() {
		test = extent.createTest("Logout");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		BankOperations_main m = new BankOperations_main(driver);

		m.clickLogout();

		// check login form visible using isDisplayed()
		login_main l = new login_main(driver);
		boolean isDisplayed = l.getLoginForm();
		System.out.println("LOGIN FORM VISIBLE = " + isDisplayed);
		Assert.assertTrue(isDisplayed,
				"Logout failed — login form not visible!");
	}
}*/