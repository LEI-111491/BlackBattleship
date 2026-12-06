package iscteiul.ista.blackbattleship.navegacaoemultiplayer.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.navegacaoemultiplayer.pages.PaginaBattleship;
import iscteiul.ista.blackbattleship.navegacaoemultiplayer.pages.PaginaSalaMultijogador;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitação (Selenide) da user story US7:
 * <i>Como jogador, quero entrar numa partida online com um adversário aleatório, para jogar
 * contra outras pessoas sem ter de convidar ninguém.</i>
 */
@Feature("Navegação, regras e multijogador")
@Story("US7: entrar numa partida online com adversário aleatório")
public class UserStory7Test extends TesteBase {

    @Test
    @DisplayName("US7: a página do jogo apresenta a opção de jogar online")
    void apresentaOpcaoJogarOnline() {
        PaginaBattleship pagina = PaginaBattleship.abrir().aceitarCookies();

        pagina.botaoJogarOnline().shouldBe(visible);
    }

    @Test
    @DisplayName("US7: entrar online inicia a procura de adversário ou abre uma sala")
    void iniciaProcuraOuEntraEmSalaOnline() {
        PaginaSalaMultijogador sala = PaginaBattleship.abrir().entrarPartidaOnline(NICKNAME);

        sala.aguardarFilaOuSalaOnline();
        assertTrue(sala.estaNaFilaOuEmSala(),
                "O jogo deve estar na fila de espera (/en/q/) ou em sala (/en/r/). URL atual: " + sala.urlAtual());
        sala.sairSePossivel();
    }
}
