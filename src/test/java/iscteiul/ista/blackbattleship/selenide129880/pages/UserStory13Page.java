package iscteiul.ista.blackbattleship.selenide129880.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

/**
 * Page Object para consultar as regras e armas do jogo.
 */
public class UserStory13Page {

    private final SelenideElement shipRules =
            $(".cms-content > p:nth-child(3)");

    private final SelenideElement missileRules =
            $x("//p[contains(.,'Simple missile:') " +
                    "and contains(.,'Nuclear missile:')]");

    public void verifyShipRules() {
        shipRules.shouldBe(visible)
                .scrollIntoView(true)
                .shouldNotBe(empty);
    }

    public void verifyMissileRules() {
        missileRules.shouldBe(visible)
                .scrollIntoView(true)
                .shouldHave(text("Simple missile"))
                .shouldHave(text("Big missile"))
                .shouldHave(text("Missile rain"))
                .shouldHave(text("Nuclear missile"));
    }
}