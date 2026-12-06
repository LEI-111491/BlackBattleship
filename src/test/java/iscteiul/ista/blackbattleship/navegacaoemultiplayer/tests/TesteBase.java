package iscteiul.ista.blackbattleship.navegacaoemultiplayer.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

/**
 * Configuração comum aos testes de aceitação (Selenide) da test suite
 * "Navegação, regras e multijogador".
 * <p>
 * Configura o Chrome em ecrã inteiro, integra os passos e capturas de ecrã do Selenide
 * com o Allure Report e garante o fecho do browser após cada teste.
 */
public abstract class TesteBase {

    /** Nickname utilizado nos testes multijogador do aluno 111286. */
    protected static final String NICKNAME = "Eduardo111286";

    /** Configura o Selenide e o listener do Allure antes da execução dos testes. */
    @BeforeAll
    static void configurar() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Fecha o WebDriver no final de cada caso de teste. */
    @AfterEach
    void fecharBrowser() {
        Selenide.closeWebDriver();
    }
}
