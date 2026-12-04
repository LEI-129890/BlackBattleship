package iscteiul.ista.blackbattleship.battleshipsuite.tests;

import iscteiul.ista.blackbattleship.battleshipsuite.pages.GamePage;
import iscteiul.ista.blackbattleship.battleshipsuite.pages.HomePage;
import iscteiul.ista.blackbattleship.battleshipsuite.pages.NicknameDialog;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.WebDriverRunner.url;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de aceitação da user story US1 (Selenide):
 * "Como visitante, quero escolher um nickname, para poder jogar sem criar conta."
 *
 * @author Rafael Balão (129890)
 */
@Epic("Battleship papergames.io")
@Feature("Entrar no jogo")
@DisplayName("US1 – Escolher um nickname (Selenide)")
public class NicknameTest extends BaseSelenideTest {

    /** O jogo pede um nickname em "Play vs robot" e mostra-o depois de começar. */
    @Test
    @Story("US1 – Escolher um nickname para jogar sem conta")
    @Description("Ao escolher \"Play vs robot\" pela primeira vez aparece a janela \"Who are you?\"; depois de \"Continue\" o nickname aparece no jogo.")
    @DisplayName("O jogo pede um nickname e mostra-o depois de começar")
    public void chooseNickname() {
        NicknameDialog dialog = HomePage.openPage().playVsRobot();
        assertTrue(dialog.isShown(), "A janela \"Who are you?\" devia pedir um nickname");
        dialog.enterNickname(NICKNAME);

        GamePage game = page(GamePage.class).waitForBoards();
        assertTrue(url().contains("/en/r/"), "Devia estar numa sala de jogo (/en/r/...)");
        game.shouldShowPlayer(NICKNAME);
    }
}
