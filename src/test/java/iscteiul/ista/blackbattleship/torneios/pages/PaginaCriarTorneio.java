package iscteiul.ista.blackbattleship.torneios.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Página-objeto (Page Object Model) do formulário de criação de torneios do papergames.io.
 * <p>
 * Os elementos são inicializados pelo Page Factory do Selenide ({@link Selenide#open(String, Class)}),
 * a partir das anotações {@link FindBy}. Nenhum método submete o formulário, para não criar torneios reais.
 */
public class PaginaCriarTorneio {

    /** Endereço da página de criação, com o jogo Battleships pré-selecionado. */
    public static final String URL_BATTLESHIPS = "https://papergames.io/en/t/create-tournament?game=Battleships";

    /** Endereço da página de criação, sem jogo pré-selecionado. */
    public static final String URL_GERAL = "https://papergames.io/en/t/create-tournament";

    /** Botão "Consent" do aviso de cookies. */
    @FindBy(css = ".fc-cta-consent")
    private SelenideElement botaoCookies;

    /** Título principal da página. */
    @FindBy(css = "h1")
    private SelenideElement titulo;

    /** Campo com o nome do torneio. */
    @FindBy(id = "tf-name")
    private SelenideElement campoNome;

    /** Botão "+ More games", que mostra todos os jogos. */
    @FindBy(css = ".tf__more-games")
    private SelenideElement botaoMaisJogos;

    /** Opção do jogo Battleship (o label que envolve o radio). */
    @FindBy(xpath = "//input[@name='choice-group-0' and @value='Battleships']/parent::label")
    private SelenideElement opcaoBattleship;

    /** Radio do jogo atualmente selecionado. */
    @FindBy(css = "label.choice--selected input.choice__input[name='choice-group-0']")
    private SelenideElement jogoSelecionado;

    /** Primeira sugestão de nome. */
    @FindBy(css = ".tf__suggestion")
    private SelenideElement primeiraSugestao;

    /** Cartão de pré-visualização do torneio. */
    @FindBy(css = ".tf__preview")
    private SelenideElement preVisualizacao;

    /** Botão que cria e partilha o torneio. */
    @FindBy(css = ".tf__cta-btn")
    private SelenideElement botaoCriar;

    /**
     * Abre a página de criação de torneios.
     *
     * @param url endereço a abrir ({@link #URL_BATTLESHIPS} ou {@link #URL_GERAL})
     * @return a página, com os elementos inicializados
     */
    @Step("Abrir a página de criação de torneios")
    public static PaginaCriarTorneio abrir(String url) {
        return Selenide.open(url, PaginaCriarTorneio.class);
    }

    /**
     * Aceita os cookies, se o aviso aparecer.
     *
     * @return esta página, para encadear ações
     */
    @Step("Aceitar os cookies do site")
    public PaginaCriarTorneio aceitarCookies() {
        try {
            botaoCookies.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (UIAssertionError semAviso) {
            // sem aviso de cookies: nada a fazer
        }
        return this;
    }

    /**
     * Escolhe o jogo Battleship na lista de jogos.
     *
     * @return esta página, para encadear ações
     */
    @Step("Escolher o jogo Battleship")
    public PaginaCriarTorneio escolherBattleship() {
        botaoMaisJogos.shouldBe(visible).click();
        opcaoBattleship.shouldBe(visible).click();
        return this;
    }

    /**
     * Escreve o nome do torneio.
     *
     * @param nome nome pretendido
     * @return esta página, para encadear ações
     */
    @Step("Escrever o nome do torneio: {nome}")
    public PaginaCriarTorneio escreverNome(String nome) {
        campoNome.shouldBe(visible).setValue(nome);
        return this;
    }

    /**
     * Clica na primeira sugestão de nome.
     *
     * @return esta página, para encadear ações
     */
    @Step("Clicar na primeira sugestão de nome")
    public PaginaCriarTorneio clicarPrimeiraSugestao() {
        primeiraSugestao.shouldBe(visible).click();
        return this;
    }

    /** @return o título da página */
    public SelenideElement titulo() {
        return titulo;
    }

    /** @return o campo do nome do torneio */
    public SelenideElement campoNome() {
        return campoNome;
    }

    /** @return o radio do jogo selecionado */
    public SelenideElement jogoSelecionado() {
        return jogoSelecionado;
    }

    /** @return o cartão de pré-visualização */
    public SelenideElement preVisualizacao() {
        return preVisualizacao;
    }

    /** @return o botão de criar o torneio */
    public SelenideElement botaoCriar() {
        return botaoCriar;
    }
}
