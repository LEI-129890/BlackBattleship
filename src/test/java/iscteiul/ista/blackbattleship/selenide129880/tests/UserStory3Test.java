package iscteiul.ista.blackbattleship.selenide129880.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.selenide129880.pages.UserStory3Page;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;

/**
 * Teste de aceitação da User Story 3 com Selenide.
 */
public class UserStory3Test {

    private UserStory3Page page;

    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;

        page = page(UserStory3Page.class);
        page.openPage();
        page.rejectCookies();
    }

    @Test
    public void playAgainstRobot() {
        sleep(1500);

        page.playVsRobot();
        sleep(1500);

        page.registerNickname("129880");
        sleep(2000);

        page.verifyBoard();
        page.verifyIntersection();
        sleep(2000);
    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}