package classprograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxCheck {

    public static void main(String[]args){

        WebDriver driver=new FirefoxDriver();
        driver.get("https://vctcpune.com/");
    }
}
