package com.WelcomeToTheInternet.pages;

import com.WelcomeToTheInternet.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertsPage extends BasePage {

    private final By jsAlertBtn = By.xpath("//button[text()='Click for JS Alert']");
    private final By jsConfirmBtn = By.xpath("//button[text()='Click for JS Confirm']");
    private final By jsPromptBtn = By.xpath("//button[text()='Click for JS Prompt']");
    private final By result = By.id("result");

    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
    }

    public void clickJSAlert() {
        click(jsAlertBtn);
    }

    public void clickJSConfirm() {
        click(jsConfirmBtn);
    }

    public void clickJSPrompt() {
        click(jsPromptBtn);
    }

    public String getResultText() {
        return getText(result);
    }
}