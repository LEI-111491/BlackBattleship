package iscteiul.ista.blackbattleship.partidacontrarobot.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Página-objeto (Page Object Model) do ecrã da partida de batalha naval contra o robot:
 * nomes dos jogadores, tabuleiro do jogador ("Your boats"), tabuleiro do adversário
 * e mensagem "Attack your opponent!".
 * <p>
 * Os elementos são inicializados pelo Page Factory do Selenide, a partir das anotações {@link FindBy}.
 */
public class PaginaPartida {

    /** Nome do jogador mostrado no ecrã da partida. */
    @FindBy(css = ".text-end > .text-truncate")
    private SelenideElement nomeJogador;

    /** Nome do adversário (o robot) mostrado no ecrã da partida. */
    @FindBy(css = ".flex-grow-1:nth-child(2) > .text-truncate")
    private SelenideElement nomeAdversario;

    /** Título do tabuleiro do jogador ("Your boats"). */
    @FindBy(css = ".current-player .header")
    private SelenideElement tituloTabuleiroJogador;

    /** Mensagem que indica a vez de atacar ("Attack your opponent!"). */
    @FindBy(css = ".attack-text")
    private SelenideElement mensagemAtaque;

    /** Pontos (interseções) das grelhas dos tabuleiros. */
    @FindBy(css = ".intersection")
    private ElementsCollection pontosTabuleiros;

    /** Células com navios no tabuleiro do jogador (colocados automaticamente). */
    @FindBy(css = ".current-player .magictime")
    private ElementsCollection naviosJogador;

    /** Pontos da grelha do tabuleiro adversário (fora do tabuleiro do jogador). */
    @FindBy(xpath = "//*[contains(@class,'intersection') and not(ancestor::*[contains(@class,'current-player')])]")
    private ElementsCollection pontosAdversario;

    /** Células do tabuleiro adversário marcadas com o resultado de um tiro (água ou acerto). */
    @FindBy(xpath = "//*[(contains(concat(' ',normalize-space(@class),' '),' no-hit ')"
            + " or contains(concat(' ',normalize-space(@class),' '),' hit '))"
            + " and not(ancestor::*[contains(@class,'current-player')])]")
    private ElementsCollection celulasMarcadasAdversario;

    /** @return o nome do jogador */
    public SelenideElement nomeJogador() {
        return nomeJogador;
    }

    /** @return o nome do adversário (o robot) */
    public SelenideElement nomeAdversario() {
        return nomeAdversario;
    }

    /** @return o título do tabuleiro do jogador */
    public SelenideElement tituloTabuleiroJogador() {
        return tituloTabuleiroJogador;
    }

    /** @return a mensagem de ataque */
    public SelenideElement mensagemAtaque() {
        return mensagemAtaque;
    }

    /** @return os pontos das grelhas dos tabuleiros */
    public ElementsCollection pontosTabuleiros() {
        return pontosTabuleiros;
    }

    /** @return as células com navios no tabuleiro do jogador */
    public ElementsCollection naviosJogador() {
        return naviosJogador;
    }

    /** @return as células do tabuleiro adversário marcadas com o resultado de um tiro */
    public ElementsCollection celulasMarcadasAdversario() {
        return celulasMarcadasAdversario;
    }

    /**
     * Dispara sobre a primeira célula do tabuleiro adversário: passa o rato por cima do ponto
     * da grelha (o que faz aparecer o realce {@code .hover}) e clica.
     *
     * @return esta página, para encadear ações
     */
    @Step("Disparar sobre uma célula do tabuleiro adversário")
    public PaginaPartida dispararPrimeiraCelula() {
        pontosAdversario.first().shouldBe(visible).hover().click();
        return this;
    }
}
