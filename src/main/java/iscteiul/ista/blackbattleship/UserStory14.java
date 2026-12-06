package iscteiul.ista.blackbattleship;// package ...;  // acrescentar o package do projeto, se existir (IntelliJ: Move Class)

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class da página de histórico de partidas de Battleships (US14).
 * <p>
 * Como o utilizador não está autenticado, a página mostra a mensagem
 * "You are not authenticated" e o botão "Login" na barra lateral.
 * Esta classe contém apenas localizadores e operações sobre a página;
 * as asserções ficam na classe {@code UserStory14Test}.
 */
public class UserStory14 {

    /** URL da página de histórico, filtrada por Battleships. */
    private static final String URL =
            "https://papergames.io/en/match-history?gameType=Battleships";

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores provisórios: confirmar com o Inspect Element / Selenium IDE
    /** Botão de aceitar cookies (opcional). */
    private final By cookiesAccept = By.cssSelector("button.fc-cta-consent");
    /** Título da mensagem de não autenticado. */
    private final By notAuthTitle = By.xpath("//*[contains(normalize-space(),'not authenticated')]");
    /** Botão de login na barra lateral. */
    private final By loginButton = By.xpath("//button[normalize-space()='Login']");

    /**
     * Cria o Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory14(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página de histórico de partidas de Battleships. */
    public void open() {
        driver.get(URL);
        pause(1500);
    }

    /** Aceita o banner de cookies, se este existir. Não falha se estiver ausente. */
    public void acceptCookiesIfPresent() {
        pause(1000);
        List<WebElement> buttons = driver.findElements(cookiesAccept);
        if (!buttons.isEmpty() && buttons.get(0).isDisplayed()) {
            buttons.get(0).click();
            pause(800);
        }
    }

    /**
     * Obtém a mensagem de não autenticado apresentada na página.
     *
     * @return texto da mensagem (ex.: "You are not authenticated")
     */
    public String getNotAuthenticatedMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(notAuthTitle)).getText();
    }

    /**
     * Verifica se o botão de login está visível.
     *
     * @return {@code true} se o botão "Login" estiver visível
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
