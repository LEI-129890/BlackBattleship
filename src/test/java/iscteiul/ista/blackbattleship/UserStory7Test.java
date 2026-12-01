package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US7 - Desistir de uma partida.
 */
public class UserStory7Test {

    private WebDriver driver;
    private UserStory7 page;

    /**
     * Prepara o navegador e inicia uma partida.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        UserStory3 game = new UserStory3(driver);

        game.openPage();
        game.rejectCookies();
        game.playVsRobot();
        game.registerNickname("129880");

        page = new UserStory7(driver);
    }

    /**
     * Verifica se o jogador consegue desistir
     * e regressar à página principal do jogo.
     */
    @Test
    public void resignGame() {
        page.resign();

        assertTrue(page.isConfirmationVisible(),
                "A janela de confirmação não apareceu.");

        page.confirmResignation();

        assertTrue(page.isBackToMainPage(),
                "O jogador não regressou à página do jogo.");
    }

    /**
     * Fecha o navegador após o teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}