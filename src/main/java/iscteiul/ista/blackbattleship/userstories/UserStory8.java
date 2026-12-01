package iscteiul.ista.blackbattleship.userstories;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class da user story US8:
 * "Como jogador, quero convidar um amigo através de um link, para jogarmos os dois."
 * <p>
 * Passos do cenário (TestSuite_129890.side, UserStoryTest8): abrir a página do jogo,
 * carregar em "Play with a friend", escolher o nickname e ver o link e o código QR da sala.
 *
 * @author Rafael Balão (129890)
 */
public class UserStory8 extends BattleshipPage {

    /** Título "Share this link with a friend". */
    private static final By SHARE_TITLE = By.xpath("//div[contains(normalize-space(),'Share this link with a friend') and contains(@class,'display-6')]");
    /** Link da sala a partilhar com o amigo. */
    private static final By SHARE_LINK = By.cssSelector(".copy-text span");
    /** Código QR com o link da sala. */
    private static final By QR_CODE = By.cssSelector("qrcode canvas, .qrcode canvas");
    /** Botão "Leave room". */
    private static final By LEAVE_ROOM = By.xpath("//button[normalize-space()='Leave room']");

    /**
     * Cria o Page Object.
     *
     * @param driver o driver do Selenium
     */
    public UserStory8(WebDriver driver) {
        super(driver);
    }

    /**
     * Abre o jogo, carrega em "Play with a friend" e escolhe o nickname, se for pedido.
     *
     * @param nickname o nickname a usar no jogo
     */
    public void inviteFriend(String nickname) {
        open();
        clickPlayWithFriend();
        enterNicknameIfAsked(nickname);
        pause(1000);
    }

    /**
     * Indica se o título "Share this link with a friend" está visível.
     *
     * @return {@code true} se o título estiver visível
     */
    public boolean isShareTitleShown() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(SHARE_TITLE)).isDisplayed();
    }

    /**
     * Devolve o link da sala a partilhar com o amigo.
     *
     * @return o link da sala
     */
    public String getShareLink() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(SHARE_LINK)).getText().trim();
    }

    /**
     * Indica se o código QR da sala está visível.
     *
     * @return {@code true} se o código QR estiver visível
     */
    public boolean isQrCodeShown() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(QR_CODE)).isDisplayed();
    }

    /** Sai da sala com "Leave room". */
    public void leaveRoom() {
        click(LEAVE_ROOM);
        pause(1000);
    }

    /**
     * Devolve o endereço da página atual.
     *
     * @return o URL atual do browser
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
