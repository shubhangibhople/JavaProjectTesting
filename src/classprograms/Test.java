package classprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test {


    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/frames");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.switchTo().frame("frame1");
        WebElement frame1Element = driver.findElement(By.xpath("(//h1[text()='This is a sample page'])[1]"));
        System.out.println("Frame 1 text " + frame1Element.getText());
        driver.switchTo().defaultContent();
        String mainPageText = driver.findElement(By.xpath("//h1[text()='Frames']")).getText();
        System.out.println("text on main page is " + mainPageText);


    }
}
