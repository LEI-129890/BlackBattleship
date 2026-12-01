package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US10 - Criar um torneio privado.
 */
public class UserStory10 {

    private final WebDriverWait wait;

    private final By tournamentButton = By.cssSelector(
            ".position-relative > .front");

    private final By tournamentForm = By.cssSelector("form");

    /**
     * Inicializa a página e o tempo de espera.
     *
     * @param driver navegador utilizado
     */
    public UserStory10(WebDriver driver) {
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    /**
     * Seleciona a opção de criar um torneio privado.
     */
    public void createTournament() {
        wait.until(ExpectedConditions
                .elementToBeClickable(tournamentButton)).click();
    }

    /**
     * Verifica se o formulário de criação está visível.
     *
     * @return true se o formulário estiver visível
     */
    public boolean isTournamentFormVisible() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(tournamentForm))
                .isDisplayed();
    }
}