package com.WelcomeToTheInternet.tests;

import com.WelcomeToTheInternet.core.BaseTest;
import com.WelcomeToTheInternet.pages.AlertsPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AlertsTest extends BaseTest {

    @Test
    public void testJSAlert() {
        AlertsPage page = new AlertsPage(driver);
        page.open();

        page.clickJSAlert();
        var alert = driver.switchTo().alert();
        alert.accept();

        Assertions.assertEquals("You successfully clicked an alert", page.getResultText());
    }

    @Test
    public void testJSConfirmCancel() {
        AlertsPage page = new AlertsPage(driver);
        page.open();

        page.clickJSConfirm();
        driver.switchTo().alert().dismiss();

        Assertions.assertEquals("You clicked: Cancel", page.getResultText());
    }
}
