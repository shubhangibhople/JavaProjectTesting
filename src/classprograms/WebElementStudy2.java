package classprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementStudy2 {

    public static void main(String[]args) throws InterruptedException{

        WebDriver driver= new ChromeDriver();
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        WebElement yesButton= driver.findElement(By.cssSelector("input[name='gender']"));

        boolean buttonStatus =yesButton.isEnabled();
        System.out.println("yes button status is" +buttonStatus);

        if(buttonStatus){
            yesButton.click();
            System.out.println("yes button is clicked");
        }else {
            System.out.println("unable to click becoz is disable");
        }
        System.out.println("----------------------------------------");
        driver.quit();
    }
}
