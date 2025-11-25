/*
Write a selenium script for following scenario on http://only-testing
blog.blogspot.com/2013/09/test.html 
a. Check whether firstname and lastname textboxes are enabled or not. Enter data only if 
they are enabled. 
b. Delete the data entered in first name textbox and enter another name. 
c. Select “I have a bike” and “I have a car” checkboxes 
d. Select gender  
e. Is car drop down list multi-select. Display message accordingly. And select “Opel” Car 
Model. 
f. Is countries list multi select. Display message accordingly. Select two or three countries 
and display all selected options. 
*/
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Question_1 {

    public static void main(String[] args) throws InterruptedException {
   
        System.setProperty("webdriver.gecko.driver","E:\\Sem_3\\STQA\\Selenium_setup\\geckodriver.exe");
        WebDriver driver = new FirefoxDriver();

        driver.get("http://only-testing-blog.blogspot.com/2013/09/test.html");
        Thread.sleep(2000);

        // Locate elements using id, name or CSS selectors (no XPath)

        // firstName textbox - by id
        WebElement firstName = driver.findElement(By.id("fname"));

        // lastName textbox - by CSS selector using placeholder attribute
        WebElement lastName = driver.findElement(By.name("lname"));

        // checkboxes by CSS selector
        WebElement bikeCB = driver.findElement(By.cssSelector("input[value='Bike']"));
        WebElement carCB = driver.findElement(By.cssSelector("input[value='Car']"));

        // radio buttons by CSS selector
        WebElement maleRB = driver.findElement(By.cssSelector("input[value='male']"));
        WebElement femaleRB = driver.findElement(By.cssSelector("input[value='female']"));

        // a. Check if firstName and lastName textboxes are enabled and enter data if enabled
        if (firstName.isEnabled()) {
            System.out.println("First name textbox is enabled.");
            firstName.sendKeys("abc");
        } else {
            System.out.println("First name textbox is NOT enabled.");
        }

        if (lastName.isEnabled()) {
            System.out.println("Last name textbox is enabled.");
            lastName.sendKeys("abc");
        } else {
            System.out.println("Last name textbox is NOT enabled.");
        }

        Thread.sleep(1000);

        // b. Clear first name and enter another name
        firstName.clear();
        firstName.sendKeys("abcde");

        Thread.sleep(2000);

        // c. Select checkboxes
        bikeCB.click();
        carCB.click();

        if (bikeCB.isSelected()) {
            System.out.println("'I have a bike' checkbox is selected.");
        } else {
            System.out.println("'I have a bike' checkbox is NOT selected.");
        }

        if (carCB.isSelected()) {
            System.out.println("'I have a car' checkbox is selected.");
        } else {
            System.out.println("'I have a car' checkbox is NOT selected.");
        }

        Thread.sleep(1000);

        // d. Select gender radio button 
        if (!maleRB.isSelected()) {
            maleRB.click();
            System.out.println("Male radio button is selected.");
        } else {
            System.out.println("Male radio button was already selected.");
        }

        Thread.sleep(2000);

        // e. Handle car dropdown list
        Select carDropdown=new Select(driver.findElement(By.tagName("select")));
        

        if (carDropdown.isMultiple()) {
            System.out.println("Car dropdown is multi-select.");
        } else {
            System.out.println("Car dropdown is NOT multi-select.");
        }

        carDropdown.selectByVisibleText("Opel");

        Thread.sleep(1000);

        // Handle countries multi-select list
        WebElement countryDropdownElement = driver.findElement(By.name("FromLB"));
        Select countryDropdown = new Select(countryDropdownElement);

        if (countryDropdown.isMultiple()) {
            System.out.println("Countries dropdown is multi-select.");

            countryDropdown.selectByVisibleText("USA");
            countryDropdown.selectByVisibleText("India");
            countryDropdown.selectByVisibleText("Russia");

            List<WebElement> selectedCountries = countryDropdown.getAllSelectedOptions();
            System.out.print("Selected countries: ");
            for (WebElement country : selectedCountries) {
                System.out.print(country.getText() + " ");
            }
            System.out.println();
            Thread.sleep(2000);
            countryDropdown.deselectByVisibleText("India");
            System.out.println("Deselected: India");

            Thread.sleep(2000);

            countryDropdown.deselectAll();
            System.out.println("Deselected all countries.");

        } else {
            System.out.println("Countries dropdown is NOT multi-select.");
        }

        Thread.sleep(2000);

        driver.quit();
    }
}

