package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da user story US1: escolher um nickname antes de jogar.
 * <p>
 * Cenário {@code UserStoryTest1} gravado no Selenium IDE ({@code TestSuite_111491.side}):
 * abrir a página da batalha naval, aceitar os cookies, escolher jogar contra o robot,
 * escrever o nickname, confirmá-lo e verificar que aparece no ecrã da partida.
 * <p>
 * Esta classe contém apenas as operações sobre os localizadores CSS/XPath da página;
 * as verificações (asserções) ficam na Page Test Class {@code UserStory1Test}.
 */
public class UserStory1 {

    /** Endereço da página da batalha naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Tamanho da janela usado na gravação do cenário. */
    private static final Dimension TAMANHO_JANELA = new Dimension(1111, 692);

    /** Pausa entre ações, para a execução se parecer com a de uma pessoa. */
    private static final long PAUSA_MS = 1000;

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão "Consent" do aviso de cookies. */
    private static final By BOTAO_COOKIES = By.xpath("//button[contains(@class,'fc-cta-consent')]");

    /** Opção de jogar contra o robot (segundo botão do menu de jogo). */
    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private WebElement botaoJogarContraRobot;

    /** Campo de texto do nickname, na janela de registo como convidado. */
    @FindBy(css = ".input-xl")
    private WebElement campoNickname;

    /** Botão "Continue" que confirma o nickname. */
    @FindBy(xpath = "//button[@type='submit' and contains(.,'Continue')]")
    private WebElement botaoConfirmarNickname;

    /** Nome do jogador mostrado no ecrã da partida. */
    @FindBy(css = ".text-end > .text-truncate")
    private WebElement nicknameNaPartida;

    /**
     * Cria a página-objeto e inicializa os elementos anotados com {@link FindBy}.
     *
     * @param driver o WebDriver usado nos testes
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /** Abre a página da batalha naval com o tamanho de janela da gravação. */
    public void abrirPagina() {
        driver.get(URL);
        driver.manage().window().setSize(TAMANHO_JANELA);
        pausa();
    }

    /**
     * Aceita os cookies do site, se o aviso aparecer.
     * O aviso pode não aparecer (por exemplo, fora da União Europeia), por isso a sua ausência não é um erro.
     */
    public void aceitarCookies() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(BOTAO_COOKIES))
                    .click();
            pausa();
        } catch (TimeoutException semAviso) {
            // não apareceu o aviso de cookies: nada a fazer
        }
    }

    /** Escolhe a opção de jogar contra o robot. */
    public void escolherJogarContraRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(botaoJogarContraRobot)).click();
        pausa();
    }

    /**
     * Indica se o campo para escrever o nickname está visível.
     *
     * @return {@code true} se o campo do nickname estiver visível
     */
    public boolean campoNicknameVisivel() {
        return wait.until(ExpectedConditions.visibilityOf(campoNickname)).isDisplayed();
    }

    /**
     * Escreve o nickname no campo da janela de registo, apagando o texto que lá estiver.
     *
     * @param nickname o nickname a escrever
     */
    public void escreverNickname(String nickname) {
        wait.until(ExpectedConditions.visibilityOf(campoNickname)).clear();
        campoNickname.sendKeys(nickname);
        pausa();
    }

    /** Confirma o nickname escrito, carregando em "Continue". */
    public void confirmarNickname() {
        wait.until(ExpectedConditions.elementToBeClickable(botaoConfirmarNickname)).click();
        pausa();
    }

    /**
     * Devolve o nickname mostrado no ecrã da partida.
     *
     * @return o texto do nome do jogador na partida
     */
    public String nicknameMostrado() {
        return wait.until(ExpectedConditions.visibilityOf(nicknameNaPartida)).getText().trim();
    }

    /** Faz uma pausa curta entre ações, como faria um utilizador humano. */
    private void pausa() {
        try {
            Thread.sleep(PAUSA_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
