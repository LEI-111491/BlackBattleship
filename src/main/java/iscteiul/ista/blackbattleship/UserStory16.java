package iscteiul.ista.blackbattleship;// package ...;  // acrescentar o package do projeto, se existir (IntelliJ: Move Class)

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da loja de avatares (US16).
 * <p>
 * A página é pública: mostra o breadcrumb "Shop > Monsters", os separadores
 * Premium, Veteran e Owned e uma grelha de avatares, cada um com um botão de
 * preço em moedas. Esta classe contém apenas localizadores e operações sobre a
 * página; as asserções ficam na classe {@code UserStory16Test}.
 */
public class UserStory16 {

    /** URL da loja de avatares. */
    private static final String URL = "https://papergames.io/en/shop/avatars";

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores provisórios: confirmar com o Inspect Element / Selenium IDE
    /** Botão de aceitar cookies (opcional). */
    private final By cookiesAccept = By.cssSelector(".fc-cta-consent");
    /** Breadcrumb da loja (Shop > Monsters). */
    private final By breadcrumb = By.cssSelector(".xng-breadcrumb-trail");
    /** Separador Premium. */
    private final By premiumTab = By.xpath("//*[normalize-space()='Premium']");
    /** Separador Veteran. */
    private final By veteranTab = By.xpath("//*[normalize-space()='Veteran']");
    /** Separador Owned (ex.: "Owned (0/49)"). */
    private final By ownedTab = By.xpath("//*[starts-with(normalize-space(),'Owned')]");
    /** Botões de preço dos avatares: botões cujo texto é só um número (ex.: "990"). */
    private final By priceButtons = By.xpath(
            "//button[normalize-space()!='' and translate(normalize-space(),'0123456789','')='']");

    /**
     * Cria o Page Object.
     *
     * @param driver instância do WebDriver já inicializada
     */
    public UserStory16(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /** Abre a loja de avatares. */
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
     * Obtém o texto do breadcrumb da loja.
     *
     * @return texto do breadcrumb (ex.: "Shop Monsters")
     */
    public String getBreadcrumbText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumb)).getText();
    }

    /**
     * Verifica se os separadores Premium, Veteran e Owned estão visíveis.
     *
     * @return {@code true} se os três separadores estiverem visíveis
     */
    public boolean areTabsVisible() {
        boolean premium = wait.until(ExpectedConditions.visibilityOfElementLocated(premiumTab)).isDisplayed();
        boolean veteran = wait.until(ExpectedConditions.visibilityOfElementLocated(veteranTab)).isDisplayed();
        boolean owned = wait.until(ExpectedConditions.visibilityOfElementLocated(ownedTab)).isDisplayed();
        return premium && veteran && owned;
    }

    /**
     * Conta os avatares apresentados (um botão de preço por avatar).
     *
     * @return número de avatares com preço
     */
    public int getAvatarCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(priceButtons));
        pause(800);
        return driver.findElements(priceButtons).size();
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
