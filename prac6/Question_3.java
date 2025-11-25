/*
Write a selenium script to Browse to https://in.ebay.com/ website. Enter a product in the 
search box on the homepage (say Apple Watches). From categories dropdown, select category 
of your product (say Electronics). Click the Search button. Print the result of the product
*/
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Question_3 {
    public static void main(String[] args) {
        

        System.setProperty("webdriver.gecko.driver",
                "E:\\Sem_3\\STQA\\Selenium_setup\\geckodriver.exe");

        WebDriver driver = new FirefoxDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.ebay.com/");

        // Wait for search box
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("gh-ac")));
        searchBox.sendKeys("Apple Watches");

        // Select category
        Select sel = new Select(driver.findElement(By.id("gh-cat")));
        sel.selectByVisibleText("Consumer Electronics");

        // Wait for search button and click
        WebElement searchBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("gh-search-btn")));
        searchBtn.click();
        
    }
}

