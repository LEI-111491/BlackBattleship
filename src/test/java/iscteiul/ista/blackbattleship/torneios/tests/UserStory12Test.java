package iscteiul.ista.blackbattleship.torneios.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.torneios.pages.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;

/**
 * Testes de aceitação (Selenide) da user story US12:
 * <i>Como jogador, quero consultar os torneios em que participo, para acompanhar os campeonatos em curso.</i>
 * <p>
 * Os testes correm sem sessão iniciada, por isso a página mostra o pedido de autenticação.
 */
@Feature("Torneios")
@Story("US12: consultar os meus torneios")
public class UserStory12Test extends TesteBase {

    @Test
    @DisplayName("US12: sem sessão iniciada, 'My tournaments' pede autenticação")
    void semSessaoPedeAutenticacao() {
        PaginaMeusTorneios pagina = PaginaMeusTorneios.abrir().aceitarCookies();

        pagina.avisoNaoAutenticado().shouldHave(text("You are not authenticated"));
    }

    @Test
    @DisplayName("US12: sem sessão iniciada, o botão de login está disponível")
    void botaoDeLoginDisponivel() {
        PaginaMeusTorneios pagina = PaginaMeusTorneios.abrir().aceitarCookies();

        pagina.botaoLogin().shouldBe(visible);
    }
}
