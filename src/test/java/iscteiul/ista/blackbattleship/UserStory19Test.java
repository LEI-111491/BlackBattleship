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
 * Page Test Class para a US19: verificar que a página inicial mostra a lista de jogos
 * e que clicar em Battleship abre a página do jogo.
 */
public class UserStory19Test {

    private WebDriver driver;
    private UserStory19 userStory19;

    /**
     * Inicializa o ChromeDriver antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        userStory19 = new UserStory19(driver);
    }

    /**
     * Fecha o browser após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa a navegação da página inicial para a página do jogo Battleship.
     */
    @Test
    public void testNavigateFromHomeToBattleship() {
        userStory19.openHomePage();

        assertTrue(userStory19.isGamesListVisible(),
                "A lista de jogos deve estar visível na página inicial.");
        assertTrue(userStory19.getAvailableGamesCount() > 1,
                "A lista de jogos deve apresentar vários jogos disponíveis.");

        userStory19.clickBattleshipFromGamesList();

        assertTrue(userStory19.getCurrentUrl().contains("/en/battleship"),
                "Clicar em Battleship deve abrir o URL /en/battleship.");
        assertTrue(userStory19.getBattleshipPageTitle().contains("Battleship"),
                "O título principal da página aberta deve referir Battleship.");
    }
}
