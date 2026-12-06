package lojahistoricoplus.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import static com.codeborne.selenide.Selenide.closeWebDriver;

/**
 * Classe base das classes de teste Selenide desta suite.
 * <p>
 * Centraliza a configuração do Selenide (browser Firefox, dimensão da janela e
 * tempo máximo de espera) e a integração com o Allure Report, para que os
 * passos e as capturas de ecrã apareçam no relatório. As classes de teste
 * limitam-se a herdar desta classe.
 */
public abstract class BaseTest {

    /** Nome do listener do Allure registado no Selenide. */
    private static final String ALLURE_LISTENER = "AllureSelenide";

    /** Configura o Selenide e regista o listener do Allure antes de todos os testes. */
    @BeforeAll
    static void configurarSelenide() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "1200x800";
        Configuration.timeout = 10_000;   // espera automática por elementos (ms)
        Configuration.pageLoadTimeout = 30_000;

        SelenideLogger.addListener(ALLURE_LISTENER,
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(false));
    }

    /** Fecha o browser depois de cada teste. */
    @AfterEach
    void fecharBrowser() {
        closeWebDriver();
    }

    /** Remove o listener do Allure depois de todos os testes. */
    @AfterAll
    static void removerListener() {
        SelenideLogger.removeListener(ALLURE_LISTENER);
    }
}
