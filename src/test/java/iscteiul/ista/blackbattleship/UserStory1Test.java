package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da user story US1:
 * <i>Como jogador, quero escolher um nickname antes de jogar, para ser identificado
 * pelos adversários sem ter de criar conta.</i>
 * <p>
 * Critérios de aceitação verificados:
 * <ul>
 *     <li>o jogo pede um nickname antes de começar;</li>
 *     <li>o nickname escolhido aparece no ecrã da partida.</li>
 * </ul>
 * Usa os métodos da Page Object Class {@link UserStory1}. Cada teste abre um browser novo,
 * sem dados guardados, para o site pedir sempre o nickname.
 */
public class UserStory1Test {

    /** Nickname usado nos testes. */
    private static final String NICKNAME = "Tomas111491";

    private WebDriver driver;
    private UserStory1 pagina;

    /** Abre o Chrome na página da batalha naval e aceita os cookies. */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        pagina = new UserStory1(driver);
        pagina.abrirPagina();
        pagina.aceitarCookies();
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US1: ao escolher jogar contra o robot, o jogo pede um nickname")
    public void pedeNicknameAntesDeJogar() {
        pagina.escolherJogarContraRobot();

        assertTrue(pagina.campoNicknameVisivel(), "Error: expected the nickname field to be shown");
    }

    @Test
    @DisplayName("US1: o nickname escolhido aparece no ecrã da partida")
    public void nicknameApareceNaPartida() {
        pagina.escolherJogarContraRobot();
        pagina.escreverNickname(NICKNAME);
        pagina.confirmarNickname();

        assertEquals(NICKNAME, pagina.nicknameMostrado(),
                "Error: expected the nickname " + NICKNAME + " on the game screen");
    }
}
