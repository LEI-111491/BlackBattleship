package iscteiul.ista.blackbattleship.navegacaoemultiplayer.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;

/**
 * Página-objeto (Page Object Model) da página inicial da plataforma papergames.io ({@code /en/}),
 * contendo a lista de jogos disponíveis e a ligação para o jogo Battleship.
 * <p>
 * Os elementos são inicializados pelo Page Factory do Selenide ({@link Selenide#open(String, Class)}).
 */
public class PaginaPlataforma {

    /** Endereço da página inicial da plataforma. */
    public static final String URL = "https://papergames.io/en/";

    /** Botão "Consent" do aviso de cookies. */
    @FindBy(css = "button.fc-cta-consent")
    private SelenideElement botaoCookies;

    /** Sobreposição modal do banner de cookies. */
    @FindBy(css = ".fc-dialog-overlay")
    private SelenideElement overlayCookies;

    /** Cartões de jogos apresentados na lista principal da plataforma. */
    @FindBy(css = "div.game-item")
    private ElementsCollection listaJogos;

    /** Ligação para o jogo Battleship na lista de jogos. */
    @FindBy(css = "div.game-item a[href*='/battleship']")
    private SelenideElement linkBattleship;

    /**
     * Abre a página inicial da plataforma papergames.io.
     *
     * @return instância inicializada de {@link PaginaPlataforma}.
     */
    @Step("Abrir a página inicial do papergames.io")
    public static PaginaPlataforma abrir() {
        return Selenide.open(URL, PaginaPlataforma.class);
    }

    /**
     * Aceita o aviso de cookies caso seja apresentado ao carregar a página.
     *
     * @return esta página, para encadear ações.
     */
    @Step("Aceitar aviso de cookies se visível")
    public PaginaPlataforma aceitarCookies() {
        try {
            botaoCookies.shouldBe(visible, Duration.ofSeconds(4)).click();
            overlayCookies.should(disappear, Duration.ofSeconds(4));
        } catch (UIAssertionError ignored) {
            // O banner de cookies pode não aparecer nesta sessão.
        }
        return this;
    }

    /**
     * Devolve a coleção de cartões de jogos visíveis na página inicial.
     *
     * @return coleção de elementos {@code div.game-item}.
     */
    public ElementsCollection listaJogos() {
        return listaJogos;
    }

    /**
     * Clica no cartão do jogo Battleship na lista de jogos e navega para a página do jogo.
     *
     * @return instância inicializada de {@link PaginaBattleship}.
     */
    @Step("Selecionar o jogo Battleship na lista de jogos")
    public PaginaBattleship abrirBattleship() {
        aceitarCookiesSeSurgir();
        linkBattleship.shouldBe(visible).scrollIntoView("{block: 'center'}").click();
        return Selenide.page(PaginaBattleship.class);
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
