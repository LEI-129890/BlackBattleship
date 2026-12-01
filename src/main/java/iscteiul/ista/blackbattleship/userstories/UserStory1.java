package iscteiul.ista.blackbattleship.userstories;

import org.openqa.selenium.WebDriver;

/**
 * Page Object Class da user story US1:
 * "Como visitante, quero escolher um nickname, para poder jogar sem criar conta."
 * <p>
 * Passos do cenário (TestSuite_129890.side, UserStoryTest1): abrir a página do jogo,
 * recusar o consentimento, carregar em "Play vs robot", escrever o nickname na janela
 * "Who are you?" e carregar em "Continue".
 *
 * @author Rafael Balão (129890)
 */
public class UserStory1 extends BattleshipPage {

    /**
     * Cria o Page Object.
     *
     * @param driver o driver do Selenium
     */
    public UserStory1(WebDriver driver) {
        super(driver);
    }

    /**
     * Abre a página do jogo e carrega em "Play vs robot", o que leva o jogo a pedir um nickname.
     */
    public void openAndChooseRobot() {
        open();
        clickPlayVsRobot();
    }

    /**
     * Devolve o endereço da página atual.
     *
     * @return o URL atual do browser
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
