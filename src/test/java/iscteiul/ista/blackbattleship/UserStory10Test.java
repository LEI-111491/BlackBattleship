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
 * Page Test Class da US10: Como organizador, quero criar um torneio de batalha naval, para organizar um campeonato entre vários jogadores.
 * <p>
 * Usa apenas os métodos da Page Object Class {@link UserStory10}.
 */
class UserStory10Test {

    private WebDriver driver;
    private UserStory10 page;

    /** Abre o Chrome e cria o Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        page = new UserStory10(driver);
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** A página de criação abre com Battleship selecionado e mostra o formulário. */
    @Test
    @DisplayName("US10: a criação de torneios abre com Battleships selecionado")
    void paginaAbreComBattleshipsSelecionado() {
        page.open();
        page.acceptCookiesIfPresent();

        assertTrue(page.getCurrentUrl().contains("create-tournament"),
                "O URL deveria conter 'create-tournament'");
        assertTrue(page.isHeadingVisible(), "O título 'Tournament creation' deveria estar visível");
        assertEquals("Battleships", page.getSelectedGame());
        assertTrue(page.isNameFieldVisible(), "O campo do nome do torneio deveria estar visível");
        assertEquals("Create and share", page.getCreateButtonText());
    }
}
