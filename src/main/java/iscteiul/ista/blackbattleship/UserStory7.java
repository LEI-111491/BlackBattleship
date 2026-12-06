package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a US7: entrar numa partida online com um adversário aleatório
 * a partir de {@code https://papergames.io/en/battleship}.
 */
public class UserStory7 {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieConsentButton = By.cssSelector("button.fc-cta-consent");
    private final By playOnlineButton = By.xpath("//button[contains(.,'Play online with a random player')]");
    private final By nicknameInput = By.cssSelector("input[placeholder='Nickname']");
    private final By continueButton = By.xpath("//button[normalize-space()='Continue']");
    private final By roomPlayers = By.cssSelector("app-room-players");
    private final By abortGameButton = By.xpath("//button[contains(.,'Abort game') or contains(.,'Leave room')]");

    /**
     * Construtor da página para emparelhamento online com adversário aleatório.
     *
     * @param driver instância do {@link WebDriver} utilizada nos testes.
     */
    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página do jogo Battleship e fecha o banner de cookies caso apareça.
     */
    public void open() {
        driver.get(PAGE_URL);
        dismissCookiesIfPresent();
        pause(500);
    }

    /**
     * Verifica se o botão para jogar online com um jogador aleatório está visível.
     *
     * @return {@code true} se a opção estiver visível.
     */
    public boolean isPlayOnlineOptionVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(playOnlineButton)).isDisplayed();
    }

    /**
     * Clica na opção "Play online with a random player".
     */
    public void clickPlayOnline() {
        dismissCookiesIfPresentImmediate();
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playOnlineButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);
        button.click();
        pause(500);
    }

    /**
     * Introduz o nickname e avança se o modal de identificação surgir.
     *
     * @param nickname nome de jogador a utilizar na fila online.
     */
    public void enterNicknameAndContinueIfPrompted(String nickname) {
        try {
            WebElement input = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
            input.clear();
            input.sendKeys(nickname);
            pause(400);
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(continueButton));
            btn.click();
            pause(500);
        } catch (TimeoutException ignored) {
            // O modal pode não aparecer se já existir um nickname ativo na sessão.
        }
    }

    /**
     * Aguarda que o jogo entre na fila de procura de adversário ({@code /en/q/})
     * ou emparelhe diretamente numa sala de jogo ({@code /en/r/}).
     */
    public void waitForMatchmakingOrGameRoom() {
        wait.until(d -> {
            String url = d.getCurrentUrl();
            return url.contains("/en/q/") || url.contains("/en/r/");
        });
        pause(800);
    }

    /**
     * Confirma que o utilizador está na fila à espera de adversário ou já numa sala com jogadores.
     *
     * @return {@code true} se o estado de procura ou sala ativa for válido.
     */
    public boolean isSearchingOrMatched() {
        String url = driver.getCurrentUrl();
        if (url.contains("/en/q/")) {
            return true;
        }
        return url.contains("/en/r/") && !driver.findElements(roomPlayers).isEmpty();
    }

    /**
     * Obtém o URL atual após iniciar a procura de adversário online.
     *
     * @return URL atual do browser.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Aborta ou sai da sala caso tenha sido emparelhado durante o teste.
     */
    public void abortOrLeaveIfMatched() {
        try {
            dismissCookiesIfPresentImmediate();
            WebElement btn = new WebDriverWait(driver, Duration.ofSeconds(2))
                    .until(ExpectedConditions.elementToBeClickable(abortGameButton));
            btn.click();
            pause(300);
        } catch (Exception ignored) {
            // Ainda em fila de espera ou sem botão ativo.
        }
    }

    private void dismissCookiesIfPresent() {
        try {
            WebElement consent = new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(cookieConsentButton));
            consent.click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".fc-dialog-overlay")));
            pause(300);
        } catch (TimeoutException ignored) {
            // O banner de cookies pode não aparecer em todas as sessões.
        }
    }

    private void dismissCookiesIfPresentImmediate() {
        try {
            for (WebElement consent : driver.findElements(cookieConsentButton)) {
                if (consent.isDisplayed() && consent.isEnabled()) {
                    consent.click();
                    new WebDriverWait(driver, Duration.ofSeconds(3))
                            .until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".fc-dialog-overlay")));
                    pause(200);
                    break;
                }
            }
        } catch (Exception ignored) {
            // Ignora caso o banner desapareça durante a verificação.
        }
    }

    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
