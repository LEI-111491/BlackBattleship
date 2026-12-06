package iscteiul.ista.blackbattleship.torneios.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Página-objeto da página de um torneio do papergames.io, aberta a partir do link do torneio.
 */
public class PaginaTorneio {

    /** Link de um torneio de Battleships (o nome do torneio inclui a data, por isso muda todos os dias). */
    public static final String URL = "https://papergames.io/en/t/eDO19IOGo";

    /** Botão "Consent" do aviso de cookies. */
    @FindBy(css = ".fc-cta-consent")
    private SelenideElement botaoCookies;

    /** Nome do torneio. */
    @FindBy(css = "h1.tvh__name")
    private SelenideElement nome;

    /** Estado do torneio (por exemplo, "Registration open"). */
    @FindBy(css = ".tvh__meta")
    private SelenideElement estado;

    /** Nomes dos jogadores na tabela de participantes. */
    @FindBy(css = ".player-name")
    private ElementsCollection participantes;

    /**
     * Abre a página do torneio através do link.
     *
     * @return a página, com os elementos inicializados
     */
    @Step("Abrir o link do torneio")
    public static PaginaTorneio abrir() {
        return Selenide.open(URL, PaginaTorneio.class);
    }

    /**
     * Aceita os cookies, se o aviso aparecer.
     *
     * @return esta página, para encadear ações
     */
    @Step("Aceitar os cookies do site")
    public PaginaTorneio aceitarCookies() {
        try {
            botaoCookies.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (UIAssertionError semAviso) {
            // sem aviso de cookies: nada a fazer
        }
        return this;
    }

    /** @return o nome do torneio */
    public SelenideElement nome() {
        return nome;
    }

    /** @return o estado do torneio */
    public SelenideElement estado() {
        return estado;
    }

    /** @return os participantes listados */
    public ElementsCollection participantes() {
        return participantes;
    }
}
