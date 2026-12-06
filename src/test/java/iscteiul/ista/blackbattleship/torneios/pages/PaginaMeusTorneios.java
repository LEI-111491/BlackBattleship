package iscteiul.ista.blackbattleship.torneios.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Página-objeto da página "My tournaments" do papergames.io.
 * <p>
 * Sem sessão iniciada, a página mostra um aviso de que é preciso autenticação em vez da lista de torneios.
 */
public class PaginaMeusTorneios {

    /** Endereço da página. */
    public static final String URL = "https://papergames.io/en/t/my-tournaments";

    /** Botão "Consent" do aviso de cookies. */
    @FindBy(css = ".fc-cta-consent")
    private SelenideElement botaoCookies;

    /** Aviso de que o utilizador não está autenticado. */
    @FindBy(xpath = "//h1[contains(.,'not authenticated')]")
    private SelenideElement avisoNaoAutenticado;

    /** Botão de login do cabeçalho. */
    @FindBy(xpath = "//button[contains(.,'Login')]")
    private SelenideElement botaoLogin;

    /**
     * Abre a página dos meus torneios.
     *
     * @return a página, com os elementos inicializados
     */
    @Step("Abrir a página dos meus torneios")
    public static PaginaMeusTorneios abrir() {
        return Selenide.open(URL, PaginaMeusTorneios.class);
    }

    /**
     * Aceita os cookies, se o aviso aparecer.
     *
     * @return esta página, para encadear ações
     */
    @Step("Aceitar os cookies do site")
    public PaginaMeusTorneios aceitarCookies() {
        try {
            botaoCookies.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (UIAssertionError semAviso) {
            // sem aviso de cookies: nada a fazer
        }
        return this;
    }

    /** @return o aviso de que não há sessão iniciada */
    public SelenideElement avisoNaoAutenticado() {
        return avisoNaoAutenticado;
    }

    /** @return o botão de login */
    public SelenideElement botaoLogin() {
        return botaoLogin;
    }
}
