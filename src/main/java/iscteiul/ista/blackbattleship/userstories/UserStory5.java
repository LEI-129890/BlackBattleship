package iscteiul.ista.blackbattleship.userstories;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/**
 * Page Object Class da user story US5:
 * "Como jogador, quero usar o míssil grande, para atingir uma cruz de 5 casas de uma só vez."
 * <p>
 * Passos do cenário (TestSuite_129890.side, UserStoryTest5): iniciar um jogo contra o
 * robot, selecionar o míssil grande na barra de armas e disparar sobre uma casa do adversário.
 *
 * @author Rafael Balão (129890)
 */
public class UserStory5 extends BattleshipPage {

    /** Botões da barra de armas: míssil simples, míssil grande, chuva de mísseis e míssil nuclear. */
    private static final By WEAPONS = By.cssSelector("button.weapon-button");
    /** Posição do míssil grande na barra de armas. */
    private static final int BIG_MISSILE = 1;

    /**
     * Cria o Page Object.
     *
     * @param driver o driver do Selenium
     */
    public UserStory5(WebDriver driver) {
        super(driver);
    }

    /**
     * Devolve o botão do míssil grande.
     *
     * @return o botão do míssil grande
     */
    private WebElement bigMissileButton() {
        List<WebElement> weapons = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(WEAPONS, BIG_MISSILE));
        return weapons.get(BIG_MISSILE);
    }

    /**
     * Devolve quantos mísseis grandes o jogador ainda tem.
     *
     * @return o número mostrado no botão do míssil grande
     */
    public int getBigMissileCount() {
        return Integer.parseInt(bigMissileButton().getText().trim());
    }

    /** Seleciona o míssil grande na barra de armas. */
    public void selectBigMissile() {
        if (!isBigMissileSelected())
            jsClick(bigMissileButton());
        pause(500);
    }

    /**
     * Indica se o míssil grande está selecionado.
     *
     * @return {@code true} se o botão do míssil grande estiver selecionado
     */
    public boolean isBigMissileSelected() {
        return bigMissileButton().getAttribute("class").contains("is-selected");
    }

    /**
     * Dispara o míssil grande sobre a casa (linha, coluna) do adversário. Se ainda for a
     * vez do robot, volta a selecionar o míssil e repete até o contador descer.
     *
     * @param row    a linha do centro da cruz
     * @param column a coluna do centro da cruz
     * @return {@code true} se o míssil grande foi usado
     */
    public boolean fireBigMissileAt(int row, int column) {
        int before = getBigMissileCount();
        long deadline = System.currentTimeMillis() + 30_000;
        while (System.currentTimeMillis() < deadline) {
            selectBigMissile();
            jsClick(opponentCell(row, column));
            pause(2500);
            if (getBigMissileCount() < before)
                return true;
        }
        return false;
    }

    /**
     * Indica se as 5 casas da cruz centrada em (linha, coluna) mostram o resultado do disparo.
     *
     * @param row    a linha do centro da cruz
     * @param column a coluna do centro da cruz
     * @return {@code true} se as 5 casas tiverem sido atingidas
     */
    public boolean isCrossShot(int row, int column) {
        return isShotResultShown(row, column)
                && isShotResultShown(row - 1, column) && isShotResultShown(row + 1, column)
                && isShotResultShown(row, column - 1) && isShotResultShown(row, column + 1);
    }
}
