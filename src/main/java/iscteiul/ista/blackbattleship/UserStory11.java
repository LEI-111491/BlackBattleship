package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class do formulário de criação de torneios (US11): escolha do
 * jogo e preenchimento das definições (nome do torneio).
 * <p>
 * Não é submetido nenhum formulário, para não criar torneios reais no site.
 */
public class UserStory11 {

    /** URL da página de criação de torneios (sem jogo pré-selecionado). */
    private static final String URL = "https://papergames.io/en/t/create-tournament";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão de aceitar cookies (opcional). */
    private final By cookiesAccept = By.cssSelector(".fc-cta-consent");
    /** Campo com o nome do torneio. */
    private final By nameInput = By.id("tf-name");
    /** Botão "+ More games", que mostra todos os jogos disponíveis. */
    private final By moreGames = By.cssSelector(".tf__more-games");
    /** Opção do jogo Battleship (label que envolve o radio). */
    private final By battleshipOption = By.xpath("//input[@name='choice-group-0' and @value='Battleships']/parent::label");
    /** Opção de jogo atualmente selecionada. */
    private final By selectedGame = By.cssSelector("label.choice--selected input.choice__input[name='choice-group-0']");
    /** Primeira sugestão de nome. */
    private final By firstSuggestion = By.cssSelector(".tf__suggestion");
    /** Cartão de pré-visualização do torneio. */
    private final By preview = By.cssSelector(".tf__preview");

    /**
     * Cria o Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página de criação de torneios. */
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

    /** Escolhe o jogo Battleship na lista de jogos (abre "+ More games" se for preciso). */
    public void selectBattleship() {
        wait.until(ExpectedConditions.elementToBeClickable(moreGames)).click();
        pause(800);
        wait.until(ExpectedConditions.elementToBeClickable(battleshipOption)).click();
        pause(800);
    }

    /**
     * Escreve o nome do torneio no formulário.
     *
     * @param name nome pretendido
     */
    public void typeName(String name) {
        var input = wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        input.clear();
        input.sendKeys(name);
        pause(800);
    }

    /** Clica na primeira sugestão de nome apresentada pelo formulário. */
    public void clickFirstSuggestion() {
        wait.until(ExpectedConditions.elementToBeClickable(firstSuggestion)).click();
        pause(800);
    }

    /**
     * Obtém o nome atualmente escrito no campo.
     *
     * @return valor do campo do nome
     */
    public String getNameValue() {
        return driver.findElement(nameInput).getAttribute("value");
    }

    /**
     * Obtém o valor do jogo selecionado.
     *
     * @return identificador do jogo (ex.: "Battleships")
     */
    public String getSelectedGame() {
        return driver.findElement(selectedGame).getAttribute("value");
    }

    /**
     * Obtém o texto do cartão de pré-visualização do torneio.
     *
     * @return texto da pré-visualização
     */
    public String getPreviewText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(preview)).getText();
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
