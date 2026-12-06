package iscteiul.ista.blackbattleship.partidacontrarobot.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

/**
 * Configuração comum aos testes de aceitação da test suite "Partida contra o robot" (Selenide).
 * <p>
 * Usa o Chrome com uma janela grande (com uma janela pequena o site esconde partes do ecrã da partida),
 * liga o Selenide ao Allure Report (passos e capturas de ecrã nos relatórios) e fecha o browser no fim
 * de cada teste, para cada teste começar sem dados guardados.
 */
public abstract class TesteBase {

    /** Nickname usado nos testes. */
    protected static final String NICKNAME = "Tomas111491";

    /** Configura o Selenide e o Allure antes de todos os testes da classe. */
    @BeforeAll
    static void configurar() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    void fecharBrowser() {
        Selenide.closeWebDriver();
    }
}
