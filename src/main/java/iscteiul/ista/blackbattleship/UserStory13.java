package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class da página de um torneio aberta a partir de um link (US13).
 * <p>
 * A página mostra o nome do torneio, o estado (ex.: inscrições abertas) e o
 * separador com a lista de participantes.
 */
public class UserStory13 {

    /** Link de um torneio de Battleships (tem um novo nome por dia). */
    private static final String URL = "https://papergames.io/en/t/eDO19IOGo";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão de aceitar cookies (opcional). */
    private final By cookiesAccept = By.cssSelector(".fc-cta-consent");
    /** Nome do torneio. */
    private final By name = By.cssSelector("h1.tvh__name");
    /** Linha com o estado do torneio. */
    private final By status = By.cssSelector(".tvh__meta");
    /** Nomes dos jogadores na tabela de participantes. */
    private final By players = By.cssSelector(".player-name");

    /**
     * Cria o Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory13(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página do torneio através do link. */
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
     * Obtém o nome do torneio.
     *
     * @return nome apresentado no cabeçalho
     */
    public String getTournamentName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(name)).getText().trim();
    }

    /**
     * Obtém o estado do torneio.
     *
     * @return texto do estado (ex.: "Registration open")
     */
    public String getStatus() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(status)).getText().trim();
    }

    /**
     * Obtém os nomes dos participantes listados.
     *
     * @return lista de nomes
     */
    public List<String> getPlayerNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(players));
        return driver.findElements(players).stream().map(e -> e.getText().trim()).toList();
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
