package iscteiul.ista.blackbattleship.torneios.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.torneios.pages.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;

/**
 * Testes de aceitação (Selenide) da user story US10:
 * <i>Como organizador, quero criar um torneio de batalha naval, para organizar um campeonato entre vários jogadores.</i>
 */
@Feature("Torneios")
@Story("US10: criar um torneio de batalha naval")
public class UserStory10Test extends TesteBase {

    @Test
    @DisplayName("US10: a página de criação abre com o jogo Battleships selecionado")
    void abreComBattleshipsSelecionado() {
        PaginaCriarTorneio pagina = PaginaCriarTorneio.abrir(PaginaCriarTorneio.URL_BATTLESHIPS).aceitarCookies();

        pagina.titulo().shouldHave(text("Tournament creation"));
        pagina.jogoSelecionado().shouldHave(value("Battleships"));
    }

    @Test
    @DisplayName("US10: o formulário tem o campo do nome e o botão para criar o torneio")
    void formularioDeConfiguracao() {
        PaginaCriarTorneio pagina = PaginaCriarTorneio.abrir(PaginaCriarTorneio.URL_BATTLESHIPS).aceitarCookies();

        pagina.campoNome().shouldBe(visible);
        pagina.botaoCriar().shouldHave(text("Create and share"));
    }
}
