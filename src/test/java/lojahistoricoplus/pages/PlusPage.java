package lojahistoricoplus.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object (Selenide + Page Factory) da página de preços da subscrição Plus (US18).
 * <p>
 * A página é pública: mostra o título "Plus", a linha de preços (anual e
 * mensal) e o botão "Get Plus". O botão nunca é clicado, para não avançar para
 * o pagamento. Instanciar com {@code open(PlusPage.URL, PlusPage.class)}.
 */
public class PlusPage {

    /** URL da página de preços do Plus. */
    public static final String URL = "https://papergames.io/en/pricing/plus";

    // Localizadores provisórios: confirmar com o Inspect Element / Selenium IDE
    /** Botão de aceitar cookies (opcional). */
    @FindBy(css = ".fc-cta-consent")
    private SelenideElement botaoCookies;

    /** Título "Plus" no topo da página. */
    @FindBy(xpath = "//*[self::h1 or self::h2 or self::h3 or self::span or self::p][normalize-space()='Plus']")
    private SelenideElement titulo;

    /** Linha de preços (ex.: "$69 a year, or $9.95 a month"): o elemento mais interno que a contém. */
    @FindBy(xpath = "//*[contains(normalize-space(),'a year') and contains(normalize-space(),'a month')"
            + " and not(*[contains(normalize-space(),'a year')])]")
    private SelenideElement linhaPrecos;

    /** Botão de subscrição "Get Plus". */
    @FindBy(xpath = "//*[self::button or self::a][normalize-space()='Get Plus']")
    private SelenideElement botaoGetPlus;

    /**
     * Aceita o banner de cookies, se este aparecer (espera até 5 segundos).
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Aceitar cookies (se o banner aparecer)")
    public PlusPage aceitarCookies() {
        try {
            botaoCookies.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (AssertionError e) {
            // Banner ausente: nada a fazer
        }
        return this;
    }

    /**
     * Verifica que o URL é o da página de preços do Plus.
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar que o URL é o da página do Plus")
    public PlusPage verificarUrl() {
        webdriver().shouldHave(urlContaining("pricing/plus"));
        return this;
    }

    /**
     * Verifica que o título "Plus" está visível.
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar o título 'Plus'")
    public PlusPage verificarTitulo() {
        titulo.shouldBe(visible);
        return this;
    }

    /**
     * Verifica que a linha de preços mostra um valor em dólares, anual e mensal.
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar os preços anual e mensal")
    public PlusPage verificarPrecos() {
        linhaPrecos.shouldBe(visible).shouldHave(text("$"), text("a year"), text("a month"));
        return this;
    }

    /**
     * Verifica que o botão "Get Plus" está visível (sem clicar nele).
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar que o botão 'Get Plus' está visível")
    public PlusPage verificarBotaoGetPlus() {
        botaoGetPlus.shouldBe(visible);
        return this;
    }
}