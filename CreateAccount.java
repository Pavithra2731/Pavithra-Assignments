
package selenium.Week2Day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateAccount {
    public static void main(String[] args) {
        
        ChromeDriver driver = new ChromeDriver();

        driver.get("http://leaftaps.com/opentaps/control/main");

        driver.manage().window().maximize();

        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("Demosalesmanager");

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("crmsfa");

        WebElement login = driver.findElement(By.className("decorativeSubmit"));
        login.click();

        WebElement crmSfa = driver.findElement(By.linkText("CRM/SFA"));
        crmSfa.click();

        WebElement accounts = driver.findElement(By.linkText("Accounts"));
        accounts.click();

        WebElement createAccount = driver.findElement(By.linkText("Create Account"));
        createAccount.click();

        WebElement accountName = driver.findElement(By.id("accountName"));
        accountName.sendKeys("Savings account");

        WebElement description = driver.findElement(By.name("description"));
        description.sendKeys("Selenium Automation Tester");

        WebElement employeescouElement = driver.findElement(By.id("numberEmployees"));
        employeescouElement.sendKeys("100");

        WebElement siteName = driver.findElement(By.id("officeSiteName"));
        siteName.sendKeys("LeafTaps");

        WebElement CreateAccountButton = driver.findElement(By.className("smallSubmit"));
        CreateAccountButton.click();

        driver.close();
        
    }

}
