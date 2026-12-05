package Selenium;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
public class Exe1 {
      @Test 
   public void testMethod(){
         ChromeOptions options = new ChromeOptions();
         options.addArguments("--incognito");
         options.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://only-testing-blog.blogspot.com/2014/01/textbox.html");
         driver.navigate().refresh();
         driver.manage().window().minimize();
         driver.manage().window().maximize();
         List<WebElement> total = driver.findElements(By.tagName("a"));
         System.out.println(total.size()+"||||||||SIZESIZESIZESIZESIZESIZESIZE");
            for(WebElement t : total){
                  System.out.println(t.getText());
            }

            WebElement e1 = driver.findElement(By.id("text1"));
            e1.sendKeys("CCCCCCC");
            WebElement e2 = driver.findElement(By.id("check1"));
            if(e2.isSelected()){
                  e2.click();  
            }
            WebElement e3 = driver.findElement(By.id("radio1"));
            e3.click();

            WebElement drop = driver.findElement(By.id("Carlist"));
            Select select = new Select(drop);
            select.selectByVisibleText("Toyota");
                    
            
   }
}
