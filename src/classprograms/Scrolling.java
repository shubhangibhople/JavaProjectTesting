package classprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {
public static void main(String[]args) throws InterruptedException{
    WebDriver driver=new ChromeDriver();
    driver.get("https://www.vctcpune.com/");
    driver.manage().window().maximize();
    Thread.sleep(3000);

    WebElement upcomingbatches=driver.findElement(By.xpath("//div[@class='card batch-card']"));
    Actions actions=new Actions(driver);
    Thread.sleep(3000);
    actions.scrollByAmount(500,700).perform();
    System.out.println("scrooling done");
    Thread.sleep(3000);
    actions.scrollByAmount(900,900).perform();
    actions.scrollByAmount(900,-400).perform();
    System.out.println("scrooling done");
    driver.quit();


}

}
