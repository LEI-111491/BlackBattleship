package lojahistoricoplus.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import lojahistoricoplus.pages.PlusPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

/**
 * Testes de aceitação (Selenide) da US18: "Como jogador frequente, quero
 * consultar as vantagens da subscrição Plus, para decidir se vale a pena
 * subscrever".
 * <p>
 * Cenário sem autenticação: a página mostra o título, os preços anual e mensal
 * e o botão de subscrição. Utiliza a página-objeto {@link PlusPage}.
 */
@Feature("Histórico, loja e Plus")
@Story("US18 - Subscrição Plus")
class UserStory18SelenideTest extends BaseTest {

    /** A página do Plus mostra título, preços e botão de subscrição. */
    @Test
    @DisplayName("US18: a página do Plus mostra preços e botão de subscrição")
    void mostraPrecoEBotaoDeSubscricaoPlus() {
        PlusPage pagina = open(PlusPage.URL, PlusPage.class);

        pagina.aceitarCookies()
                .verificarUrl()
                .verificarTitulo()
                .verificarPrecos()
                .verificarBotaoGetPlus();
    }
}