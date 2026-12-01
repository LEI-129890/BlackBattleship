package iscteiul.ista.blackbattleship.selenide129880.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

/**
 * Page Object para aceder à criação de torneios privados.
 */
public class UserStory10Page {

    private final SelenideElement tournamentButton =
            $(".position-relative > .front");

    private final SelenideElement tournamentForm =
            $("form");

    public void createTournament() {
        tournamentButton.shouldBe(visible, enabled).click();
    }

    public void verifyTournamentForm() {
        tournamentForm.shouldBe(visible);
    }
}