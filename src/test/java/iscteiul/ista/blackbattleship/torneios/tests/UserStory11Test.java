package iscteiul.ista.blackbattleship.torneios.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.torneios.pages.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;

/**
 * Testes de aceitação (Selenide) da user story US11:
 * <i>Como organizador, quero escolher o jogo e as definições do torneio, para adaptar o campeonato ao meu grupo.</i>
 * <p>
 * O formulário nunca é submetido, para não criar torneios reais.
 */
@Feature("Torneios")
@Story("US11: escolher o jogo e as definições do torneio")
public class UserStory11Test extends TesteBase {

    private static final String NOME = "Torneio ES 123275";

    @Test
    @DisplayName("US11: o jogo e o nome escolhidos ficam visíveis no formulário")
    void jogoENomeFicamVisiveis() {
        PaginaCriarTorneio pagina = PaginaCriarTorneio.abrir(PaginaCriarTorneio.URL_GERAL)
                .aceitarCookies()
                .escolherBattleship()
                .escreverNome(NOME);

        pagina.jogoSelecionado().shouldHave(value("Battleships"));
        pagina.campoNome().shouldHave(value(NOME));
        pagina.preVisualizacao().shouldHave(text(NOME));
    }

    @Test
    @DisplayName("US11: clicar numa sugestão preenche o nome do torneio")
    void sugestaoPreencheONome() {
        PaginaCriarTorneio pagina = PaginaCriarTorneio.abrir(PaginaCriarTorneio.URL_GERAL)
                .aceitarCookies()
                .clicarPrimeiraSugestao();

        pagina.campoNome().shouldNotHave(exactValue(""));
    }
}
