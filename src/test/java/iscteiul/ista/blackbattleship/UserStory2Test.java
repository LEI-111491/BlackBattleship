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
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da user story US2:
 * <i>Como jogador, quero jogar contra um robot, para poder jogar a qualquer momento
 * sem depender de outra pessoa.</i>
 * <p>
 * Critérios de aceitação verificados:
 * <ul>
 *     <li>existe a opção de jogar contra o robot e o adversário é o robot;</li>
 *     <li>a partida começa sem ser preciso esperar por outro jogador (o tabuleiro aparece logo).</li>
 * </ul>
 * Na gravação o robot chamava-se "Paper Man". Como o site pode escolher outro nome em cada partida,
 * o teste verifica que existe um adversário com nome, diferente do jogador, em vez de um nome fixo.
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory2}.
 */
public class UserStory2Test {

    /** Nickname usado nos testes. */
    private static final String NICKNAME = "Tomas111491";

    private WebDriver driver;
    private UserStory2 pagina;

    /** Abre o Chrome na página da batalha naval, aceita os cookies e inicia a partida contra o robot. */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        pagina = new UserStory2(driver);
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
    @DisplayName("US2: a partida contra o robot tem um adversário diferente do jogador")
    public void adversarioERobot() {
        String adversario = pagina.nomeAdversario();

        assertAll("Adversário da partida",
                () -> assertFalse(adversario.isEmpty(), "Error: expected the robot's name on the game screen"),
                () -> assertNotEquals(pagina.nomeJogador(), adversario,
                        "Error: expected the opponent to be the robot, not the player"));
    }

    @Test
    @DisplayName("US2: a partida começa logo, sem esperar por outro jogador (o tabuleiro aparece)")
    public void tabuleiroAparece() {
        assertTrue(pagina.pontosDoTabuleiro() > 0, "Error: expected the game board to be shown");
    }
}
