package iscteiul.ista.blackbattleship.battleshipsuite.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Página-objeto da página principal do jogo Battleship do papergames.io
 * (Page Object Model + Page Factory com Selenide).
 *
 * @author Rafael Balão (129890)
 */
public class HomePage {

    /** Endereço da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Do not consent" da janela de consentimento de dados pessoais. */
    @FindBy(css = "button.fc-cta-do-not-consent")
    private SelenideElement doNotConsentButton;

    /** Botão "Play vs robot". */
    @FindBy(xpath = "//button[normalize-space()='Play vs robot']")
    private SelenideElement playVsRobotButton;

    /** Botão "Play with a friend". */
    @FindBy(xpath = "//button[normalize-space()='Play with a friend']")
    private SelenideElement playWithFriendButton;

    /**
     * Abre a página principal do jogo e recusa o consentimento de dados pessoais, se aparecer.
     *
     * @return a página principal
     */
    @Step("Abrir a página do jogo Battleship")
    public static HomePage openPage() {
        open(URL);
        HomePage home = page(HomePage.class);
        home.declineConsentIfShown();
        return home;
    }

    /**
     * Carrega em "Do not consent" se a janela de consentimento aparecer nos primeiros segundos.
     */
    @Step("Recusar o consentimento de dados pessoais, se for pedido")
    public void declineConsentIfShown() {
        for (int i = 0; i < 16; i++) {
            if (doNotConsentButton.exists() && doNotConsentButton.isDisplayed()) {
                doNotConsentButton.click();
                sleep(500);
                return;
            }
            sleep(500);
        }
    }

    /**
     * Carrega em "Play vs robot".
     *
     * @return a janela "Who are you?" (que só aparece se o jogo ainda não souber o nickname)
     */
    @Step("Carregar em Play vs robot")
    public NicknameDialog playVsRobot() {
        playVsRobotButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return page(NicknameDialog.class);
    }

    /**
     * Carrega em "Play with a friend".
     *
     * @return a janela "Who are you?" (que só aparece se o jogo ainda não souber o nickname)
     */
    @Step("Carregar em Play with a friend")
    public NicknameDialog playWithFriend() {
        playWithFriendButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return page(NicknameDialog.class);
    }
}
