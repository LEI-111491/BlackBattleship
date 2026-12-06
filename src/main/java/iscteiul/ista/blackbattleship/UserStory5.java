package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a US5: consultar as regras do jogo Battleship
 * na página principal ({@code https://papergames.io/en/battleship}).
 */
public class UserStory5 {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieConsentButton = By.cssSelector("button.fc-cta-consent");
    private final By rulesContainer = By.cssSelector("div.cms-content");
    private final By rulesHeading = By.xpath(
            "//div[contains(@class,'cms-content')]//h2[contains(.,'Rules of Battleship game online')]");

    /**
     * Construtor da página de regras do jogo Battleship.
     *
     * @param driver instância do {@link WebDriver} utilizada nos testes.
     */
    public UserStory5(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    /**
     * Abre a página principal do jogo Battleship e aceita o aviso de cookies caso esteja visível.
     */
    public void open() {
        driver.get(PAGE_URL);
        dismissCookiesIfPresent();
        pause(500);
    }

    /**
     * Desloca a página até à secção de instruções e regras do jogo.
     */
    public void scrollToRules() {
        WebElement heading = wait.until(ExpectedConditions.presenceOfElementLocated(rulesHeading));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", heading);
        wait.until(ExpectedConditions.visibilityOf(heading));
        pause(500);
    }

    /**
     * Verifica se o título da secção de regras está visível na página.
     *
     * @return {@code true} se o título das regras estiver visível.
     */
    public boolean isRulesHeadingVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rulesHeading)).isDisplayed();
    }

    /**
     * Obtém o texto completo da secção de regras e instruções do jogo.
     *
     * @return texto visível da área de regras.
     */
    public String getRulesText() {
        WebElement container = wait.until(ExpectedConditions.visibilityOfElementLocated(rulesContainer));
        return container.getText();
    }

    /**
     * Valida se o texto das regras inclui o objetivo do jogo e a forma de jogar.
     *
     * @return {@code true} se ambos os aspetos estiverem descritos nas regras.
     */
    public boolean hasObjectiveAndHowToPlay() {
        String text = getRulesText().toLowerCase();
        boolean hasObjective = text.contains("wins the game") || text.contains("sink the enemy fleet");
        boolean hasHowToPlay = text.contains("10x10 grid") && text.contains("take turns firing");
        return hasObjective && hasHowToPlay;
    }

    private void dismissCookiesIfPresent() {
        try {
            WebElement consent = new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(cookieConsentButton));
            consent.click();
            pause(300);
        } catch (TimeoutException ignored) {
            // O banner de cookies pode não aparecer em todas as sessões.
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
