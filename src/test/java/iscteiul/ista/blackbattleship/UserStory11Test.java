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
 * Page Test Class da US11: Como organizador, quero escolher o jogo e as definições do torneio, para adaptar o campeonato ao meu grupo.
 * <p>
 * Usa apenas os métodos da Page Object Class {@link UserStory11}.
 */
class UserStory11Test {

    private WebDriver driver;
    private UserStory11 page;

    /** Abre o Chrome e cria o Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        page = new UserStory11(driver);
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** O jogo e o nome escolhidos ficam visíveis no formulário e na pré-visualização. */
    @Test
    @DisplayName("US11: o jogo e o nome escolhidos ficam visíveis no formulário")
    void jogoENomeFicamVisiveis() {
        String nome = "Torneio ES 123275";

        page.open();
        page.acceptCookiesIfPresent();
        page.selectBattleship();
        page.typeName(nome);

        assertEquals("Battleships", page.getSelectedGame());
        assertEquals(nome, page.getNameValue());
        assertTrue(page.getPreviewText().contains(nome),
                "A pré-visualização deveria mostrar o nome do torneio");
    }

    /** Clicar numa sugestão preenche o campo do nome. */
    @Test
    @DisplayName("US11: clicar numa sugestão preenche o nome do torneio")
    void sugestaoPreencheONome() {
        page.open();
        page.acceptCookiesIfPresent();
        page.clickFirstSuggestion();

        assertFalse(page.getNameValue().isBlank(), "O nome deveria ter sido preenchido pela sugestão");
    }
}
