package com.WelcomeToTheInternet.tests;

import com.WelcomeToTheInternet.core.BaseTest;
import com.WelcomeToTheInternet.pages.NestedFramesPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NestedFramesTest extends BaseTest {

    @Test
    public void testLeftFrame() {
        NestedFramesPage page = new NestedFramesPage(driver);
        page.open();
        Assertions.assertEquals("LEFT", page.getLeftText());
    }

    @Test
    public void testMiddleFrame() {
        NestedFramesPage page = new NestedFramesPage(driver);
        page.open();
        Assertions.assertEquals("MIDDLE", page.getMiddleText());
    }
}