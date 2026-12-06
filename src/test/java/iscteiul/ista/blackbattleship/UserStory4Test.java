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
 * Page Test Class da user story US4:
 * <i>Como jogador, quero disparar sobre as células do tabuleiro adversário e ver o resultado
 * de cada tiro, para saber se acertei num navio ou na água.</i>
 * <p>
 * Critérios de aceitação verificados:
 * <ul>
 *     <li>clicar numa célula do tabuleiro adversário regista um tiro;</li>
 *     <li>a célula fica marcada como acerto ou falhanço (água).</li>
 * </ul>
 * Usa os métodos da Page Object Class {@link UserStory4}.
 */
public class UserStory4Test {

    /** Nickname usado nos testes. */
    private static final String NICKNAME = "Tomas111491";

    private WebDriver driver;
    private UserStory4 pagina;

    /**
     * Abre o Chrome na página da batalha naval, aceita os cookies, inicia a partida contra o robot
     * e espera pela vez de atacar.
     */
    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        pagina = new UserStory4(driver);
        pagina.abrirPagina();
        pagina.aceitarCookies();
        pagina.jogarContraRobot(NICKNAME);
        assertTrue(pagina.esperarVezDeAtacar(), "Error: expected the message 'Attack your opponent!'");
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("US4: disparar sobre uma célula do adversário regista um tiro")
    public void disparoRegistaTiro() {
        int antes = pagina.celulasMarcadas();

        pagina.dispararPrimeiraCelula();
        pagina.resultadoDoTiro();
        int depois = pagina.celulasMarcadas();

        assertAll("Tiro registado",
                () -> assertEquals(0, antes, "Error: expected no marked cells before the first shot but got " + antes),
                () -> assertEquals(1, depois, "Error: expected exactly one marked cell after the shot but got " + depois));
    }

    @Test
    @DisplayName("US4: a célula atingida fica marcada como acerto ou água")
    public void celulaFicaMarcadaComResultado() {
        pagina.dispararPrimeiraCelula();
        String resultado = pagina.resultadoDoTiro();

        assertTrue(resultado.equals("água") || resultado.equals("acerto"),
                "Error: expected the cell to be marked as 'água' or 'acerto' but got '" + resultado + "'");
    }
}
