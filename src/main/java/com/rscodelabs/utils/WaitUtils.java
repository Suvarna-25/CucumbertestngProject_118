package com.rscodelabs.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    WebDriver driver;
    public WaitUtils(WebDriver driver) {
        this.driver = driver;
    }
        //ImplicitLy Wait
        public void implicitLyWait(long seconds)
        {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
        }
       //Explicitly Wait
       public void ExplicitlyWait(ExpectedCondition expectedCondition, long seconds)
       {
           for (int i=1;i<4;i++){
               try{
                   WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(seconds));
                   wait.until(expectedCondition);
                   return;
               }
               catch (WebDriverException wde)
               {
                   wde.printStackTrace();
               }
           }
           throw new RuntimeException("Webdriver exception failed more than 3 times");
       }

    }


