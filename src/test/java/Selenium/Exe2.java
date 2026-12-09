package Selenium;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class Exe2 {    
    @Test 
    public void testMethod(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://only-testing-blog.blogspot.com/2014/01/textbox.html");
        driver.manage().window().maximize();
        driver.navigate().refresh();
        driver.manage().window().minimize();
        driver.manage().window().fullscreen();
        driver.findElement(By.xpath("//input[@value='Show Me Alert']")).click();
        Alert alert = driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.accept();
    }
}
