package ElsalvadorQA;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // keep this small
        driver.manage().window().maximize();
        driver.get("https://bimbo-sv-qa.ivycpg.com/web/DMS");

        // Login Page
        driver.findElement(By.id("UserName")).sendKeys("L1_user");
        driver.findElement(By.id("Password")).sendKeys("1");
        driver.findElement(By.id("Login")).click();
        System.out.println("Login Successfully");

        // Create explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            // Wait until the URL changes or dashboard element appears
            wait.until(ExpectedConditions.urlContains("Welcome"));

            // Wait for Master menu to be visible and clickable
            WebElement masterMenu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Masters']"))
            );

            // Scroll into view & click
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", masterMenu);
            wait.until(ExpectedConditions.elementToBeClickable(masterMenu)).click();
            System.out.println("Clicked on Masters menu successfully.");

            // Wait for Reason submenu and click
            WebElement reasonMenu = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@title='Reason']"))
            );
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", reasonMenu);
            wait.until(ExpectedConditions.elementToBeClickable(reasonMenu)).click();
            System.out.println("Clicked on Reason menu successfully.");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Exception: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }
}
