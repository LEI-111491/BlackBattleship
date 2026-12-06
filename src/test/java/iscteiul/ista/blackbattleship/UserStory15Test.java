package iscteiul.ista.blackbattleship;// package ...;  // o mesmo package da UserStory15, se existir

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da US15: "Como jogador, quero comprar moedas virtuais na loja,
 * para poder adquirir itens no jogo".
 * <p>
 * Cenário testado sem autenticação: a página mostra os pacotes de moedas
 * disponíveis, cada um com o respetivo preço. Utiliza apenas os métodos da
 * Page Object Class {@link UserStory15}.
 */
class UserStory15Test {

    private WebDriver driver;
    private UserStory15 page;

    /** Inicializa o browser Firefox e o Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        page = new UserStory15(driver);
    }

    /** Fecha o browser após cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * A página de moedas virtuais mostra pelo menos 6 pacotes, cada um com um
     * botão de compra com preço em USD.
     */
    @Test
    @DisplayName("US15: a loja mostra os pacotes de moedas com preço")
    void mostraPacotesDeMoedasComPreco() {
        page.open();
        page.acceptCookiesIfPresent();

        assertTrue(page.getCurrentUrl().contains("shop/virtual-coins"),
                "O URL deveria conter 'shop/virtual-coins'");
        assertTrue(page.isBreadcrumbVisible(),
                "O breadcrumb 'Coins' deveria estar visível");

        List<String> textos = page.getBuyButtonTexts();
        assertTrue(textos.size() >= 6,
                "Esperados pelo menos 6 pacotes, encontrados: " + textos.size());
        textos.forEach(t -> assertTrue(t.matches("Get for USD \\d+"),
                "Formato de preço inesperado: " + t));
    }
}