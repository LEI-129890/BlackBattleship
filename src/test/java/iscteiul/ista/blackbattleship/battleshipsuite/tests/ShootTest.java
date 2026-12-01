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
 * Teste de aceitação da user story US4 (Selenide):
 * "Como jogador, quero disparar sobre uma casa do tabuleiro do adversário, para saber se acertei num navio."
 *
 * @author Rafael Balão (129890)
 */
@Epic("Battleship papergames.io")
@Feature("Jogar contra o robot")
@DisplayName("US4 – Disparar sobre o tabuleiro do adversário (Selenide)")
public class ShootTest extends BaseSelenideTest {

    /** Antes do disparo a casa não tem resultado; depois mostra fogo ou água. */
    @Test
    @Story("US4 – Disparar sobre o tabuleiro do adversário")
    @Description("Depois do disparo, a casa do tabuleiro do adversário mostra fogo (acerto) ou água (falhanço).")
    @DisplayName("Um disparo numa casa do adversário mostra acerto ou falhanço")
    public void shootOpponentCell() {
        HomePage.openPage().playVsRobot().enterNicknameIfAsked(NICKNAME);
        GamePage game = page(GamePage.class).waitForBoards();

        assertFalse(game.isShot(4, 4), "A casa (4,4) ainda não devia ter sido atingida");
        assertTrue(game.shootAt(4, 4), "O disparo na casa (4,4) devia ter sido registado");
        assertTrue(game.isShot(4, 4), "A casa (4,4) devia mostrar fogo ou água");
    }
}
