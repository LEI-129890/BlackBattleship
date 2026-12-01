package iscteiul.ista.blackbattleship.userstories;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da user story US8 (UserStoryTest8):
 * "Como jogador, quero convidar um amigo através de um link, para jogarmos os dois."
 *
 * @author Rafael Balão (129890)
 */
@DisplayName("US8 – Convidar um amigo através de um link")
public class UserStory8Test extends BaseUserStoryTest {

    /**
     * "Play with a friend" mostra o link da sala (o mesmo que está na barra de endereço)
     * e um código QR; "Leave room" volta à página do jogo.
     */
    @Test
    @DisplayName("Play with a friend mostra o link da sala e o código QR")
    public void inviteFriendWithLink() {
        UserStory8 page = new UserStory8(driver);
        page.inviteFriend(NICKNAME);

        assertTrue(page.isShareTitleShown(), "Devia aparecer \"Share this link with a friend\"");
        String link = page.getShareLink();
        assertTrue(link.startsWith("https://papergames.io/en/r/"), "O link devia apontar para uma sala: " + link);
        assertTrue(link.contains(page.getCurrentUrl().replace("https://papergames.io", "")),
                "O link partilhado devia ser o da sala atual");
        assertTrue(page.isQrCodeShown(), "Devia aparecer o código QR da sala");

        page.leaveRoom();
        assertTrue(page.getCurrentUrl().contains("/en/battleship"), "Depois de \"Leave room\" devia voltar à página do jogo");
    }
}
