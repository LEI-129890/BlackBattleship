package iscteiul.ista.blackbattleship.userstories;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Configuração comum às Page Test Classes: abre um Chrome novo antes de cada
 * teste e fecha-o no fim, para que cada cenário comece sempre do zero
 * (sem cookies nem nickname guardados).
 *
 * @author Rafael Balão (129890)
 */
public abstract class BaseUserStoryTest {

    /** Nickname usado pelo Rafael (129890) nos jogos. */
    protected static final String NICKNAME = "Rafael129890";

    /** Driver do Selenium usado no teste. */
    protected WebDriver driver;

    /** Abre o Chrome maximizado antes de cada teste. */
    @BeforeEach
    public void setUpDriver() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized", "--disable-notifications");
        driver = new ChromeDriver(options);
    }

    /** Fecha o Chrome depois de cada teste. */
    @AfterEach
    public void tearDownDriver() {
        if (driver != null)
            driver.quit();
    }
}
