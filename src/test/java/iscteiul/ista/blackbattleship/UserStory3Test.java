package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US3 - Jogar contra um robot.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 page;

    /**
     * Prepara o navegador antes do teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        page = new UserStory3(driver);
        page.openPage();
    }

    /**
     * Verifica se o jogador consegue iniciar uma
     * partida contra um robot.
     */
    @Test
    public void playVsRobot() {
        page.rejectCookies();
        page.playVsRobot();
        page.registerNickname("129880");

        assertTrue(page.isBoardVisible(),
                "A casa do tabuleiro não está visível.");

        assertTrue(page.isIntersectionVisible(),
                "A interseção do tabuleiro não está visível.");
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