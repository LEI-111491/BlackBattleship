package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da página de criação de torneios de batalha naval (US10).
 * <p>
 * A página abre com o jogo Battleship pré-selecionado através do parâmetro
 * {@code game=Battleships} no URL. Esta classe só tem localizadores e operações
 * sobre a página; as asserções ficam em {@code UserStory10Test}.
 */
public class UserStory10 {

    /** URL da página de criação de torneios, já filtrada para Battleships. */
    private static final String URL = "https://papergames.io/en/t/create-tournament?game=Battleships";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão de aceitar cookies (opcional). */
    private final By cookiesAccept = By.cssSelector(".fc-cta-consent");
    /** Título principal da página. */
    private final By heading = By.xpath("//h1[contains(.,'Tournament creation')]");
    /** Campo com o nome do torneio. */
    private final By nameInput = By.id("tf-name");
    /** Opção de jogo atualmente selecionada (radio) no grupo "Game". */
    private final By selectedGame = By.cssSelector("label.choice--selected input.choice__input[name='choice-group-0']");
    /** Botão final do formulário. */
    private final By createButton = By.cssSelector(".tf__cta-btn");

    /**
     * Cria o Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory10(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página de criação de torneios de Battleships. */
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
     * Verifica se o título "Tournament creation" está visível.
     *
     * @return {@code true} se o título estiver visível
     */
    public boolean isHeadingVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(heading)).isDisplayed();
    }

    /**
     * Obtém o valor do jogo selecionado no formulário.
     *
     * @return identificador do jogo selecionado (ex.: "Battleships")
     */
    public String getSelectedGame() {
        wait.until(ExpectedConditions.presenceOfElementLocated(selectedGame));
        return driver.findElement(selectedGame).getAttribute("value");
    }

    /**
     * Verifica se o formulário tem o campo do nome do torneio.
     *
     * @return {@code true} se o campo estiver visível
     */
    public boolean isNameFieldVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).isDisplayed();
    }

    /**
     * Obtém o texto do botão que submete o formulário.
     *
     * @return texto do botão (ex.: "Create and share")
     */
    public String getCreateButtonText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(createButton)).getText().trim();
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
