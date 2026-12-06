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
 * Page Test Class da US12: Como jogador, quero consultar os torneios em que participo, para acompanhar os campeonatos em curso.
 * <p>
 * Usa apenas os métodos da Page Object Class {@link UserStory12}.
 */
class UserStory12Test {

    private WebDriver driver;
    private UserStory12 page;

    /** Abre o Chrome e cria o Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        page = new UserStory12(driver);
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Sem sessão iniciada, a página pede autenticação e oferece o botão de login. */
    @Test
    @DisplayName("US12: sem sessão, 'Os meus torneios' pede autenticação")
    void semSessaoPedeAutenticacao() {
        page.open();
        page.acceptCookiesIfPresent();

        assertTrue(page.getCurrentUrl().contains("my-tournaments"),
                "O URL deveria conter 'my-tournaments'");
        assertTrue(page.getNotAuthenticatedText().contains("You are not authenticated"));
        assertTrue(page.isLoginButtonVisible(), "O botão de login deveria estar visível");
    }
}
