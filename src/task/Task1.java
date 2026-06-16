package task;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Task1 {
    public static void main(String[]aregs) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://velocityecommerceproject-agarb0aagdcvd7fy.canadacentral-01.azurewebsites.net/login");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//button [@id='tab-admin']")).click();
        System.out.println("click on admin tab done");
        // Set up a wait for up to 10 seconds
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

       // Wait until the element is fully visible and clickable
        WebElement userElement = wait.until(ExpectedConditions.elementToBeClickable(By.id("admin-username")));
        userElement.sendKeys("9923478750"); // or element.sendKeys("text");
       // driver.findElement(By.xpath("//input[@nid='admin-username']")).sendKeys("9923478750");

       // WebElement userNameField = driver.findElement(By.name("username"));
        //userNameField.sendKeys("9923478750");

        WebElement passwordElement = wait.until(ExpectedConditions.elementToBeClickable(By.id("admin-password")));
        passwordElement.sendKeys("Velocity@123");

       // WebElement buttonElement = wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-admin-signin")));
      //  buttonElement.click();
        //driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Velocity@123");
        //driver.findElement(By.xpath("btn-admin-signin")).click();
        WebElement element = driver.findElement(By.id("btn-admin-signin"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
        System.out.println("login successfully done.");
        //click on product menu
        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[text()='Products']")).click();
        Thread.sleep(5000);
        WebElement table=driver.findElement(By.xpath("//table[@class='admin-table']"));

        List<WebElement> noOfRows=driver.findElements(By.tagName("tr"));
        System.out.println("row size"+noOfRows.size());

        List<WebElement> noOfColumn=driver.findElements(By.tagName("th"));
        System.out.println("row size"+noOfColumn.size());

        for(WebElement row:noOfRows){
            List<WebElement> cells=row.findElements(By.tagName("td"));
            if(cells.isEmpty()){
                cells=row.findElements(By.tagName("th"));
            }
            for(WebElement cell:cells){
                System.out.print((cell.getText()+"\t"));
            }
            System.out.println();
        }


    }



}
