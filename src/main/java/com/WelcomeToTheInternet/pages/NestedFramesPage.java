package com.WelcomeToTheInternet.pages;

import com.WelcomeToTheInternet.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NestedFramesPage extends BasePage {

    public NestedFramesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://the-internet.herokuapp.com/nested_frames");
    }

    public String getLeftText() {
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-left");

        String text = driver.findElement(By.tagName("body")).getText();
        driver.switchTo().defaultContent();
        return text;
    }

    public String getMiddleText() {
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-middle");

        String text = driver.findElement(By.id("content")).getText();
        driver.switchTo().defaultContent();
        return text;
    }

    public String getRightText() {
        driver.switchTo().frame("frame-top");
        driver.switchTo().frame("frame-right");

        String text = driver.findElement(By.tagName("body")).getText();
        driver.switchTo().defaultContent();
        return text;
    }

    public String getBottomText() {
        driver.switchTo().frame("frame-bottom");

        String text = driver.findElement(By.tagName("body")).getText();
        driver.switchTo().defaultContent();
        return text;
    }
}