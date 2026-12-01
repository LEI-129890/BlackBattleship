package iscteiul.ista.blackbattleship.battleshipsuite.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Página-objeto da janela "Who are you?", onde o visitante escolhe o nickname.
 *
 * @author Rafael Balão (129890)
 */
public class NicknameDialog {

    /** Campo "Nickname". */
    @FindBy(css = "input[formcontrolname='username']")
    private SelenideElement nicknameInput;

    /** Botão "Continue". */
    @FindBy(xpath = "//button[@type='submit' and normalize-space()='Continue']")
    private SelenideElement continueButton;

    /**
     * Indica se a janela está a pedir um nickname.
     *
     * @return {@code true} se o campo do nickname aparecer nos próximos segundos
     */
    public boolean isShown() {
        for (int i = 0; i < 12; i++) {
            if (nicknameInput.exists() && nicknameInput.isDisplayed())
                return true;
            sleep(500);
        }
        return false;
    }

    /**
     * Escreve o nickname e carrega em "Continue".
     *
     * @param nickname o nickname a usar no jogo
     */
    @Step("Escolher o nickname {nickname}")
    public void enterNickname(String nickname) {
        nicknameInput.shouldBe(visible, Duration.ofSeconds(15)).setValue(nickname);
        sleep(500);
        continueButton.shouldBe(visible).click();
    }

    /**
     * Escreve o nickname apenas se a janela aparecer.
     *
     * @param nickname o nickname a usar no jogo
     */
    public void enterNicknameIfAsked(String nickname) {
        if (isShown())
            enterNickname(nickname);
    }
}
