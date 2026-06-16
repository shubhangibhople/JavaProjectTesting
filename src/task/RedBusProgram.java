package task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBusProgram {

    public static void main(String[]args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();
        driver.get("https://www.redbus.in/?gad_source=1&gad_campaignid=22513880550&gclid=CjwKCAjwrNrQBhBjEiwAoR4VO_HekpKbjN_eYKFeEtY71iHV-h6UXHulQSWeCwkNwQOfglrUhO1t_xoCr6YQAvD_BwE");
        driver.manage().window().maximize();
        Thread.sleep(300);

        driver.findElement(By.xpath("(//input[@class='inputField___594add'])[1]")).sendKeys("Pun");


    }
}
