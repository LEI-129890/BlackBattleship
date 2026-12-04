package iscteiul.ista.blackbattleship.battleshipsuite.tests;

import iscteiul.ista.blackbattleship.battleshipsuite.pages.FriendRoomPage;
import iscteiul.ista.blackbattleship.battleshipsuite.pages.HomePage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.WebDriverRunner.url;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de aceitação da user story US8 (Selenide):
 * "Como jogador, quero convidar um amigo através de um link, para jogarmos os dois."
 *
 * @author Rafael Balão (129890)
 */
@Epic("Battleship papergames.io")
@Feature("Jogar com um amigo")
@DisplayName("US8 – Convidar um amigo através de um link (Selenide)")
public class InviteFriendTest extends BaseSelenideTest {

    /** "Play with a friend" mostra o link da sala e o código QR; "Leave room" volta à página do jogo. */
    @Test
    @Story("US8 – Convidar um amigo através de um link")
    @Description("\"Play with a friend\" mostra \"Share this link with a friend\", com o link da sala e um código QR.")
    @DisplayName("Play with a friend mostra o link da sala e o código QR")
    public void inviteFriendWithLink() {
        HomePage.openPage().playWithFriend().enterNicknameIfAsked(NICKNAME);
        FriendRoomPage room = page(FriendRoomPage.class);

        room.shouldShowShareTitle();
        String link = room.shareLink();
        assertTrue(link.startsWith("https://papergames.io/en/r/"), "O link devia apontar para uma sala: " + link);
        assertTrue(link.contains(url().replace("https://papergames.io", "")), "O link partilhado devia ser o da sala atual");
        room.shouldShowQrCode();

        room.leaveRoom();
        assertTrue(url().contains("/en/battleship"), "Depois de \"Leave room\" devia voltar à página do jogo");
    }
}
