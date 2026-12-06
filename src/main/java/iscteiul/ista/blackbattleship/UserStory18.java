package iscteiul.ista.blackbattleship;// package ...;  // acrescentar o package do projeto, se existir (IntelliJ: Move Class)

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da página de preços da subscrição Plus (US18).
 * <p>
 * A página é pública: mostra o título "Plus", o slogan, a linha de preços
 * (anual e mensal) e o botão "Get Plus". Esta classe contém apenas
 * localizadores e operações sobre a página; as asserções ficam na classe
 * {@code UserStory18Test}.
 */
public class UserStory18 {

    /** URL da página de preços do Plus. */
    private static final String URL = "https://papergames.io/en/pricing/plus";

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores provisórios: confirmar com o Inspect Element / Selenium IDE
    /** Botão de aceitar cookies (opcional). */
    private final By cookiesAccept = By.cssSelector(".fc-cta-consent");
    /** Título "Plus" no topo da página. */
    private final By title = By.xpath("//*[self::h1 or self::h2 or self::h3 or self::span or self::p]"
            + "[normalize-space()='Plus']");
    /** Linha de preços (ex.: "$69 a year, or $9.95 a month"): o elemento mais interno que a contém. */
    private final By priceLine = By.xpath(
            "//*[contains(normalize-space(),'a year') and contains(normalize-space(),'a month')"
                    + " and not(*[contains(normalize-space(),'a year')])]");
    /** Botão de subscrição "Get Plus". */
    private final By getPlusButton = By.xpath(
            "//*[self::button or self::a][normalize-space()='Get Plus']");

    /**
     * Cria o Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory18(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página de preços do Plus. */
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
            // Banner ausente: nada a fazer
        }
    }

    /**
     * Verifica se o título "Plus" está visível.
     *
     * @return {@code true} se o título estiver visível
     */
    public boolean isTitleVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).isDisplayed();
    }

    /**
     * Obtém o texto da linha de preços.
     *
     * @return texto com os preços anual e mensal (ex.: "$69 a year, or $9.95 a month")
     */
    public String getPriceText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(priceLine)).getText();
    }

    /**
     * Verifica se o botão "Get Plus" está visível. O botão não é clicado, para
     * não avançar para o pagamento ou para o login.
     *
     * @return {@code true} se o botão estiver visível
     */
    public boolean isGetPlusButtonVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(getPlusButton)).isDisplayed();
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
