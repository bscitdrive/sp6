/*
Write a selenium script to handle radio and checkboxes on following webpage 
http://demo.guru99.com/test/radio.html. Print the status of radio buttons i.e whether the 
radio button is selected or not.  
*/
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
public class Question_2 {
	public static void main(String[] args) throws InterruptedException {
		
	    System.setProperty("webdriver.gecko.driver", "E:\\Sem_3\\STQA\\Selenium_setup\\geckodriver.exe");
	    WebDriver driver = new FirefoxDriver();

	    driver.get("https://demo.guru99.com/test/radio.html");
	    Thread.sleep(2000);

	    // Locate radio buttons by id
	    WebElement radio1 = driver.findElement(By.id("vfb-7-1"));
	    WebElement radio2 = driver.findElement(By.id("vfb-7-2"));

	    // Print initial status of radio buttons
	    System.out.println("Radio button 1 selected: " + radio1.isSelected());
	    System.out.println("Radio button 2 selected: " + radio2.isSelected());

	    // Click radio buttons and print status
	    radio1.click();
	    System.out.println("After clicking Radio button 1:");
	    System.out.println("Radio button 1 selected: " + radio1.isSelected());
	    System.out.println("Radio button 2 selected: " + radio2.isSelected());

	    radio2.click();
	    System.out.println("After clicking Radio button 2:");
	    System.out.println("Radio button 1 selected: " + radio1.isSelected());
	    System.out.println("Radio button 2 selected: " + radio2.isSelected());
	    
	    /*
	    // Locate checkbox by id
	    WebElement option1 = driver.findElement(By.id("vfb-6-0"));

	    // Print initial checkbox status
	    System.out.println("Checkbox 'Option 1' selected: " + option1.isSelected());

	    // Click checkbox to toggle
	    option1.click();
	    System.out.println("After clicking checkbox 'Option 1': selected = " + option1.isSelected());
	    Thread.sleep(3000);
	    option1.click();
	    System.out.println("After clicking checkbox 'Option 1' again: selected = " + option1.isSelected());
*/
	    driver.quit();
	}

}

