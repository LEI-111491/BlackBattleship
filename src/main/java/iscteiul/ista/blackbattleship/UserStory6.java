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
 * Page Object Class para a US6: criar um link de convite para jogar
 * Battleship com um colega ({@code https://papergames.io/en/battleship}).
 */
public class UserStory6 {

    private static final String PAGE_URL = "https://papergames.io/en/battleship";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By cookieConsentButton = By.cssSelector("button.fc-cta-consent");
    private final By playWithFriendButton = By.xpath("//button[contains(.,'Play with a friend')]");
    private final By nicknameInput = By.cssSelector("input[placeholder='Nickname']");
    private final By continueButton = By.xpath("//button[normalize-space()='Continue']");
    private final By sharePrompt = By.cssSelector("app-invite-friend");
    private final By inviteLinkBox = By.cssSelector("app-copy-text .copy-text");
    private final By leaveRoomButton = By.xpath("//button[contains(.,'Leave room')]");

    /**
     * Construtor da página para criação de convite de partida privada.
     *
     * @param driver instância do {@link WebDriver} utilizada nos testes.
     */
    public UserStory6(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página do Battleship e aceita o banner de cookies se existir.
     */
    public void open() {
        driver.get(PAGE_URL);
        dismissCookiesIfPresent();
        pause(500);
    }

    /**
     * Verifica se a opção para jogar com um amigo está visível.
     *
     * @return {@code true} se o botão "Play with a friend" estiver visível.
     */
    public boolean isPlayWithFriendOptionVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(playWithFriendButton)).isDisplayed();
    }

    /**
     * Seleciona a opção "Play with a friend" para iniciar a criação de uma sala privada.
     */
    public void clickPlayWithFriend() {
        dismissCookiesIfPresentImmediate();
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(playWithFriendButton));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);
        button.click();
        pause(500);
    }

    /**
     * Preenche o nickname e confirma no botão "Continue" caso o modal seja apresentado.
     *
     * @param nickname nome de jogador a utilizar na partida.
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
            // Se já houver sessão/nickname definido, o modal pode não aparecer.
        }
    }

    /**
     * Aguarda a geração da sala privada e devolve o link de convite apresentado.
     *
     * @return URL completo do convite gerado.
     */
    public String waitForInviteLink() {
        wait.until(ExpectedConditions.urlContains("/en/r/"));
        WebElement linkElement = wait.until(ExpectedConditions.visibilityOfElementLocated(inviteLinkBox));
        pause(500);
        return linkElement.getText().trim();
    }

    /**
     * Verifica se a área de partilha do link de convite e o respetivo link estão visíveis.
     *
     * @return {@code true} se o componente de convite e a caixa do link estiverem visíveis.
     */
    public boolean isSharePromptVisible() {
        WebElement prompt = wait.until(ExpectedConditions.visibilityOfElementLocated(sharePrompt));
        WebElement linkElement = wait.until(ExpectedConditions.visibilityOfElementLocated(inviteLinkBox));
        return prompt.isDisplayed() && linkElement.isDisplayed();
    }

    /**
     * Clica no elemento copiável do link de convite para o copiar.
     */
    public void clickCopyInviteLink() {
        dismissCookiesIfPresentImmediate();
        WebElement copyElement = wait.until(ExpectedConditions.elementToBeClickable(inviteLinkBox));
        copyElement.click();
        pause(400);
    }

    /**
     * Sai da sala privada caso o botão "Leave room" esteja disponível.
     */
    public void leaveRoomIfPresent() {
        try {
            dismissCookiesIfPresentImmediate();
            WebElement leaveBtn = new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(leaveRoomButton));
            leaveBtn.click();
            pause(300);
        } catch (Exception ignored) {
            // Nada a fazer se já saiu da sala ou a sobreposição impediu o fecho.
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
