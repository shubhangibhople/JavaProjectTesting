package classprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HiddenPopUp {

    public static void main (String[]args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.get("https://www.justdial.com/");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        driver.findElement(By.xpath("//a[text()='Maybe Later']")).click();
        System.out.println("hidden popup closed");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//input[@id='main-auto']")).sendKeys("Dentists");
        driver.findElement(By.xpath("//div[@id='srchbtn']"));
        Thread.sleep(3000);
        driver.quit();
    }
}
