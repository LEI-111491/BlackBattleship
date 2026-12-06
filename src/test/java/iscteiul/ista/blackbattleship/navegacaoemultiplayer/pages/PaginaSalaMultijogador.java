package iscteiul.ista.blackbattleship.navegacaoemultiplayer.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Página-objeto (Page Object Model) para os ecrãs de sala privada de convite ({@code /en/r/...})
 * e fila/emparelhamento online ({@code /en/q/...} ou {@code /en/r/...}).
 * <p>
 * Os elementos são inicializados pelo Page Factory do Selenide ({@link Selenide#page(Class)}).
 */
public class PaginaSalaMultijogador {

    /** Botão "Consent" do aviso de cookies, caso surja tardiamente. */
    @FindBy(css = "button.fc-cta-consent")
    private SelenideElement botaoCookies;

    /** Sobreposição modal do banner de cookies. */
    @FindBy(css = ".fc-dialog-overlay")
    private SelenideElement overlayCookies;

    /** Componente que envolve o ecrã de convite para jogar com um amigo. */
    @FindBy(css = "app-invite-friend")
    private SelenideElement componenteConvite;

    /** Caixa clicável que exibe o URL de convite e permite copiá-lo. */
    @FindBy(css = "app-copy-text .copy-text")
    private SelenideElement caixaLinkConvite;

    /** Painel superior com os jogadores da sala quando há emparelhamento. */
    @FindBy(css = "app-room-players")
    private SelenideElement painelJogadoresSala;

    /** Botão para abandonar a sala ou abortar uma partida. */
    @FindBy(xpath = "//button[contains(.,'Leave room') or contains(.,'Abort game')]")
    private SelenideElement botaoSair;

    /**
     * Aguarda a criação da sala privada e devolve o link de convite gerado.
     *
     * @return URL de convite apresentado na sala.
     */
    @Step("Aguardar e obter o link de convite gerado")
    public String aguardarLinkConvite() {
        Selenide.webdriver().shouldHave(urlContaining("/en/r/"));
        return caixaLinkConvite.shouldBe(visible).getText().trim();
    }

    /**
     * Devolve o componente principal da área de convite.
     *
     * @return elemento {@code app-invite-friend}.
     */
    public SelenideElement componenteConvite() {
        return componenteConvite;
    }

    /**
     * Devolve o elemento que contém o link de convite copiável.
     *
     * @return elemento {@code app-copy-text .copy-text}.
     */
    public SelenideElement caixaLinkConvite() {
        return caixaLinkConvite;
    }

    /**
     * Clica no link de convite para o copiar para a área de transferência.
     *
     * @return esta página, para encadear ações.
     */
    @Step("Copiar o link de convite")
    public PaginaSalaMultijogador copiarLinkConvite() {
        aceitarCookiesSeSurgir();
        caixaLinkConvite.shouldBe(visible).click();
        return this;
    }

    /**
     * Aguarda que o jogo entre na fila de procura de adversário ({@code /en/q/})
     * ou emparelhe numa sala com jogadores ({@code /en/r/}).
     *
     * @return esta página, para encadear ações.
     */
    @Step("Aguardar entrada na fila de procura ou sala online")
    public PaginaSalaMultijogador aguardarFilaOuSalaOnline() {
        Selenide.Wait()
                .withTimeout(Duration.ofSeconds(15))
                .until(driver -> {
                    String url = driver.getCurrentUrl();
                    return url.contains("/en/q/") || url.contains("/en/r/");
                });
        if (urlAtual().contains("/en/r/")) {
            painelJogadoresSala.shouldBe(visible);
        }
        return this;
    }

    /**
     * Verifica se o browser se encontra na fila de espera ({@code /en/q/})
     * ou numa sala com jogadores emparelhados ({@code /en/r/}).
     *
     * @return {@code true} se o estado multijogador estiver ativo.
     */
    public boolean estaNaFilaOuEmSala() {
        String url = urlAtual();
        if (url.contains("/en/q/")) {
            return true;
        }
        return url.contains("/en/r/") && painelJogadoresSala.is(visible);
    }

    /**
     * Devolve o URL atual no browser.
     *
     * @return URL atual.
     */
    public String urlAtual() {
        return WebDriverRunner.url();
    }

    /**
     * Abandona a sala ou aborta a partida caso o botão correspondente esteja disponível.
     */
    @Step("Abandonar a sala se aplicável")
    public void sairSePossivel() {
        try {
            aceitarCookiesSeSurgir();
            if (botaoSair.is(visible)) {
                botaoSair.click();
            }
        } catch (UIAssertionError ignored) {
            // Não existe botão ativo para sair nesta página.
        }
    }

    private void aceitarCookiesSeSurgir() {
        try {
            if (botaoCookies.is(visible)) {
                botaoCookies.click();
                overlayCookies.should(disappear, Duration.ofSeconds(4));
            }
        } catch (UIAssertionError ignored) {
            // Ignora se o aviso desaparecer durante a verificação.
        }
    }
}
