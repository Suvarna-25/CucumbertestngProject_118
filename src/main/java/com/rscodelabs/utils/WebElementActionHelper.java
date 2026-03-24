package com.rscodelabs.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WebElementActionHelper extends WaitUtils
{
    public WebElementActionHelper(WebDriver driver)
    {
        super(driver);
    }
    public void clickWithWait(WebElement element,long waitTime)
    {
        ExplicitlyWait(ExpectedConditions.elementToBeClickable(element),waitTime);
        element.click();
    }
    public void click(WebElement element)
    {
        element.click();
    }
    public void clickWithScroll(WebElement element,String direction){
        ExplicitlyWait(ExpectedConditions.elementToBeClickable(element),30);
        JavascriptExecutor js=(JavascriptExecutor) driver;
        if(direction.equalsIgnoreCase("up")){
            js.executeScript("window.scrollBy(0,600);");
        }
        else if(direction.equalsIgnoreCase("down")){
            js.executeScript("window.scrollBy(0,-600);");
            }
        click(element);
        }
        public void enterInput(WebElement element,String input)
        {
            element.sendKeys(input);
    }
    public String getText(WebElement element)
    {
        return element.getText();
    }
    







}
