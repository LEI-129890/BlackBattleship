package iscteiul.ista.blackbattleship.userstories;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da user story US4 (UserStoryTest4):
 * "Como jogador, quero disparar sobre uma casa do tabuleiro do adversário,
 * para saber se acertei num navio."
 *
 * @author Rafael Balão (129890)
 */
@DisplayName("US4 – Disparar sobre o tabuleiro do adversário")
public class UserStory4Test extends BaseUserStoryTest {

    /**
     * Antes do disparo a casa não tem resultado; depois do disparo mostra fogo ou água.
     */
    @Test
    @DisplayName("Um disparo numa casa do adversário mostra acerto ou falhanço")
    public void shootOpponentCell() {
        UserStory4 page = new UserStory4(driver);
        page.startGameVsRobot(NICKNAME);

        assertFalse(page.isShotResultShown(4, 4), "A casa (4,4) ainda não devia ter sido atingida");
        String result = page.shootAndGetResult(4, 4);

        assertNotEquals("none", result, "O disparo devia ter sido registado");
        assertTrue(page.isShotResultShown(4, 4), "A casa (4,4) devia mostrar fogo ou água");
    }
}
