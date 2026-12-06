package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da US13: Como jogador, quero abrir a página de um torneio a partir de um link, para ver os participantes e a sua organização.
 * <p>
 * Usa apenas os métodos da Page Object Class {@link UserStory13}.
 */
class UserStory13Test {

    private WebDriver driver;
    private UserStory13 page;

    /** Abre o Chrome e cria o Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        page = new UserStory13(driver);
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** O link abre a página do torneio com nome, estado e participantes. */
    @Test
    @DisplayName("US13: o link abre a página do torneio com nome e estado")
    void linkAbrePaginaDoTorneio() {
        page.open();
        page.acceptCookiesIfPresent();

        assertTrue(page.getCurrentUrl().contains("/t/eDO19IOGo"));
        assertTrue(page.getTournamentName().contains("Battleships"),
                "O nome do torneio deveria conter 'Battleships'");
        assertFalse(page.getStatus().isBlank(), "O estado do torneio deveria estar preenchido");
        assertFalse(page.getPlayerNames().isEmpty(), "Deveria haver participantes listados");
    }
}
