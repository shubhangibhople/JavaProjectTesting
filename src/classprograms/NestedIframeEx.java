package classprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedIframeEx {

    public static void main(String[]args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://demoqa.com/nestedframes");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.switchTo().frame("frame1");
        String parentIframe=driver.findElement(By.xpath("//body[contains(text(),'Parent frame')]")).getText();
        System.out.println("parentTextis"+parentIframe);
        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@srcdoc='<p>Child Iframe</p>']")));
        String childFrameText = driver.findElement(By.xpath("//p[text()='Child Iframe']")).getText();
        System.out.println("childFrameText is "+childFrameText);
        driver.switchTo().parentFrame();//parent frame
        driver.switchTo().parentFrame();//main page
        String mainPageText = driver.findElement(By.xpath("//h1[text()='Nested Frames']")).getText();
        System.out.println("Main page text is "+mainPageText);
    }
}


