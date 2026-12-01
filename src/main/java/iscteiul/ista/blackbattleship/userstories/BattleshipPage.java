package iscteiul.ista.blackbattleship.userstories;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object base do jogo Battleship do papergames.io.
 * <p>
 * Reúne as operações comuns a todas as user stories: abrir a página do jogo,
 * recusar o consentimento de dados pessoais, escolher o <i>nickname</i>,
 * iniciar um jogo contra o robot e disparar sobre o tabuleiro do adversário.
 * As classes {@code UserStoryN} estendem esta classe e acrescentam as operações
 * específicas de cada cenário de teste.
 *
 * @author Rafael Balão (129890)
 */
public class BattleshipPage {

    /** Endereço da página principal do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Do not consent" da janela de consentimento de dados pessoais. */
    protected static final By DO_NOT_CONSENT = By.cssSelector("button.fc-cta-do-not-consent");
    /** Botão "Play vs robot" da página principal. */
    protected static final By PLAY_VS_ROBOT = By.xpath("//button[normalize-space()='Play vs robot']");
    /** Botão "Play with a friend" da página principal. */
    protected static final By PLAY_WITH_FRIEND = By.xpath("//button[normalize-space()='Play with a friend']");
    /** Campo "Nickname" da janela "Who are you?". */
    protected static final By NICKNAME_INPUT = By.cssSelector("input[formcontrolname='username']");
    /** Botão "Continue" da janela "Who are you?". */
    protected static final By NICKNAME_CONTINUE = By.xpath("//button[@type='submit' and normalize-space()='Continue']");
    /** Os dois tabuleiros do jogo: o primeiro é o do jogador, o segundo o do adversário. */
    protected static final By BOARDS = By.cssSelector("table.table-board");
    /** Zona do topo com os nomes dos jogadores e os relógios. */
    protected static final By PLAYERS = By.cssSelector(".players-container");

    /** Driver do Selenium usado para controlar o browser. */
    protected final WebDriver driver;
    /** Espera explícita usada nas interações com a página. */
    protected final WebDriverWait wait;

    /**
     * Cria o Page Object e inicializa os elementos com o Page Factory.
     *
     * @param driver o driver do Selenium
     */
    public BattleshipPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    /**
     * Abre a página principal do jogo e recusa o consentimento de dados pessoais, se este aparecer.
     */
    public void open() {
        driver.get(URL);
        declineConsentIfShown();
    }

    /**
     * Carrega em "Do not consent" na janela de consentimento, se esta aparecer nos primeiros segundos.
     */
    public void declineConsentIfShown() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(ExpectedConditions.elementToBeClickable(DO_NOT_CONSENT))
                    .click();
            pause(500);
        } catch (TimeoutException ignored) {
            // A janela de consentimento não apareceu (depende da região e das cookies do browser).
        }
    }

    /** Carrega em "Play vs robot". */
    public void clickPlayVsRobot() {
        click(PLAY_VS_ROBOT);
    }

    /** Carrega em "Play with a friend". */
    public void clickPlayWithFriend() {
        click(PLAY_WITH_FRIEND);
    }

    /**
     * Indica se a janela "Who are you?" está a pedir um <i>nickname</i>.
     *
     * @return {@code true} se o campo do nickname estiver visível
     */
    public boolean isNicknameRequested() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(6))
                    .until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Escreve o <i>nickname</i> na janela "Who are you?" e carrega em "Continue".
     *
     * @param nickname o nickname a usar no jogo
     */
    public void enterNickname(String nickname) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT));
        input.clear();
        input.sendKeys(nickname);
        pause(500);
        click(NICKNAME_CONTINUE);
    }

    /**
     * Escreve o <i>nickname</i> apenas se a janela "Who are you?" aparecer.
     *
     * @param nickname o nickname a usar no jogo
     */
    public void enterNicknameIfAsked(String nickname) {
        if (isNicknameRequested())
            enterNickname(nickname);
    }

    /**
     * Abre o jogo, inicia uma partida contra o robot e espera que os dois tabuleiros apareçam.
     *
     * @param nickname o nickname a usar no jogo
     */
    public void startGameVsRobot(String nickname) {
        open();
        clickPlayVsRobot();
        enterNicknameIfAsked(nickname);
        waitForBoards();
    }

    /** Espera até os dois tabuleiros (o do jogador e o do adversário) estarem na página. */
    public void waitForBoards() {
        wait.until(ExpectedConditions.numberOfElementsToBe(BOARDS, 2));
        pause(1000);
    }

    /**
     * Devolve o texto da zona do topo com os nomes dos jogadores.
     *
     * @return o texto com os nomes dos jogadores
     */
    public String getPlayersText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(PLAYERS)).getText();
    }

    /**
     * Devolve a casa (linha, coluna) do tabuleiro do adversário.
     *
     * @param row    a linha, de 0 a 9
     * @param column a coluna, de 0 a 9
     * @return a célula da tabela do tabuleiro do adversário
     */
    public WebElement opponentCell(int row, int column) {
        List<WebElement> boards = driver.findElements(BOARDS);
        return boards.get(1).findElement(By.cssSelector("td.cell-" + row + "-" + column));
    }

    /**
     * Indica se a casa do adversário já mostra o resultado de um disparo.
     *
     * @param row    a linha, de 0 a 9
     * @param column a coluna, de 0 a 9
     * @return {@code true} se a casa mostrar fogo (acerto) ou água (falhanço)
     */
    public boolean isShotResultShown(int row, int column) {
        return isHit(row, column) || isMiss(row, column);
    }

    /**
     * Indica se o disparo na casa do adversário acertou num navio (fogo).
     *
     * @param row    a linha, de 0 a 9
     * @param column a coluna, de 0 a 9
     * @return {@code true} se a casa mostrar um acerto
     */
    public boolean isHit(int row, int column) {
        return !opponentCell(row, column).findElements(By.cssSelector(".hit")).isEmpty();
    }

    /**
     * Indica se o disparo na casa do adversário falhou (água).
     *
     * @param row    a linha, de 0 a 9
     * @param column a coluna, de 0 a 9
     * @return {@code true} se a casa mostrar um falhanço
     */
    public boolean isMiss(int row, int column) {
        return !opponentCell(row, column).findElements(By.cssSelector("svg.no-hit")).isEmpty();
    }

    /**
     * Dispara sobre a casa (linha, coluna) do adversário com a arma selecionada.
     * Se ainda for a vez do robot, o clique é ignorado pelo jogo; por isso repete o
     * clique até a casa mostrar o resultado do disparo.
     *
     * @param row    a linha, de 0 a 9
     * @param column a coluna, de 0 a 9
     * @return {@code true} se o disparo foi registado antes de terminar o tempo de espera
     */
    public boolean shootAt(int row, int column) {
        long deadline = System.currentTimeMillis() + 30_000;
        while (System.currentTimeMillis() < deadline) {
            jsClick(opponentCell(row, column));
            pause(2000);
            if (isShotResultShown(row, column))
                return true;
        }
        return false;
    }

    /**
     * Carrega num elemento quando este estiver clicável. Se um anúncio ou outro
     * elemento estiver por cima, faz o clique através de JavaScript.
     *
     * @param locator o localizador do elemento
     */
    protected void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            jsClick(element);
        }
    }

    /**
     * Carrega num elemento através de JavaScript.
     *
     * @param element o elemento
     */
    protected void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    /**
     * Pausa a execução para que o teste decorra a um ritmo parecido com o de uma pessoa.
     *
     * @param millis o tempo de pausa em milissegundos
     */
    protected void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
