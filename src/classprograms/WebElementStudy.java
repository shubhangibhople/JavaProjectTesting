package classprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementStudy {

    public static void main(String[]args) throws InterruptedException{

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        Thread.sleep(3000);
        driver.manage().window().maximize();

        WebElement nameField = driver.findElement(By.id("name"));
        nameField.sendKeys("shubhangi");
        driver.findElement(By.cssSelector("input#email")).sendKeys("shubhangi@123");

        String ExpectedText="Student Registration Form";
        WebElement myElement=driver.findElement((By.xpath("//h1[contains(text(),'Registration')]")));
        String actuaText=myElement.getText();
        System.out.println("actual text is"+actuaText);
        if(ExpectedText.equals(actuaText))
        {
            System.out.println("text matching TC passed");

        }else{
            System.out.println("text not match Tc failed");
        }
        Thread.sleep(3000);
        driver.quit();

    }
}
