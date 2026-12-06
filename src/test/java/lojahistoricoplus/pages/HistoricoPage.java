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
 * Page Object (Selenide + Page Factory) da página de histórico de partidas de
 * Battleships (US14).
 * <p>
 * Sem autenticação, a página mostra a mensagem "You are not authenticated" e o
 * botão "Login" na barra lateral. Os elementos são declarados com
 * {@code @FindBy}; o Selenide espera automaticamente por eles.
 * Instanciar com {@code open(HistoricoPage.URL, HistoricoPage.class)}.
 */
public class HistoricoPage {

    /** URL da página de histórico, filtrada por Battleships. */
    public static final String URL =
            "https://papergames.io/en/match-history?gameType=Battleships";

    // Localizadores provisórios: confirmar com o Inspect Element / Selenium IDE
    /** Botão de aceitar cookies (opcional). */
    @FindBy(css = ".fc-cta-consent")
    private SelenideElement botaoCookies;

    /** Mensagem de não autenticado. */
    @FindBy(xpath = "//*[contains(text(),'not authenticated')]")
    private SelenideElement mensagemNaoAutenticado;

    /** Botão de login na barra lateral. */
    @FindBy(xpath = "//button[normalize-space()='Login']")
    private SelenideElement botaoLogin;

    /**
     * Aceita o banner de cookies, se este aparecer (espera até 5 segundos).
     * Não falha se o banner estiver ausente.
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Aceitar cookies (se o banner aparecer)")
    public HistoricoPage aceitarCookies() {
        try {
            botaoCookies.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (AssertionError e) {
            // Banner ausente: nada a fazer
        }
        return this;
    }

    /**
     * Verifica que o URL atual é o da página de histórico de Battleships.
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar que o URL é o do histórico de Battleships")
    public HistoricoPage verificarUrl() {
        webdriver().shouldHave(urlContaining("match-history"));
        webdriver().shouldHave(urlContaining("gameType=Battleships"));
        return this;
    }

    /**
     * Verifica que a mensagem de não autenticado está visível.
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar a mensagem de não autenticado")
    public HistoricoPage verificarMensagemNaoAutenticado() {
        mensagemNaoAutenticado.shouldBe(visible).shouldHave(text("not authenticated"));
        return this;
    }

    /**
     * Verifica que o botão de login está visível.
     *
     * @return esta página, para encadear chamadas
     */
    @Step("Verificar que o botão Login está visível")
    public HistoricoPage verificarBotaoLogin() {
        botaoLogin.shouldBe(visible);
        return this;
    }
}
