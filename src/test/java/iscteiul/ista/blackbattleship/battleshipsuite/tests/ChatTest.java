package iscteiul.ista.blackbattleship.battleshipsuite.tests;

import iscteiul.ista.blackbattleship.battleshipsuite.pages.GamePage;
import iscteiul.ista.blackbattleship.battleshipsuite.pages.HomePage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de aceitação da user story US6 (Selenide):
 * "Como jogador, quero enviar mensagens no chat durante o jogo, para comunicar com o adversário."
 *
 * @author Rafael Balão (129890)
 */
@Epic("Battleship papergames.io")
@Feature("Chat")
@DisplayName("US6 – Enviar mensagens no chat do jogo (Selenide)")
public class ChatTest extends BaseSelenideTest {

    /** A mensagem enviada aparece no chat como mensagem do próprio jogador. */
    @Test
    @Story("US6 – Enviar mensagens no chat do jogo")
    @Description("A mensagem enviada aparece no chat como mensagem do jogador.")
    @DisplayName("A mensagem enviada aparece no chat como mensagem minha")
    public void sendChatMessage() {
        HomePage.openPage().playVsRobot().enterNicknameIfAsked(NICKNAME);
        GamePage game = page(GamePage.class).waitForBoards();

        game.sendMessage("Boa sorte!");
        game.shouldShowMyMessage("Boa sorte!");
    }
}
