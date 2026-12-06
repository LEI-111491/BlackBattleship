package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da user story US3:
 * <i>Como jogador, quero que os meus navios sejam posicionados automaticamente no tabuleiro,
 * para poder começar a atacar de imediato.</i>
 * <p>
 * Critérios de aceitação verificados:
 * <ul>
 *     <li>o tabuleiro "Your boats" aparece com os navios do jogador já colocados;</li>
 *     <li>a mensagem "Attack your opponent!" indica que a partida começou.</li>
 * </ul>
 * Usa os métodos da Page Object Class {@link UserStory3}.
 */
public class UserStory3Test {

    /** Nickname usado nos testes. */
    private static final String NICKNAME = "Tomas111491";

    private WebDriver driver;
    private UserStory3 pagina;

    /** Abre o Chrome na página da batalha naval, aceita os cookies e inicia a partida contra o robot. */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        pagina = new UserStory3(driver);
        pagina.abrirPagina();
        pagina.aceitarCookies();
        pagina.jogarContraRobot(NICKNAME);
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US3: o tabuleiro \"Your boats\" aparece com os navios já colocados")
    public void naviosJaColocados() {
        String titulo = pagina.tituloTabuleiroJogador();
        int celulas = pagina.celulasComNavio();

        assertAll("Tabuleiro do jogador",
                () -> assertEquals("Your boats", titulo, "Error: expected the title 'Your boats' but got '" + titulo + "'"),
                () -> assertTrue(celulas > 0, "Error: expected the player's ships to be placed on the board"));
    }

    @Test
    @DisplayName("US3: a mensagem \"Attack your opponent!\" indica que a partida começou")
    public void partidaComecou() {
        String mensagem = pagina.mensagemAtaque();

        assertEquals("Attack your opponent!", mensagem,
                "Error: expected 'Attack your opponent!' but got '" + mensagem + "'");
    }
}
