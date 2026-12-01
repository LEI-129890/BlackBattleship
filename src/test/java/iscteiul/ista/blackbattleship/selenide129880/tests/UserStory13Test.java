package iscteiul.ista.blackbattleship.selenide129880.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.selenide129880.pages.UserStory3Page;
import iscteiul.ista.blackbattleship.selenide129880.pages.UserStory13Page;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;

/**
 * Teste de aceitação da User Story 13 com Selenide.
 */
public class UserStory13Test {

    private UserStory13Page page;

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;

        UserStory3Page mainPage = page(UserStory3Page.class);

        mainPage.openPage();
        mainPage.rejectCookies();

        page = page(UserStory13Page.class);
    }

    @Test
    public void consultRulesAndWeapons() {
        sleep(1500);

        page.verifyShipRules();
        sleep(2000);

        page.verifyMissileRules();
        sleep(2000);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}