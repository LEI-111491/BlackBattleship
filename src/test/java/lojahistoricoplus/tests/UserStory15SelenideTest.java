package lojahistoricoplus.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import lojahistoricoplus.pages.MoedasPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

/**
 * Testes de aceitação (Selenide) da US15: "Como jogador, quero comprar moedas
 * virtuais na loja, para poder adquirir itens no jogo".
 * <p>
 * Cenário sem autenticação: a loja mostra os pacotes de moedas com preço.
 * Utiliza a página-objeto {@link MoedasPage}.
 */
@Feature("Histórico, loja e Plus")
@Story("US15 - Loja de moedas virtuais")
class UserStory15SelenideTest extends BaseTest {

    /** A loja mostra pelo menos 6 pacotes, cada um com preço em USD. */
    @Test
    @DisplayName("US15: a loja mostra os pacotes de moedas com preço")
    void mostraPacotesDeMoedasComPreco() {
        MoedasPage pagina = open(MoedasPage.URL, MoedasPage.class);

        pagina.aceitarCookies()
                .verificarUrl()
                .verificarBreadcrumb()
                .verificarPacotesComPreco(6);
    }
}