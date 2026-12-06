package lojahistoricoplus.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object (Selenide + Page Factory) da loja de moedas virtuais (US15).
 * <p>
 * A página é pública e mostra pacotes de moedas, cada um com um botão
 * "Get for USD X". Instanciar com {@code open(MoedasPage.URL, MoedasPage.class)}.
 */
public class MoedasPage {

    /** URL da página de moedas virtuais. */
    public static final String URL = "https://papergames.io/en/shop/virtual-coins";

    // Localizadores provisórios: confirmar com o Inspect Element / Selenium IDE
    /** Botão de aceitar cookies (opcional). */
    @FindBy(css = ".fc-cta-consent")
    private SelenideElement botaoCookies;

    /** Breadcrumb da loja (Shop > Coins). */
    @FindBy(css = ".xng-breadcrumb-trail")
    private SelenideElement breadcrumb;

    /** Botões de compra dos pacotes ("Get for USD X"). */
    @FindBy(xpath = "//*[self::button or self::a][starts-with(normalize-space(),'Get for USD')]")
    private ElementsCollection botoesCompra;

    /**
     * Aceita o banner de cookies, se este aparecer (espera até 5 segundos).
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Aceitar cookies (se o banner aparecer)")
    public MoedasPage aceitarCookies() {
        try {
            botaoCookies.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (AssertionError e) {
            // Banner ausente: nada a fazer
        }
        return this;
    }

    /**
     * Verifica que o URL é o da loja de moedas virtuais.
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar que o URL é o da loja de moedas virtuais")
    public MoedasPage verificarUrl() {
        webdriver().shouldHave(urlContaining("shop/virtual-coins"));
        return this;
    }

    /**
     * Verifica que o breadcrumb mostra "Coins".
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar o breadcrumb 'Coins'")
    public MoedasPage verificarBreadcrumb() {
        breadcrumb.shouldBe(visible).shouldHave(text("Coins"));
        return this;
    }

    /**
     * Verifica que existem pelo menos {@code minimo} pacotes e que cada botão
     * tem o formato "Get for USD N".
     *
     * @param minimo número mínimo de pacotes esperados
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar que existem pelo menos {minimo} pacotes com preço")
    public MoedasPage verificarPacotesComPreco(int minimo) {
        botoesCompra.shouldHave(sizeGreaterThanOrEqual(minimo));
        botoesCompra.forEach(botao -> botao.shouldHave(matchText("^Get for USD \\d+$")));
        return this;
    }
}