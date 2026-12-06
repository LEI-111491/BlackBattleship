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
 * Page Test Class para a US7: verificar que existe a opção de jogar online
 * e que o jogo entra na procura de adversário aleatório ou inicia a partida.
 */
public class UserStory7Test {

    private WebDriver driver;
    private UserStory7 userStory7;

    /**
     * Inicializa o ChromeDriver antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        userStory7 = new UserStory7(driver);
    }

    /**
     * Abandona a partida/fila e fecha o browser após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (userStory7 != null) {
            userStory7.abortOrLeaveIfMatched();
        }
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa o início de uma partida online com um adversário aleatório.
     */
    @Test
    public void testJoinOnlineRandomMatch() {
        userStory7.open();
        assertTrue(userStory7.isPlayOnlineOptionVisible(),
                "A opção 'Play online with a random player' deve estar visível.");

        userStory7.clickPlayOnline();
        userStory7.enterNicknameAndContinueIfPrompted("Player111286");
        userStory7.waitForMatchmakingOrGameRoom();

        assertTrue(userStory7.isSearchingOrMatched(),
                "O jogo deve estar à procura de adversário (/en/q/) ou ter entrado numa sala (/en/r/). URL atual: "
                        + userStory7.getCurrentUrl());
    }
}
