package iscteiul.ista.blackbattleship.selenide129880.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.selenide129880.pages.UserStory3Page;
import iscteiul.ista.blackbattleship.selenide129880.pages.UserStory10Page;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;

/**
 * Teste de aceitação da User Story 10 com Selenide.
 */
public class UserStory10Test {

    private UserStory10Page page;

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;

        UserStory3Page mainPage = page(UserStory3Page.class);

        mainPage.openPage();
        mainPage.rejectCookies();

        page = page(UserStory10Page.class);
    }

    @Test
    public void createPrivateTournament() {
        sleep(1500);

        page.createTournament();
        sleep(2000);

        page.verifyTournamentForm();
        sleep(2000);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}