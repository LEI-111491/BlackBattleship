package iscteiul.ista.blackbattleship;// package ...;  // o mesmo package da UserStory16, se existir

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da US16: "Como jogador, quero escolher um avatar na loja,
 * para personalizar o meu perfil".
 * <p>
 * Cenário testado sem autenticação: a loja mostra o breadcrumb "Monsters", os
 * separadores Premium, Veteran e Owned e vários avatares com preço. Utiliza
 * apenas os métodos da Page Object Class {@link UserStory16}.
 */
class UserStory16Test {

    private WebDriver driver;
    private UserStory16 page;

    /** Inicializa o browser Firefox e o Page Object antes de cada teste. */
    @BeforeEach
    void setUp() {
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        page = new UserStory16(driver);
    }

    /** Fecha o browser após cada teste. */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * A loja de avatares mostra o breadcrumb, os três separadores e vários
     * avatares com preço.
     */
    @Test
    @DisplayName("US16: a loja mostra os avatares disponíveis")
    void mostraAvataresDisponiveis() {
        page.open();
        page.acceptCookiesIfPresent();

        assertTrue(page.getCurrentUrl().contains("shop"),
                "O URL deveria conter 'shop'");
        assertTrue(page.getBreadcrumbText().contains("Monsters"),
                "O breadcrumb deveria conter 'Monsters'");
        assertTrue(page.areTabsVisible(),
                "Os separadores Premium, Veteran e Owned deveriam estar visíveis");

        int avatares = page.getAvatarCount();
        assertTrue(avatares >= 4,
                "Esperados pelo menos 4 avatares, encontrados: " + avatares);
    }
}
