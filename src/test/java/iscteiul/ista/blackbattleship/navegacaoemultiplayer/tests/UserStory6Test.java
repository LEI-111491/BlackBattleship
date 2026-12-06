package iscteiul.ista.blackbattleship.navegacaoemultiplayer.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.navegacaoemultiplayer.pages.PaginaBattleship;
import iscteiul.ista.blackbattleship.navegacaoemultiplayer.pages.PaginaSalaMultijogador;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.matchText;
import static com.codeborne.selenide.Condition.visible;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação (Selenide) da user story US6:
 * <i>Como jogador, quero criar um link de convite para uma partida, para jogar com um colega específico.</i>
 */
@Feature("Navegação, regras e multijogador")
@Story("US6: criar link de convite para jogar com um amigo")
public class UserStory6Test extends TesteBase {

    @Test
    @DisplayName("US6: a página do jogo apresenta a opção de jogar com um amigo")
    void apresentaOpcaoJogarComAmigo() {
        PaginaBattleship pagina = PaginaBattleship.abrir().aceitarCookies();

        pagina.botaoJogarComAmigo().shouldBe(visible);
    }

    @Test
    @DisplayName("US6: criar convite gera um link partilhável que pode ser copiado")
    void geraLinkDeConviteCopiavel() {
        PaginaSalaMultijogador sala = PaginaBattleship.abrir().criarSalaComAmigo(NICKNAME);

        String linkConvite = sala.aguardarLinkConvite();
        assertTrue(linkConvite.startsWith("https://papergames.io/en/r/"),
                "Deve ser gerado um link de convite válido para a sala.");

        sala.componenteConvite().shouldBe(visible);
        sala.caixaLinkConvite().shouldBe(visible).shouldHave(matchText("https://papergames\\.io/en/r/.*"));
        sala.copiarLinkConvite();
        sala.sairSePossivel();
    }
}
