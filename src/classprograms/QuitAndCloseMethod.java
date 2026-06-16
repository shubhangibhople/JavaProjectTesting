package classprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class QuitAndCloseMethod {

    public static void main(String[]args) throws InterruptedException{

        WebDriver driver=new ChromeDriver();
        driver.get("https://retail.sbi.bank.in/retail/login.htm");
        Thread.sleep(3000);
       // driver.findElement(By.xpath("//a[text()='Donations']")).click();

        driver.navigate().to("https://google.com");
        driver.close();
        driver.quit();

    }
}
