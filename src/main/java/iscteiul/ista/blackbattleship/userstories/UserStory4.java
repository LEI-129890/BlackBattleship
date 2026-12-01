package iscteiul.ista.blackbattleship.userstories;

import org.openqa.selenium.WebDriver;

/**
 * Page Object Class da user story US4:
 * "Como jogador, quero disparar sobre uma casa do tabuleiro do adversário,
 * para saber se acertei num navio."
 * <p>
 * Passos do cenário (TestSuite_129890.side, UserStoryTest4): iniciar um jogo contra o
 * robot, carregar numa casa do tabuleiro do adversário e ver o resultado (fogo ou água).
 *
 * @author Rafael Balão (129890)
 */
public class UserStory4 extends BattleshipPage {

    /**
     * Cria o Page Object.
     *
     * @param driver o driver do Selenium
     */
    public UserStory4(WebDriver driver) {
        super(driver);
    }

    /**
     * Dispara sobre uma casa do adversário e devolve o resultado.
     *
     * @param row    a linha, de 0 a 9
     * @param column a coluna, de 0 a 9
     * @return "hit" se acertou num navio, "miss" se falhou, ou "none" se o disparo não foi registado
     */
    public String shootAndGetResult(int row, int column) {
        if (!shootAt(row, column))
            return "none";
        return isHit(row, column) ? "hit" : "miss";
    }
}
