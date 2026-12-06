package iscteiul.ista.blackbattleship.torneios.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.torneios.pages.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;

/**
 * Testes de aceitação (Selenide) da user story US13:
 * <i>Como jogador, quero abrir a página de um torneio a partir de um link, para ver os participantes e a sua organização.</i>
 * <p>
 * O nome do torneio inclui a data do dia, por isso só se verifica a parte fixa ("Battleships").
 */
@Feature("Torneios")
@Story("US13: abrir a página de um torneio a partir de um link")
public class UserStory13Test extends TesteBase {

    @Test
    @DisplayName("US13: o link abre a página do torneio com nome e estado")
    void mostraNomeEEstado() {
        PaginaTorneio pagina = PaginaTorneio.abrir().aceitarCookies();

        pagina.nome().shouldHave(text("Battleships"));
        pagina.estado().shouldBe(visible).shouldNotHave(exactText(""));
    }

    @Test
    @DisplayName("US13: a página do torneio lista os participantes")
    void listaParticipantes() {
        PaginaTorneio pagina = PaginaTorneio.abrir().aceitarCookies();

        pagina.participantes().shouldHave(sizeGreaterThan(0));
    }
}
