package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste de aceitação da US13 - Consultar as regras e armas.
 */
public class UserStory13Test {

    private WebDriver driver;
    private UserStory13 page;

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

        page = new UserStory13(driver);
    }

    /**
     * Verifica a apresentação das regras dos navios
     * e dos quatro tipos de mísseis.
     */
    @Test
    public void consultRulesAndWeapons() {

        String ships = page.getShipRules();
        String missiles = page.getMissileRules();

        assertTrue(!ships.isBlank(),
                "As regras dos navios não estão disponíveis.");

        assertTrue(missiles.contains("Simple missile:"),
                "Falta a descrição do míssil simples.");

        assertTrue(missiles.contains("Big missile:"),
                "Falta a descrição do míssil grande.");

        assertTrue(missiles.contains("Missile rain:"),
                "Falta a descrição da chuva de mísseis.");

        assertTrue(missiles.contains("Nuclear missile:"),
                "Falta a descrição do míssil nuclear.");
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