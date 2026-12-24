package saucedemo.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class LoginTest {
    @Test
    public void validLoginShouldShowProductsPage() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement pageTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));

        assertThat(pageTitle.getText()).isEqualTo("Products");
        assertThat(driver.getCurrentUrl()).endsWith("/inventory.html");

        driver.quit();
    }

    @Test
    public void lockedOutUserShouldSeeErrorMessage() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");

        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorMsg = wait
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='error']")));

        assertThat(errorMsg.getText()).contains("locked out");

        driver.quit();
    }

    @Test
    public void emptyInputUserShouldSeeErrorMessage() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com");

        driver.findElement(By.id("login-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement errorMsg = wait
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='error']")));

        assertThat(errorMsg.getText()).contains("Username is required");

        driver.quit();
    }

}
