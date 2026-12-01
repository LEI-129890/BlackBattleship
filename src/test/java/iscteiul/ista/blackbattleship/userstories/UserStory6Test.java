package iscteiul.ista.blackbattleship.userstories;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da user story US6 (UserStoryTest6):
 * "Como jogador, quero enviar mensagens no chat durante o jogo, para comunicar com o adversário."
 *
 * @author Rafael Balão (129890)
 */
@DisplayName("US6 – Enviar mensagens no chat do jogo")
public class UserStory6Test extends BaseUserStoryTest {

    /** A mensagem enviada aparece no chat como mensagem do próprio jogador. */
    @Test
    @DisplayName("A mensagem enviada aparece no chat como mensagem minha")
    public void sendChatMessage() {
        UserStory6 page = new UserStory6(driver);
        page.startGameVsRobot(NICKNAME);

        page.sendMessage("Boa sorte!");

        assertTrue(page.isMyMessageShown("Boa sorte!"), "A mensagem \"Boa sorte!\" devia aparecer no chat");
    }
}
