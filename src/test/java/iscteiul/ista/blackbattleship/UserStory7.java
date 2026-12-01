package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US7 - Desistir de uma partida.
 */
public class UserStory7 {

    private final WebDriverWait wait;

    private final By resignButton = By.xpath(
            "//button[contains(.,'Resign') or contains(.,'Abort')]");

    private final By confirmationDialog = By.cssSelector(
            "app-confirm-leave-dialog");

    private final By confirmButton = By.cssSelector(
            "app-confirm-leave-dialog .btn-danger");

    private final By robotButton = By.cssSelector(
            ".w-100:nth-child(2) > .btn .flex-grow-1");

    /**
     * Inicializa a página e o tempo de espera.
     *
     * @param driver navegador utilizado
     */
    public UserStory7(WebDriver driver) {
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    /**
     * Seleciona a opção de desistir da partida.
     */
    public void resign() {
        wait.until(ExpectedConditions
                .elementToBeClickable(resignButton)).click();
    }

    /**
     * Verifica se a janela de confirmação está visível.
     *
     * @return true se a janela estiver visível
     */
    public boolean isConfirmationVisible() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(confirmationDialog))
                .isDisplayed();
    }

    /**
     * Confirma a desistência da partida.
     */
    public void confirmResignation() {
        wait.until(ExpectedConditions
                .elementToBeClickable(confirmButton)).click();
    }

    /**
     * Verifica se o jogador regressou à página do jogo.
     *
     * @return true se o botão de jogar estiver visível
     */
    public boolean isBackToMainPage() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(robotButton))
                .isDisplayed();
    }
}