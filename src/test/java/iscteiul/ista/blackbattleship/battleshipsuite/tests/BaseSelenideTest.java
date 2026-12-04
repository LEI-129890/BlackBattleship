package iscteiul.ista.blackbattleship.battleshipsuite.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

/**
 * Configuração comum aos testes da test suite Battleship (Selenide + Allure):
 * Chrome com uma janela grande, tempos de espera adequados a um jogo online e
 * registo dos passos do Selenide (com capturas de ecrã) no relatório Allure.
 * Cada teste fecha o browser no fim, para o seguinte começar do zero.
 *
 * @author Rafael Balão (129890)
 */
public abstract class BaseSelenideTest {

    /** Nickname usado pelo Rafael (129890) nos jogos. */
    protected static final String NICKNAME = "Rafael129890";

    /** Configura o Selenide e liga o registo de passos ao Allure. */
    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        Configuration.pageLoadTimeout = 60000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }
}
