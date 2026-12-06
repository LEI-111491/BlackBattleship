package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class para a US19: navegar da página inicial ({@code https://papergames.io/en/})
 * para o jogo Battleship através da lista de jogos.
 */
public class UserStory19 {

    private static final String HOME_URL = "https://papergames.io/en/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieConsentButton = By.cssSelector("button.fc-cta-consent");
    private final By gameItems = By.cssSelector("div.game-item");
    private final By battleshipGameLink = By.cssSelector("div.game-item a[href*='/battleship']");
    private final By battleshipPageHeading = By.cssSelector("h1.area-title");

    /**
     * Construtor da página inicial para navegação até ao jogo Battleship.
     *
     * @param driver instância do {@link WebDriver} utilizada nos testes.
     */
    public UserStory19(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    /**
     * Abre a página inicial da plataforma e aceita o aviso de cookies se presente.
     */
    public void openHomePage() {
        driver.get(HOME_URL);
        dismissCookiesIfPresent();
        pause(500);
    }

    /**
     * Verifica se a lista de jogos está visível na página inicial.
     *
     * @return {@code true} se houver cartões de jogos visíveis na página inicial.
     */
    public boolean isGamesListVisible() {
        List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(gameItems));
        return !items.isEmpty();
    }

    /**
     * Devolve o número de jogos apresentados na lista da página inicial.
     *
     * @return quantidade de elementos {@code div.game-item} visíveis.
     */
    public int getAvailableGamesCount() {
        return driver.findElements(gameItems).size();
    }

    /**
     * Clica no cartão do jogo Battleship na lista de jogos e aguarda o carregamento da página do jogo.
     */
    public void clickBattleshipFromGamesList() {
        dismissCookiesIfPresentImmediate();
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(battleshipGameLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", link);
        pause(400);
        link.click();
        wait.until(ExpectedConditions.urlContains("/en/battleship"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(battleshipPageHeading));
        pause(400);
    }

    /**
     * Obtém o URL atual do browser.
     *
     * @return URL atual.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Obtém o título principal exibido na página do jogo Battleship.
     *
     * @return texto do cabeçalho {@code h1.area-title}.
     */
    public String getBattleshipPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(battleshipPageHeading)).getText().trim();
    }

    private void dismissCookiesIfPresent() {
        try {
            WebElement consent = new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(cookieConsentButton));
            consent.click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".fc-dialog-overlay")));
            pause(300);
        } catch (TimeoutException ignored) {
            // O banner de cookies pode não aparecer em todas as sessões.
        }
    }

    private void dismissCookiesIfPresentImmediate() {
        try {
            for (WebElement consent : driver.findElements(cookieConsentButton)) {
                if (consent.isDisplayed() && consent.isEnabled()) {
                    consent.click();
                    new WebDriverWait(driver, Duration.ofSeconds(3))
                            .until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".fc-dialog-overlay")));
                    pause(200);
                    break;
                }
            }
        } catch (Exception ignored) {
            // Ignora caso o banner desapareça durante a verificação.
        }
    }

    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
