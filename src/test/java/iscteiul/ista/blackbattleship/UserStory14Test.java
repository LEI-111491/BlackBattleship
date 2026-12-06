package iscteiul.ista.blackbattleship;// package ...;  // o mesmo package da UserStory14, se existir

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da US14: "Como jogador, quero consultar o histórico das minhas
 * partidas de batalha naval".
 * <p>
 * Cenário testado sem autenticação: a página deve indicar que é necessário
 * iniciar sessão e disponibilizar o botão de login. Utiliza apenas os métodos
 * da Page Object Class {@link UserStory14}.
 */
class UserStory14Test {

    private WebDriver driver;
    private UserStory14 page;

    /** Inicializa o browser Chrome e o Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory14(driver);
    }

    /** Fecha o browser após cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Um utilizador não autenticado não vê o histórico: vê a mensagem de
     * não autenticado e o botão de login.
     */
    @Test
    @DisplayName("US14: utilizador não autenticado não vê o histórico de partidas")
    void utilizadorNaoAutenticadoNaoVeHistorico() {
        page.open();
        page.acceptCookiesIfPresent();

        assertTrue(page.getCurrentUrl().contains("match-history"),
                "O URL deveria conter 'match-history'");
        assertTrue(page.getCurrentUrl().contains("gameType=Battleships"),
                "O URL deveria estar filtrado por Battleships");

        String mensagem = page.getNotAuthenticatedMessage();
        assertTrue(mensagem.toLowerCase().contains("not authenticated"),
                "Mensagem inesperada: " + mensagem);

        assertTrue(page.isLoginButtonVisible(),
                "O botão de login deveria estar visível");
    }
}
