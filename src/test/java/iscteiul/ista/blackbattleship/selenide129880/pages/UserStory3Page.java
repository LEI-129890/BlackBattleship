package iscteiul.ista.blackbattleship.selenide129880.pages;

import com.codeborne.selenide.SelenideElement;
import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

/**
 * Page Object para iniciar uma partida contra um robot.
 */
public class UserStory3Page {

    private final SelenideElement cookies =
            $(".fc-cta-do-not-consent > .fc-button-label");

    private final SelenideElement robotButton =
            $(".w-100:nth-child(2) > .btn .flex-grow-1");

    private final SelenideElement nicknameInput =
            $(".input-xl");

    private final SelenideElement continueButton =
            $x("//button[contains(.,'Continue')]");

    private final SelenideElement board =
            $(".cell-6-4");

    private final SelenideElement intersection =
            $(".intersection");

    public void openPage() {
        open("https://papergames.io/en/battleship");
    }

    public void rejectCookies() {
        if (cookies.is(visible, Duration.ofSeconds(5))) {
            cookies.click();
        }
    }

    public void playVsRobot() {
        robotButton.shouldBe(visible, enabled).click();
    }

    public void registerNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
        continueButton.shouldBe(visible, enabled).click();
    }

    public void verifyBoard() {
        board.shouldBe(visible);
    }

    public void verifyIntersection() {
        intersection.shouldBe(visible);
    }
}