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
 * Teste de aceitação da user story US5 (Selenide):
 * "Como jogador, quero usar o míssil grande, para atingir uma cruz de 5 casas de uma só vez."
 *
 * @author Rafael Balão (129890)
 */
@Epic("Battleship papergames.io")
@Feature("Jogar contra o robot")
@DisplayName("US5 – Usar o míssil grande (Selenide)")
public class BigMissileTest extends BaseSelenideTest {

    /** Começa com 2 mísseis grandes; depois de usar um, fica com 1 e a cruz de 5 casas fica marcada. */
    @Test
    @Story("US5 – Usar o míssil grande")
    @Description("O jogador começa com 2 mísseis grandes; ao usar um, o contador desce para 1 e as 5 casas da cruz ficam marcadas.")
    @DisplayName("O míssil grande atinge uma cruz de 5 casas e o contador desce de 2 para 1")
    public void useBigMissile() {
        HomePage.openPage().playVsRobot().enterNicknameIfAsked(NICKNAME);
        GamePage game = page(GamePage.class).waitForBoards();

        assertEquals(2, game.bigMissileCount(), "O jogador devia começar com 2 mísseis grandes");
        assertTrue(game.fireBigMissileAt(5, 5), "O míssil grande devia ter sido disparado");
        assertEquals(1, game.bigMissileCount(), "Devia restar 1 míssil grande");
        assertTrue(game.isCrossShot(5, 5), "As 5 casas da cruz centrada em (5,5) deviam estar marcadas");
    }
}
