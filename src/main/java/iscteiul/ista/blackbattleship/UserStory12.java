package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da página "Os meus torneios" (US12).
 * <p>
 * Sem sessão iniciada, a página mostra um aviso de que é preciso autenticação
 * (e o botão de login), em vez da lista de torneios.
 */
public class UserStory12 {

    /** URL da página dos meus torneios. */
    private static final String URL = "https://papergames.io/en/t/my-tournaments";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão de aceitar cookies (opcional). */
    private final By cookiesAccept = By.cssSelector(".fc-cta-consent");
    /** Aviso de que o utilizador não está autenticado. */
    private final By notAuthenticated = By.xpath("//h1[contains(.,'not authenticated')]");
    /** Botão de login no cabeçalho. */
    private final By loginButton = By.xpath("//button[contains(.,'Login')]");

    /**
     * Cria o Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory12(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página "Os meus torneios". */
    public void open() {
        driver.get(URL);
        pause(1500);
    }

    /**
     * Aceita o banner de cookies, se este aparecer (espera até 5 segundos).
     * Não falha se o banner estiver ausente.
     */
    public void acceptCookiesIfPresent() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(cookiesAccept))
                    .click();
            pause(800);
        } catch (TimeoutException e) {
            // sem banner: nada a fazer
        }
    }

    /**
     * Obtém o texto do aviso de autenticação.
     *
     * @return texto do aviso
     */
    public String getNotAuthenticatedText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(notAuthenticated)).getText().trim();
    }

    /**
     * Verifica se o botão de login está visível.
     *
     * @return {@code true} se o botão estiver visível
     */
    public boolean isLoginButtonVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton)).isDisplayed();
    }

    /**
     * Obtém o URL atual do browser.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Pausa curta para a execução se assemelhar à de um utilizador humano.
     *
     * @param millis duração da pausa em milissegundos
     */
    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
