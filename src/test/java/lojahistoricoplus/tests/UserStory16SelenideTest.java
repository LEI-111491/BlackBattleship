package lojahistoricoplus.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import lojahistoricoplus.pages.AvataresPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

/**
 * Testes de aceitação (Selenide) da US16: "Como jogador, quero escolher um
 * avatar na loja, para personalizar o meu perfil".
 * <p>
 * Cenário sem autenticação: a loja mostra o breadcrumb, os separadores e
 * vários avatares com preço. Utiliza a página-objeto {@link AvataresPage}.
 */
@Feature("Histórico, loja e Plus")
@Story("US16 - Loja de avatares")
class UserStory16SelenideTest extends BaseTest {

    /** A loja mostra o breadcrumb, os três separadores e pelo menos 4 avatares. */
    @Test
    @DisplayName("US16: a loja mostra os avatares disponíveis")
    void mostraAvataresDisponiveis() {
        AvataresPage pagina = open(AvataresPage.URL, AvataresPage.class);

        pagina.aceitarCookies()
                .verificarUrl()
                .verificarBreadcrumb()
                .verificarSeparadores()
                .verificarAvatares(4);
    }
}