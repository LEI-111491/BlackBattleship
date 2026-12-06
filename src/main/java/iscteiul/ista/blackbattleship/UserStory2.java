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
import java.util.List;

/**
 * Page Object Class da user story US2: jogar contra um robot.
 * <p>
 * Cenário {@code UserStoryTest2} gravado no Selenium IDE ({@code TestSuite_111491.side}):
 * abrir a página da batalha naval, aceitar os cookies, escolher jogar contra o robot,
 * escrever e confirmar o nickname e, já no ecrã da partida, observar o nome do adversário
 * (o robot) e o tabuleiro de jogo.
 * <p>
 * Esta classe contém apenas as operações sobre os localizadores CSS/XPath da página;
 * as verificações (asserções) ficam na Page Test Class {@code UserStory2Test}.
 */
public class UserStory2 {

    /** Endereço da página da batalha naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Tamanho da janela usado na gravação do cenário. */
    private static final Dimension TAMANHO_JANELA = new Dimension(1111, 692);

    /** Pausa entre ações, para a execução se parecer com a de uma pessoa. */
    private static final long PAUSA_MS = 1000;

    /** Botão "Consent" do aviso de cookies. */
    private static final By BOTAO_COOKIES = By.xpath("//button[contains(@class,'fc-cta-consent')]");

    /** Pontos (interseções) da grelha do tabuleiro de jogo. */
    private static final By PONTOS_TABULEIRO = By.cssSelector(".intersection");

    private final WebDriver driver;
    private final WebDriverWait wait;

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
    private WebElement nomeJogador;

    /** Nome do adversário (o robot) mostrado no ecrã da partida. */
    @FindBy(css = ".flex-grow-1:nth-child(2) > .text-truncate")
    private WebElement nomeAdversario;

    /**
     * Cria a página-objeto e inicializa os elementos anotados com {@link FindBy}.
     *
     * @param driver o WebDriver usado nos testes
     */
    public UserStory2(WebDriver driver) {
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

    /**
     * Inicia uma partida contra o robot: escolhe essa opção, escreve o nickname e confirma-o.
     *
     * @param nickname o nickname do jogador
     */
    public void jogarContraRobot(String nickname) {
        wait.until(ExpectedConditions.elementToBeClickable(botaoJogarContraRobot)).click();
        pausa();
        wait.until(ExpectedConditions.visibilityOf(campoNickname)).clear();
        campoNickname.sendKeys(nickname);
        pausa();
        wait.until(ExpectedConditions.elementToBeClickable(botaoConfirmarNickname)).click();
        pausa();
    }

    /**
     * Devolve o nome do jogador mostrado no ecrã da partida.
     *
     * @return o nome do jogador
     */
    public String nomeJogador() {
        return wait.until(ExpectedConditions.visibilityOf(nomeJogador)).getText().trim();
    }

    /**
     * Devolve o nome do adversário mostrado no ecrã da partida.
     *
     * @return o nome do adversário (o robot)
     */
    public String nomeAdversario() {
        return wait.until(ExpectedConditions.visibilityOf(nomeAdversario)).getText().trim();
    }

    /**
     * Conta os pontos da grelha do tabuleiro presentes no ecrã da partida.
     *
     * @return o número de pontos da grelha (0 se o tabuleiro não aparecer)
     */
    public int pontosDoTabuleiro() {
        try {
            List<WebElement> pontos = wait.until(
                    ExpectedConditions.presenceOfAllElementsLocatedBy(PONTOS_TABULEIRO));
            return pontos.size();
        } catch (TimeoutException semTabuleiro) {
            return 0;
        }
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
