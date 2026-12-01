package iscteiul.ista.blackbattleship.userstories;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object Class da user story US6:
 * "Como jogador, quero enviar mensagens no chat durante o jogo, para comunicar com o adversário."
 * <p>
 * Passos do cenário (TestSuite_129890.side, UserStoryTest6): iniciar um jogo contra o
 * robot, escrever uma mensagem na caixa "Write a message..." e carregar em Enter.
 *
 * @author Rafael Balão (129890)
 */
public class UserStory6 extends BattleshipPage {

    /** Caixa de texto do chat ("Write a message..."). */
    private static final By MESSAGE_BOX = By.cssSelector("textarea[formcontrolname='message']");
    /** Mensagens enviadas pelo próprio jogador. */
    private static final By MY_MESSAGES = By.cssSelector(".message-bubble.is-current-player");

    /**
     * Cria o Page Object.
     *
     * @param driver o driver do Selenium
     */
    public UserStory6(WebDriver driver) {
        super(driver);
    }

    /**
     * Escreve uma mensagem no chat e envia-a com Enter.
     *
     * @param message o texto da mensagem
     */
    public void sendMessage(String message) {
        WebElement box = wait.until(ExpectedConditions.presenceOfElementLocated(MESSAGE_BOX));
        // Um anúncio pode ficar por cima da caixa do chat: em vez de clicar, dá-se o foco por JavaScript.
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'}); arguments[0].focus();", box);
        pause(500);
        box.sendKeys(message);
        pause(500);
        box.sendKeys(Keys.ENTER);
    }

    /**
     * Indica se o chat mostra uma mensagem do jogador com o texto indicado.
     *
     * @param message o texto da mensagem
     * @return {@code true} se a mensagem aparecer como mensagem do jogador
     */
    public boolean isMyMessageShown(String message) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(MY_MESSAGES, message));
        return driver.findElements(MY_MESSAGES).stream().anyMatch(m -> m.getText().contains(message));
    }
}
