package iscteiul.ista.blackbattleship;// package ...;  // o mesmo package da UserStory18, se existir

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da US18: "Como jogador frequente, quero consultar as vantagens
 * da subscrição Plus, para decidir se vale a pena subscrever".
 * <p>
 * Cenário testado sem autenticação: a página mostra o título Plus, os preços
 * anual e mensal e o botão de subscrição. Utiliza apenas os métodos da Page
 * Object Class {@link UserStory18}.
 */
class UserStory18Test {

    private WebDriver driver;
    private UserStory18 page;

    /** Inicializa o browser Firefox e o Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        page = new UserStory18(driver);
    }

    /** Fecha o browser após cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * A página do Plus mostra o título, os preços anual e mensal em dólares e o
     * botão de subscrição.
     */
    @Test
    @DisplayName("US18: a página do Plus mostra preços e botão de subscrição")
    void mostraPrecoEBotaoDeSubscricaoPlus() {
        page.open();
        page.acceptCookiesIfPresent();

        assertTrue(page.getCurrentUrl().contains("pricing/plus"),
                "O URL deveria conter 'pricing/plus'");
        assertTrue(page.isTitleVisible(),
                "O título 'Plus' deveria estar visível");

        String preco = page.getPriceText();
        assertTrue(preco.contains("$"), "Esperado preço em dólares: " + preco);
        assertTrue(preco.contains("year") && preco.contains("month"),
                "Esperados preços anual e mensal: " + preco);

        assertTrue(page.isGetPlusButtonVisible(),
                "O botão 'Get Plus' deveria estar visível");
    }
}
