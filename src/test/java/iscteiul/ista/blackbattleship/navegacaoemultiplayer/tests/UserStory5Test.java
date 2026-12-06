package iscteiul.ista.blackbattleship.navegacaoemultiplayer.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.navegacaoemultiplayer.pages.PaginaBattleship;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.or;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;

/**
 * Testes de aceitação (Selenide) da user story US5:
 * <i>Como jogador, quero consultar as regras do jogo na página principal, para perceber
 * as diferenças em relação à versão tradicional.</i>
 */
@Feature("Navegação, regras e multijogador")
@Story("US5: consultar as regras do jogo")
public class UserStory5Test extends TesteBase {

    @Test
    @DisplayName("US5: a página do jogo apresenta a secção e o título das regras")
    void apresentaTituloDasRegras() {
        PaginaBattleship pagina = PaginaBattleship.abrir().aceitarCookies().deslocarParaRegras();

        pagina.tituloRegras().shouldBe(visible);
    }

    @Test
    @DisplayName("US5: o texto das regras inclui o objetivo do jogo e a forma de jogar")
    void textoIncluiObjetivoEFormaDeJogar() {
        PaginaBattleship pagina = PaginaBattleship.abrir().aceitarCookies().deslocarParaRegras();

        pagina.seccaoRegras().shouldBe(visible)
                .shouldHave(or("objetivo do jogo", text("wins the game"), text("sink the enemy fleet")))
                .shouldHave(text("10x10 grid"))
                .shouldHave(text("take turns firing"));
    }
}
