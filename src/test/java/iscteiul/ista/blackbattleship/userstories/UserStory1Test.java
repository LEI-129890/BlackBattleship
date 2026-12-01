package iscteiul.ista.blackbattleship.userstories;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da user story US1 (UserStoryTest1):
 * "Como visitante, quero escolher um nickname, para poder jogar sem criar conta."
 *
 * @author Rafael Balão (129890)
 */
@DisplayName("US1 – Escolher um nickname para jogar sem conta")
public class UserStory1Test extends BaseUserStoryTest {

    /**
     * Ao escolher "Play vs robot" pela primeira vez, o jogo pede um nickname;
     * depois de "Continue", o jogo começa e o nickname aparece no topo.
     */
    @Test
    @DisplayName("O jogo pede um nickname e mostra-o depois de começar")
    public void chooseNickname() {
        UserStory1 page = new UserStory1(driver);
        page.openAndChooseRobot();

        assertTrue(page.isNicknameRequested(), "A janela \"Who are you?\" devia pedir um nickname");
        page.enterNickname(NICKNAME);
        page.waitForBoards();

        assertTrue(page.getCurrentUrl().contains("/en/r/"), "Devia estar numa sala de jogo (/en/r/...)");
        assertTrue(page.getPlayersText().contains(NICKNAME), "O nickname devia aparecer no topo do jogo");
    }
}
