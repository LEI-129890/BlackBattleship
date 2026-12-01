package iscteiul.ista.blackbattleship.selenide129880.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

/**
 * Page Object para desistir ou abortar uma partida.
 */
public class UserStory7Page {

    private final SelenideElement resignButton =
            $x("//button[contains(.,'Resign') or contains(.,'Abort')]");

    private final SelenideElement confirmationDialog =
            $("app-confirm-leave-dialog");

    private final SelenideElement confirmButton =
            $("app-confirm-leave-dialog .btn-danger");

    private final SelenideElement robotButton =
            $(".w-100:nth-child(2) > .btn .flex-grow-1");

    public void resign() {
        resignButton.shouldBe(visible, enabled).click();
    }

    public void verifyConfirmation() {
        confirmationDialog.shouldBe(visible);
    }

    public void confirmResignation() {
        confirmButton.shouldBe(visible, enabled).click();
    }

    public void verifyBackToMainPage() {
        robotButton.shouldBe(visible);
    }
}