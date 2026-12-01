package iscteiul.ista.blackbattleship.battleshipsuite.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Página-objeto da sala de jogo (contra o robot): tabuleiros, barra de armas e chat.
 *
 * @author Rafael Balão (129890)
 */
public class GamePage {

    /** Os dois tabuleiros: o primeiro é o do jogador, o segundo o do adversário. */
    @FindBy(css = "table.table-board")
    private ElementsCollection boards;

    /** Zona do topo com os nomes dos jogadores e os relógios. */
    @FindBy(css = ".players-container")
    private SelenideElement players;

    /** Botões da barra de armas: míssil simples, míssil grande, chuva de mísseis e míssil nuclear. */
    @FindBy(css = "button.weapon-button")
    private ElementsCollection weapons;

    /** Caixa de texto do chat ("Write a message..."). */
    @FindBy(css = "textarea[formcontrolname='message']")
    private SelenideElement messageBox;

    /** Mensagens enviadas pelo próprio jogador. */
    @FindBy(css = ".message-bubble.is-current-player")
    private ElementsCollection myMessages;

    /**
     * Espera até os dois tabuleiros estarem na página.
     *
     * @return esta página
     */
    @Step("Esperar pelos dois tabuleiros do jogo")
    public GamePage waitForBoards() {
        boards.shouldHave(size(2), Duration.ofSeconds(30));
        sleep(1000);
        return this;
    }

    /**
     * Verifica que o nickname aparece no topo do jogo.
     *
     * @param nickname o nickname esperado
     */
    @Step("Verificar que o nickname {nickname} aparece no topo do jogo")
    public void shouldShowPlayer(String nickname) {
        players.shouldHave(text(nickname));
    }

    /**
     * Devolve a casa (linha, coluna) do tabuleiro do adversário.
     *
     * @param row    a linha, de 0 a 9
     * @param column a coluna, de 0 a 9
     * @return a célula do tabuleiro do adversário
     */
    public SelenideElement opponentCell(int row, int column) {
        return boards.get(1).$("td.cell-" + row + "-" + column);
    }

    /**
     * Indica se a casa do adversário mostra o resultado de um disparo (fogo ou água).
     *
     * @param row    a linha, de 0 a 9
     * @param column a coluna, de 0 a 9
     * @return {@code true} se a casa já foi atingida
     */
    public boolean isShot(int row, int column) {
        SelenideElement cell = opponentCell(row, column);
        return cell.$(".hit").exists() || cell.$("svg.no-hit").exists();
    }

    /**
     * Dispara sobre uma casa do adversário com a arma selecionada. Se ainda for a vez do
     * robot o clique é ignorado pelo jogo, por isso repete até a casa mostrar o resultado.
     *
     * @param row    a linha, de 0 a 9
     * @param column a coluna, de 0 a 9
     * @return {@code true} se o disparo foi registado
     */
    @Step("Disparar sobre a casa ({row}, {column}) do adversário")
    public boolean shootAt(int row, int column) {
        for (int attempt = 0; attempt < 15; attempt++) {
            opponentCell(row, column).click(ClickOptions.usingJavaScript());
            sleep(2000);
            if (isShot(row, column))
                return true;
        }
        return false;
    }

    /**
     * Devolve o botão do míssil grande.
     *
     * @return o botão do míssil grande
     */
    private SelenideElement bigMissileButton() {
        return weapons.get(1).shouldBe(visible);
    }

    /**
     * Devolve quantos mísseis grandes o jogador ainda tem.
     *
     * @return o número mostrado no botão do míssil grande
     */
    public int bigMissileCount() {
        return Integer.parseInt(bigMissileButton().getText().trim());
    }

    /** Seleciona o míssil grande na barra de armas. */
    @Step("Selecionar o míssil grande")
    public void selectBigMissile() {
        if (!bigMissileButton().has(cssClass("is-selected")))
            bigMissileButton().click(ClickOptions.usingJavaScript());
        bigMissileButton().shouldHave(cssClass("is-selected"));
    }

    /**
     * Dispara o míssil grande sobre a casa (linha, coluna); se ainda for a vez do robot,
     * volta a selecionar o míssil e repete até o contador descer.
     *
     * @param row    a linha do centro da cruz
     * @param column a coluna do centro da cruz
     * @return {@code true} se o míssil grande foi usado
     */
    @Step("Disparar o míssil grande sobre a casa ({row}, {column})")
    public boolean fireBigMissileAt(int row, int column) {
        int before = bigMissileCount();
        for (int attempt = 0; attempt < 12; attempt++) {
            selectBigMissile();
            opponentCell(row, column).click(ClickOptions.usingJavaScript());
            sleep(2500);
            if (bigMissileCount() < before)
                return true;
        }
        return false;
    }

    /**
     * Indica se as 5 casas da cruz centrada em (linha, coluna) foram atingidas.
     *
     * @param row    a linha do centro da cruz
     * @param column a coluna do centro da cruz
     * @return {@code true} se as 5 casas mostrarem o resultado do disparo
     */
    public boolean isCrossShot(int row, int column) {
        return isShot(row, column) && isShot(row - 1, column) && isShot(row + 1, column)
                && isShot(row, column - 1) && isShot(row, column + 1);
    }

    /**
     * Escreve uma mensagem no chat e envia-a com Enter.
     *
     * @param message o texto da mensagem
     */
    @Step("Enviar a mensagem \"{message}\" no chat")
    public void sendMessage(String message) {
        messageBox.should(exist);
        // Um anúncio pode estar por cima da caixa do chat: dá-se o foco por JavaScript.
        executeJavaScript("arguments[0].scrollIntoView({block: 'center'}); arguments[0].focus();", messageBox);
        sleep(500);
        messageBox.sendKeys(message);
        sleep(500);
        messageBox.pressEnter();
    }

    /**
     * Verifica que o chat mostra uma mensagem do jogador com o texto indicado.
     *
     * @param message o texto da mensagem
     */
    @Step("Verificar que a mensagem \"{message}\" aparece no chat")
    public void shouldShowMyMessage(String message) {
        myMessages.findBy(text(message)).shouldBe(visible);
    }
}
