package iscteiul.ista.blackbattleship.navegacaoemultiplayer.tests;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.navegacaoemultiplayer.pages.PaginaBattleship;
import iscteiul.ista.blackbattleship.navegacaoemultiplayer.pages.PaginaPlataforma;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Testes de aceitação (Selenide) da user story US19:
 * <i>Como visitante, quero navegar da página inicial para o jogo de batalha naval,
 * para começar a jogar rapidamente.</i>
 */
@Feature("Navegação, regras e multijogador")
@Story("US19: navegar da página inicial para o jogo Battleship")
public class UserStory19Test extends TesteBase {

    @Test
    @DisplayName("US19: a página inicial mostra a lista de jogos disponíveis")
    void paginaInicialMostraListaDeJogos() {
        PaginaPlataforma plataforma = PaginaPlataforma.abrir().aceitarCookies();

        plataforma.listaJogos().shouldHave(sizeGreaterThan(1));
    }

    @Test
    @DisplayName("US19: clicar em Battleship na página inicial abre a página do jogo")
    void clicarEmBattleshipAbrePaginaDoJogo() {
        PaginaBattleship battleship = PaginaPlataforma.abrir().aceitarCookies().abrirBattleship();

        Selenide.webdriver().shouldHave(urlContaining("/en/battleship"));
        battleship.tituloPagina().shouldBe(visible).shouldHave(text("Battleship"));
    }
}
