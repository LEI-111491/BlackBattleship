package iscteiul.ista.blackbattleship;// package ...;  // acrescentar o package do projeto, se existir (IntelliJ: Move Class)

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class da página de moedas virtuais da loja (US15).
 * <p>
 * A página é pública e mostra vários pacotes de moedas, cada um com um botão
 * "Get for USD X". Esta classe contém apenas localizadores e operações sobre a
 * página; as asserções ficam na classe {@code UserStory15Test}.
 */
public class UserStory15 {

    /** URL da página de moedas virtuais. */
    private static final String URL = "https://papergames.io/en/shop/virtual-coins";

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores provisórios: confirmar com o Inspect Element / Selenium IDE
    /** Botão de aceitar cookies (opcional). */
    private final By cookiesAccept = By.cssSelector(".fc-cta-consent");
    /** Breadcrumb da loja (Shop > Coins), localizador gravado no Selenium IDE. */
    private final By breadcrumbCoins = By.cssSelector(".xng-breadcrumb-trail");
    /** Botões de compra dos pacotes ("Get for USD X"). */
    private final By buyButtons =
            By.xpath("//*[self::button or self::a][starts-with(normalize-space(),'Get for USD')]");

    /**
     * Cria o Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory15(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a página de moedas virtuais. */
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
     * Verifica se o breadcrumb "Coins" está visível.
     *
     * @return {@code true} se o breadcrumb estiver visível
     */
    public boolean isBreadcrumbVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumbCoins)).isDisplayed();
    }

    /**
     * Obtém os textos dos botões de compra dos pacotes de moedas.
     *
     * @return lista de textos (ex.: "Get for USD 1")
     */
    public List<String> getBuyButtonTexts() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(buyButtons));
        pause(800);
        return driver.findElements(buyButtons).stream()
                .map(e -> e.getText().trim())
                .toList();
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
