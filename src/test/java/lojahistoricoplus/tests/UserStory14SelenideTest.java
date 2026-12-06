package lojahistoricoplus.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import lojahistoricoplus.pages.HistoricoPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

/**
 * Testes de aceitação (Selenide) da US14: "Como jogador, quero consultar o
 * histórico das minhas partidas de batalha naval".
 * <p>
 * Cenário sem autenticação: a página indica que é necessário iniciar sessão e
 * disponibiliza o botão de login. Utiliza a página-objeto {@link HistoricoPage}.
 */
@Feature("Histórico, loja e Plus")
@Story("US14 - Histórico de partidas")
class UserStory14SelenideTest extends BaseTest {

    /** Um utilizador não autenticado não vê o histórico, vê a mensagem e o botão de login. */
    @Test
    @DisplayName("US14: utilizador não autenticado não vê o histórico de partidas")
    void utilizadorNaoAutenticadoNaoVeHistorico() {
        HistoricoPage pagina = open(HistoricoPage.URL, HistoricoPage.class);

        pagina.aceitarCookies()
                .verificarUrl()
                .verificarMensagemNaoAutenticado()
                .verificarBotaoLogin();
    }
}