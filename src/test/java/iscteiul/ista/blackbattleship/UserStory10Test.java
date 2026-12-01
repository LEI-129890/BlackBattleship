package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US10 - Criar um torneio privado.
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 page;

    /**
     * Prepara o navegador antes do teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        UserStory3 mainPage = new UserStory3(driver);
        mainPage.openPage();
        mainPage.rejectCookies();

        page = new UserStory10(driver);
    }

    /**
     * Verifica se é apresentado o formulário
     * de criação de um torneio privado.
     */
    @Test
    public void createPrivateTournament() {
        page.createTournament();

        assertTrue(page.isTournamentFormVisible(),
                "O formulário de criação do torneio não apareceu.");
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