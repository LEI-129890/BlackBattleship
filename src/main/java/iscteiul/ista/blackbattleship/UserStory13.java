package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US13 - Consultar as regras e armas.
 */
public class UserStory13 {

    private final WebDriverWait wait;

    private final By shipRules = By.cssSelector(
            ".cms-content > p:nth-child(3)");

    private final By missileRules = By.xpath(
            "//p[contains(.,'Simple missile:') "
                    + "and contains(.,'Nuclear missile:')]");

    /**
     * Inicializa a página e o tempo de espera.
     *
     * @param driver navegador utilizado
     */
    public UserStory13(WebDriver driver) {
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    /**
     * Obtém o texto das regras dos navios.
     *
     * @return descrição das regras dos navios
     */
    public String getShipRules() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(shipRules))
                .getText();
    }

    /**
     * Obtém o texto das regras dos mísseis.
     *
     * @return descrição dos mísseis disponíveis
     */
    public String getMissileRules() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(missileRules))
                .getText();
    }
}