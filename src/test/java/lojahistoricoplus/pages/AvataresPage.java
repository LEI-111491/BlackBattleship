package lojahistoricoplus.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object (Selenide + Page Factory) da loja de avatares (US16).
 * <p>
 * A página é pública: mostra o breadcrumb "Shop > Monsters", os separadores
 * Premium, Veteran e Owned e uma grelha de avatares com preço em moedas.
 * Instanciar com {@code open(AvataresPage.URL, AvataresPage.class)}.
 */
public class AvataresPage {

    /** URL da loja de avatares. */
    public static final String URL = "https://papergames.io/en/shop/avatars";

    // Localizadores provisórios: confirmar com o Inspect Element / Selenium IDE
    /** Botão de aceitar cookies (opcional). */
    @FindBy(css = ".fc-cta-consent")
    private SelenideElement botaoCookies;

    /** Breadcrumb da loja (Shop > Monsters). */
    @FindBy(css = ".xng-breadcrumb-trail")
    private SelenideElement breadcrumb;

    /** Separador Premium. */
    @FindBy(xpath = "//*[normalize-space()='Premium']")
    private SelenideElement separadorPremium;

    /** Separador Veteran. */
    @FindBy(xpath = "//*[normalize-space()='Veteran']")
    private SelenideElement separadorVeteran;

    /** Separador Owned (ex.: "Owned (0/49)"). */
    @FindBy(xpath = "//*[starts-with(normalize-space(),'Owned')]")
    private SelenideElement separadorOwned;

    /** Botões de preço dos avatares: botões cujo texto é só um número (ex.: "990"). */
    @FindBy(xpath = "//button[normalize-space()!='' and translate(normalize-space(),'0123456789','')='']")
    private ElementsCollection botoesPreco;

    /**
     * Aceita o banner de cookies, se este aparecer (espera até 5 segundos).
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Aceitar cookies (se o banner aparecer)")
    public AvataresPage aceitarCookies() {
        try {
            botaoCookies.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (AssertionError e) {
            // Banner ausente: nada a fazer
        }
        return this;
    }

    /**
     * Verifica que o URL é o da loja.
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar que o URL é o da loja")
    public AvataresPage verificarUrl() {
        webdriver().shouldHave(urlContaining("shop"));
        return this;
    }

    /**
     * Verifica que o breadcrumb mostra "Monsters".
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar o breadcrumb 'Monsters'")
    public AvataresPage verificarBreadcrumb() {
        breadcrumb.shouldBe(visible).shouldHave(text("Monsters"));
        return this;
    }

    /**
     * Verifica que os separadores Premium, Veteran e Owned estão visíveis.
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar os separadores Premium, Veteran e Owned")
    public AvataresPage verificarSeparadores() {
        separadorPremium.shouldBe(visible);
        separadorVeteran.shouldBe(visible);
        separadorOwned.shouldBe(visible);
        return this;
    }

    /**
     * Verifica que existem pelo menos {@code minimo} avatares com preço.
     *
     * @param minimo número mínimo de avatares esperados
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar que existem pelo menos {minimo} avatares")
    public AvataresPage verificarAvatares(int minimo) {
        botoesPreco.shouldHave(sizeGreaterThanOrEqual(minimo));
        return this;
    }
}