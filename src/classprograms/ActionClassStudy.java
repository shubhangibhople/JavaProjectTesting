package classprograms;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClassStudy {

    public static void main(String[]args) throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        WebElement seleniumButton=driver.findElement(By.xpath("//a[@class='dropdown-toggle']"));
       // seleniumButton.click();//clicking by webelement method
        Actions action=new Actions(driver);
        //moveToElement();-->point mouse at desired element

      //  action.moveToElement(seleniumButton).perform();
       // action.click().perform();
        action.moveToElement(seleniumButton).click().build().perform();
    //How to double click
        Thread.sleep(3000);
        action.click(seleniumButton).perform();

        WebElement doubleclick=driver.findElement(By.xpath("//button[contains(text(),'Double-Click Me To See Alert')]"));
        action.moveToElement(doubleclick).doubleClick().build().perform();
        Alert alt=driver.switchTo().alert();
        alt.accept();

        WebElement rightclick=driver.findElement(By.xpath("//span[contains(text(),'right click me')]"));
        action.contextClick(rightclick).perform();


    }
}
