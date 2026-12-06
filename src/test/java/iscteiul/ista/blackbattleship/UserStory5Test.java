package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class para a US5: verificar que a página do Battleship apresenta
 * as instruções e regras, incluindo o objetivo do jogo e a forma de jogar.
 */
public class UserStory5Test {

    private WebDriver driver;
    private UserStory5 userStory5;

    /**
     * Inicializa o ChromeDriver antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        userStory5 = new UserStory5(driver);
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
     * Testa a consulta das regras e instruções na página principal do Battleship.
     */
    @Test
    public void testConsultGameRules() {
        userStory5.open();
        userStory5.scrollToRules();

        assertTrue(userStory5.isRulesHeadingVisible(),
                "O título das regras do jogo deve estar visível na página.");
        String rulesText = userStory5.getRulesText();
        assertFalse(rulesText.isBlank(),
                "O texto das instruções e regras não pode estar vazio.");
        assertTrue(userStory5.hasObjectiveAndHowToPlay(),
                "As regras devem descrever o objetivo do jogo e a forma de jogar.");
    }
}
