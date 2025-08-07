package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

	WebDriver driver;

	@Given("The user is on the Swag Labs login page")
	public void the_user_is_on_the_login_page() {
		System.setProperty("webdriver.edge.driver",
				"C:\\Users\\sankarasetty.venka\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}

	@When("The user enters username {string}")
	public void the_user_enters_username(String username) {
		driver.findElement(By.id("user-name")).sendKeys(username);
	}

	@When("The user enters password {string}")
	public void the_user_enters_password(String password) {
		driver.findElement(By.id("password")).sendKeys(password);
	}

	@When("The user clicks the login button")
	public void the_user_clicks_login_button() {
		driver.findElement(By.id("login-button")).click();
	}

	@Then("The user should be redirected to the inventory page")
	public void the_user_should_be_redirected_to_inventory_page() {
		boolean isInventoryPage = driver.getCurrentUrl().contains("inventory.html");
		assert isInventoryPage : "User is not on inventory page";
	}

	@Then("An error message should be displayed indicating the user is locked out")
	public void error_message_for_locked_out_user() {
		String errorText = driver.findElement(By.cssSelector("[data-test='error']")).getText();
		assert errorText.contains("locked out") : "Expected locked out error message";
	}

	@Then("An error message should be displayed indicating invalid credentials")
	public void error_message_for_invalid_credentials() {
		String errorText = driver.findElement(By.cssSelector("[data-test='error']")).getText();
		assert errorText.contains("Username and password do not match") : "Expected invalid credentials error";
	}

	@Then("The user should be redirected to the inventory page with potential UI issues")
	@Then("The user should be redirected to the inventory page with delayed loading")
	@Then("The user should be redirected to the inventory page with error elements")
	@Then("The user should be redirected to the inventory page with visual inconsistencies")
	public void user_redirected_with_issues() {
		boolean isInventoryPage = driver.getCurrentUrl().contains("inventory.html");
		assert isInventoryPage : "User is not on inventory page";
	}

}