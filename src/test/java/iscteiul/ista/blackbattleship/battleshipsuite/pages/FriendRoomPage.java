package iscteiul.ista.blackbattleship.battleshipsuite.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Página-objeto da sala de espera de "Play with a friend", com o link e o código QR a partilhar.
 *
 * @author Rafael Balão (129890)
 */
public class FriendRoomPage {

    /** Título "Share this link with a friend". */
    @FindBy(css = ".display-6")
    private SelenideElement shareTitle;

    /** Link da sala a partilhar com o amigo. */
    @FindBy(css = ".copy-text span")
    private SelenideElement shareLink;

    /** Código QR com o link da sala. */
    @FindBy(css = "qrcode canvas")
    private SelenideElement qrCode;

    /** Botão "Leave room". */
    @FindBy(xpath = "//button[normalize-space()='Leave room']")
    private SelenideElement leaveRoomButton;

    /** Verifica que aparece o título "Share this link with a friend". */
    @Step("Verificar o título Share this link with a friend")
    public void shouldShowShareTitle() {
        shareTitle.shouldHave(text("Share this link with a friend"), Duration.ofSeconds(20));
    }

    /**
     * Devolve o link da sala a partilhar.
     *
     * @return o link da sala
     */
    @Step("Ler o link da sala")
    public String shareLink() {
        return shareLink.shouldBe(visible).getText().trim();
    }

    /** Verifica que o código QR da sala está visível. */
    @Step("Verificar que aparece o código QR")
    public void shouldShowQrCode() {
        qrCode.shouldBe(visible);
    }

    /** Sai da sala com "Leave room". */
    @Step("Sair da sala com Leave room")
    public void leaveRoom() {
        leaveRoomButton.shouldBe(visible).click(ClickOptions.usingJavaScript());
        sleep(1000);
    }
}
