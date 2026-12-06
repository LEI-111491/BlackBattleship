package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Testes de aceitação do sítio da JetBrains (projeto-piloto da ficha 5).
 * Usa a página-objeto {@link MainPage} e combina a espera implícita do driver
 * com esperas explícitas ({@link WebDriverWait}) e pausas ({@link Thread#sleep(long)}).
 */
public class MainPageTest {
    private WebDriver driver;
    private MainPage mainPage;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.jetbrains.com/");

        mainPage = new MainPage(driver);
        mainPage.closePopUp();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    @DisplayName("Pesquisar \"Selenium\" mostra o termo no campo da página de resultados")
    public void search() throws InterruptedException {
        Thread.sleep(3000);
        wait.until(ExpectedConditions.elementToBeClickable(mainPage.searchButton)).click();

        WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-test-id='search-input']")));
        searchField.sendKeys("Selenium");

        WebElement submitButton = driver.findElement(By.cssSelector("button[data-test='full-search-button']"));
        submitButton.click();

        WebElement searchPageField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[data-test-id='search-input']")));
        assertEquals("Selenium", searchPageField.getAttribute("value"));
    }

    @Test
    @DisplayName("Abrir o menu Products mostra o submenu")
    public void toolsMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(mainPage.toolsMenu)).click();

        WebElement menuPopup = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div[data-test='main-submenu']")));
        assertTrue(menuPopup.isDisplayed());
    }

    @Test
    @DisplayName("Navegar até à página de todas as ferramentas da JetBrains")
    public void navigationToAllTools() {
        mainPage.seeDeveloperToolsButton.click();
        wait.until(ExpectedConditions.elementToBeClickable(mainPage.findYourToolsButton)).click();

        wait.until(ExpectedConditions.urlContains("/products/"));
        assertTrue(driver.getCurrentUrl().contains("/products/"));
        assertEquals("All Developer Tools and Products by JetBrains", driver.getTitle());
    }
}
