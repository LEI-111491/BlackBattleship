package iscteiul.ista.blackbattleship.navegacaoemultiplayer.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;

/**
 * Página-objeto (Page Object Model) da página principal do jogo Battleship ({@code /en/battleship}),
 * incluindo a secção de regras/instruções, as opções de jogo multijogador e o modal de nickname.
 * <p>
 * Os elementos são inicializados pelo Page Factory do Selenide ({@link Selenide#open(String, Class)}
 * e {@link Selenide#page(Class)}).
 */
public class PaginaBattleship {

    /** Endereço da página principal do jogo Battleship. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Consent" do aviso de cookies. */
    @FindBy(css = "button.fc-cta-consent")
    private SelenideElement botaoCookies;

    /** Sobreposição modal do banner de cookies. */
    @FindBy(css = ".fc-dialog-overlay")
    private SelenideElement overlayCookies;

    /** Título principal da página do jogo Battleship. */
    @FindBy(css = "h1.area-title")
    private SelenideElement tituloPagina;

    /** Contentor das instruções, regras e guia de estratégia do jogo. */
    @FindBy(css = "div.cms-content")
    private SelenideElement seccaoRegras;

    /** Subtítulo específico das regras do jogo online. */
    @FindBy(xpath = "//div[contains(@class,'cms-content')]//h2[contains(.,'Rules of Battleship game online')]")
    private SelenideElement tituloRegras;

    /** Botão para criar uma sala privada e jogar com um amigo. */
    @FindBy(xpath = "//button[contains(.,'Play with a friend')]")
    private SelenideElement botaoJogarComAmigo;

    /** Botão para entrar numa partida online com um adversário aleatório. */
    @FindBy(xpath = "//button[contains(.,'Play online with a random player')]")
    private SelenideElement botaoJogarOnline;

    /** Campo de texto para introduzir o nickname como convidado. */
    @FindBy(css = "input[placeholder='Nickname']")
    private SelenideElement campoNickname;

    /** Botão "Continue" do modal de introdução do nickname. */
    @FindBy(xpath = "//button[normalize-space()='Continue']")
    private SelenideElement botaoContinue;

    /**
     * Abre diretamente a página principal do jogo Battleship.
     *
     * @return instância inicializada de {@link PaginaBattleship}.
     */
    @Step("Abrir a página principal do jogo Battleship")
    public static PaginaBattleship abrir() {
        return Selenide.open(URL, PaginaBattleship.class);
    }

    /**
     * Aceita o aviso de cookies caso seja apresentado.
     *
     * @return esta página, para encadear ações.
     */
    @Step("Aceitar aviso de cookies se visível")
    public PaginaBattleship aceitarCookies() {
        try {
            botaoCookies.shouldBe(visible, Duration.ofSeconds(4)).click();
            overlayCookies.should(disappear, Duration.ofSeconds(4));
        } catch (UIAssertionError ignored) {
            // O banner de cookies pode não aparecer nesta sessão.
        }
        return this;
    }

    /**
     * Devolve o elemento do título principal da página do Battleship.
     *
     * @return elemento {@code h1.area-title}.
     */
    public SelenideElement tituloPagina() {
        return tituloPagina;
    }

    /**
     * Desloca a janela até à secção das regras do jogo na página principal.
     *
     * @return esta página, para encadear ações.
     */
    @Step("Deslocar até às regras do jogo Battleship")
    public PaginaBattleship deslocarParaRegras() {
        tituloRegras.scrollIntoView("{block: 'center'}").shouldBe(visible);
        return this;
    }

    /**
     * Devolve o elemento do subtítulo das regras do jogo.
     *
     * @return elemento {@code h2} das regras.
     */
    public SelenideElement tituloRegras() {
        return tituloRegras;
    }

    /**
     * Devolve o contentor completo das instruções e regras do jogo.
     *
     * @return elemento {@code div.cms-content}.
     */
    public SelenideElement seccaoRegras() {
        return seccaoRegras;
    }

    /**
     * Devolve o botão "Play with a friend".
     *
     * @return botão de jogo com amigo.
     */
    public SelenideElement botaoJogarComAmigo() {
        return botaoJogarComAmigo;
    }

    /**
     * Devolve o botão "Play online with a random player".
     *
     * @return botão de jogo online com jogador aleatório.
     */
    public SelenideElement botaoJogarOnline() {
        return botaoJogarOnline;
    }

    /**
     * Clica na opção "Play with a friend".
     *
     * @return esta página, para encadear ações.
     */
    @Step("Escolher a opção Play with a friend")
    public PaginaBattleship escolherJogarComAmigo() {
        aceitarCookiesSeSurgir();
        botaoJogarComAmigo.shouldBe(visible).scrollIntoView("{block: 'center'}").click();
        return this;
    }

    /**
     * Clica na opção "Play online with a random player".
     *
     * @return esta página, para encadear ações.
     */
    @Step("Escolher a opção Play online with a random player")
    public PaginaBattleship escolherJogarOnline() {
        aceitarCookiesSeSurgir();
        botaoJogarOnline.shouldBe(visible).scrollIntoView("{block: 'center'}").click();
        return this;
    }

    /**
     * Preenche o nickname e confirma em "Continue" caso o modal seja apresentado,
     * avançando para a sala ou fila de espera.
     *
     * @param nickname nome de jogador a utilizar.
     * @return instância inicializada de {@link PaginaSalaMultijogador}.
     */
    @Step("Confirmar o nickname {nickname} se solicitado")
    public PaginaSalaMultijogador confirmarNicknameSeVisivel(String nickname) {
        try {
            campoNickname.shouldBe(visible, Duration.ofSeconds(5)).setValue(nickname);
            botaoContinue.shouldBe(visible).click();
        } catch (UIAssertionError ignored) {
            // Se a sessão já tiver nickname ativo, o modal pode não aparecer.
        }
        return Selenide.page(PaginaSalaMultijogador.class);
    }

    /**
     * Executa o fluxo completo para criar uma sala privada de convite para um amigo.
     *
     * @param nickname nome de jogador a utilizar.
     * @return página da sala multijogador criada.
     */
    @Step("Criar sala com link de convite para amigo com nickname {nickname}")
    public PaginaSalaMultijogador criarSalaComAmigo(String nickname) {
        return aceitarCookies().escolherJogarComAmigo().confirmarNicknameSeVisivel(nickname);
    }

    /**
     * Executa o fluxo completo para entrar na fila online com adversário aleatório.
     *
     * @param nickname nome de jogador a utilizar.
     * @return página da fila de espera ou sala emparelhada.
     */
    @Step("Entrar em partida online aleatória com nickname {nickname}")
    public PaginaSalaMultijogador entrarPartidaOnline(String nickname) {
        return aceitarCookies().escolherJogarOnline().confirmarNicknameSeVisivel(nickname);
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
