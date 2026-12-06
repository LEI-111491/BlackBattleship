package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class para a US6: verificar que existe a opção de jogar com um amigo
 * e que é gerado um link de convite copiável e partilhável.
 */
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 userStory6;

    /**
     * Inicializa o ChromeDriver antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        userStory6 = new UserStory6(driver);
    }

    /**
     * Sai da sala criada e fecha o browser após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (userStory6 != null) {
            userStory6.leaveRoomIfPresent();
        }
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa a criação e cópia de um link de convite para jogar com um amigo.
     */
    @Test
    public void testCreateFriendInviteLink() {
        userStory6.open();
        assertTrue(userStory6.isPlayWithFriendOptionVisible(),
                "A opção 'Play with a friend' deve estar visível.");

        userStory6.clickPlayWithFriend();
        userStory6.enterNicknameAndContinueIfPrompted("Player111286");

        String inviteLink = userStory6.waitForInviteLink();
        assertTrue(inviteLink.startsWith("https://papergames.io/en/r/"),
                "Deve ser gerado um link de convite válido para a sala.");
        assertTrue(userStory6.isSharePromptVisible(),
                "A área de partilha do link de convite deve estar visível.");

        userStory6.clickCopyInviteLink();
    }
}
