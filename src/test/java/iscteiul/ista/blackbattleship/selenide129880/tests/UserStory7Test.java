package iscteiul.ista.blackbattleship.selenide129880.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.selenide129880.pages.UserStory3Page;
import iscteiul.ista.blackbattleship.selenide129880.pages.UserStory7Page;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;

/**
 * Teste de aceitação da User Story 7 com Selenide.
 */
public class UserStory7Test {

    private UserStory7Page page;

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;

        UserStory3Page mainPage = page(UserStory3Page.class);

        mainPage.openPage();
        mainPage.rejectCookies();
        mainPage.playVsRobot();
        mainPage.registerNickname("129880");

        page = page(UserStory7Page.class);
        sleep(2000);
    }

    @Test
    public void resignFromMatch() {
        page.resign();
        sleep(1500);

        page.verifyConfirmation();
        sleep(1000);

        page.confirmResignation();
        sleep(2000);

        page.verifyBackToMainPage();
        sleep(1500);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}