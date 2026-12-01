package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object da US3 - Jogar contra um robot.
 */
public class UserStory3 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By rejectCookies = By.cssSelector(
            ".fc-cta-do-not-consent > .fc-button-label");

    private final By robotButton = By.cssSelector(
            ".w-100:nth-child(2) > .btn .flex-grow-1");

    private final By nicknameInput = By.cssSelector(".input-xl");

    private final By continueButton = By.xpath(
            "//button[contains(.,'Continue')]");

    private final By boardCell = By.cssSelector(".cell-6-4");

    private final By intersection = By.cssSelector(".intersection");

    /**
     * Inicializa a página e o tempo de espera.
     *
     * @param driver navegador utilizado
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página principal do jogo.
     */
    public void openPage() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Rejeita o consentimento de dados, caso seja solicitado.
     */
    public void rejectCookies() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions
                            .elementToBeClickable(rejectCookies))
                    .click();
        } catch (TimeoutException ignored) {
            // A janela de consentimento não apareceu.
        }
    }

    /**
     * Seleciona o modo de jogo contra um robot.
     */
    public void playVsRobot() {
        wait.until(ExpectedConditions
                .elementToBeClickable(robotButton)).click();
    }

    /**
     * Introduz o nickname e confirma a identificação.
     *
     * @param nickname nome do jogador
     */
    public void registerNickname(String nickname) {
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(nicknameInput))
                .sendKeys(nickname);

        wait.until(ExpectedConditions
                .elementToBeClickable(continueButton)).click();
    }

    /**
     * Verifica a presença de uma casa do tabuleiro.
     *
     * @return true se a casa estiver visível
     */
    public boolean isBoardVisible() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(boardCell))
                .isDisplayed();
    }

    /**
     * Verifica a presença de uma interseção do tabuleiro.
     *
     * @return true se a interseção estiver visível
     */
    public boolean isIntersectionVisible() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(intersection))
                .isDisplayed();
    }
}