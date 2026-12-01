package iscteiul.ista.blackbattleship.userstories;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da user story US5 (UserStoryTest5):
 * "Como jogador, quero usar o míssil grande, para atingir uma cruz de 5 casas de uma só vez."
 *
 * @author Rafael Balão (129890)
 */
@DisplayName("US5 – Usar o míssil grande")
public class UserStory5Test extends BaseUserStoryTest {

    /**
     * O jogador começa com 2 mísseis grandes; depois de usar um, fica com 1 e
     * as 5 casas da cruz ficam marcadas no tabuleiro do adversário.
     */
    @Test
    @DisplayName("O míssil grande atinge uma cruz de 5 casas e o contador desce de 2 para 1")
    public void useBigMissile() {
        UserStory5 page = new UserStory5(driver);
        page.startGameVsRobot(NICKNAME);

        assertEquals(2, page.getBigMissileCount(), "O jogador devia começar com 2 mísseis grandes");
        page.selectBigMissile();
        assertTrue(page.isBigMissileSelected(), "O míssil grande devia ficar selecionado");

        assertTrue(page.fireBigMissileAt(5, 5), "O míssil grande devia ter sido disparado");
        assertEquals(1, page.getBigMissileCount(), "Devia restar 1 míssil grande");
        assertTrue(page.isCrossShot(5, 5), "As 5 casas da cruz centrada em (5,5) deviam estar marcadas");
    }
}
