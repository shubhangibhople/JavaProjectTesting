package classprograms;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopUpStudy {
    public static void main(String[]args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.get("https://demoqa.com/alerts");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.findElement(By.id("confirmButton")).click();
        System.out.println("buttonclick");
        Thread.sleep(2000);
        Alert alt=driver.switchTo().alert();
        System.out.println(alt.getText());
         alt.accept();
        //alt.dismiss();
       // System.out.println("alert get dismiss");
        String myText = driver.findElement(By.xpath("//h1[text()='Alerts']")).getText();
        System.out.println("text present is " + myText);
    }
}
