package task;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class UnorderDropdownList {


    public static void main(String[]args) throws InterruptedException{

        WebDriver driver=new ChromeDriver();
        driver.get("https://www.irctc.co.in/nget/train-search");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        WebElement searchBox=driver.findElement(By.xpath("(//input[@role='searchbox'])[1]"));

        searchBox.sendKeys("PUNE");
        Thread.sleep(3000);

        List<WebElement> list=driver.findElements(By.xpath("//div//ul[@id='pr_id_1_list']/li"));

        System.out.println("search results are " + list.size());

        String Expected="PUNE JN - PUNE (PUNE)";

        for(WebElement el: list)
        {
            System.out.println(el.getText());
            if(el.getText().contains("PUNE JN - PUNE")){
                el.click();
                System.out.println("click done");
            }


        }



    }
}
