    package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class da user story US4: disparar sobre o tabuleiro adversário e ver o resultado.
 * <p>
 * Cenário {@code UserStoryTest4} gravado no Selenium IDE ({@code TestSuite_111491.side}):
 * abrir a página da batalha naval, aceitar os cookies, escolher jogar contra o robot, escrever e
 * confirmar o nickname, disparar sobre uma célula do tabuleiro adversário e verificar que a célula
 * ficou marcada com o resultado do tiro.
 * <p>
 * Na gravação o tiro ficou associado ao localizador {@code .hover} (o realce que aparece quando o
 * rato está sobre uma célula) e o resultado foi um tiro na água ({@code .no-hit > .circle}).
 * Aqui o tiro é feito movendo o rato para um ponto da grelha do adversário e clicando, como faria
 * uma pessoa, e o resultado aceita água ({@code no-hit}) ou acerto ({@code hit}), porque a posição
 * dos navios do robot muda em cada partida.
 * <p>
 * Esta classe contém apenas as operações sobre os localizadores CSS/XPath da página;
 * as verificações (asserções) ficam na Page Test Class {@code UserStory4Test}.
 */
public class UserStory4 {

    /** Endereço da página da batalha naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Pausa entre ações, para a execução se parecer com a de uma pessoa. */
    private static final long PAUSA_MS = 1000;

    /** Tempo máximo de espera pela vez de jogar (o robot pode jogar primeiro). */
    private static final Duration ESPERA_PARTIDA = Duration.ofSeconds(30);

    /** Botão "Consent" do aviso de cookies. */
    private static final By BOTAO_COOKIES = By.xpath("//button[contains(@class,'fc-cta-consent')]");

    /** Mensagem que indica que é a vez de atacar ("Attack your opponent!"). */
    private static final By MENSAGEM_ATAQUE = By.cssSelector(".attack-text");

    /** Pontos da grelha do tabuleiro adversário (fora do tabuleiro do jogador, {@code .current-player}). */
    private static final By PONTOS_ADVERSARIO = By.xpath(
            "//*[contains(@class,'intersection') and not(ancestor::*[contains(@class,'current-player')])]");

    /** Células do tabuleiro adversário já marcadas com o resultado de um tiro (água ou acerto). */
    private static final By CELULAS_MARCADAS_ADVERSARIO = By.xpath(
            "//*[(contains(concat(' ',normalize-space(@class),' '),' no-hit ')"
                    + " or contains(concat(' ',normalize-space(@class),' '),' hit '))"
                    + " and not(ancestor::*[contains(@class,'current-player')])]");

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

    /**
     * Cria a página-objeto e inicializa os elementos anotados com {@link FindBy}.
     *
     * @param driver o WebDriver usado nos testes
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Abre a página da batalha naval com a janela maximizada
     * (com uma janela pequena o site esconde partes do ecrã da partida).
     */
    public void abrirPagina() {
        driver.manage().window().maximize();
        driver.get(URL);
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
     * Espera até ser a vez do jogador, isto é, até aparecer a mensagem "Attack your opponent!".
     *
     * @return {@code true} se a mensagem apareceu dentro do tempo de espera
     */
    public boolean esperarVezDeAtacar() {
        try {
            new WebDriverWait(driver, ESPERA_PARTIDA)
                    .until(ExpectedConditions.textToBePresentInElementLocated(MENSAGEM_ATAQUE, "Attack your opponent!"));
            return true;
        } catch (TimeoutException naoChegouAVez) {
            return false;
        }
    }

    /**
     * Conta as células do tabuleiro adversário marcadas com o resultado de um tiro.
     *
     * @return o número de células marcadas (água ou acerto)
     */
    public int celulasMarcadas() {
        return driver.findElements(CELULAS_MARCADAS_ADVERSARIO).size();
    }

    /**
     * Dispara sobre a primeira célula do tabuleiro adversário: move o rato para o ponto da grelha
     * (o que faz aparecer o realce {@code .hover} gravado no Selenium IDE) e clica.
     */
    public void dispararPrimeiraCelula() {
        List<WebElement> pontos = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(PONTOS_ADVERSARIO));
        new Actions(driver).moveToElement(pontos.get(0)).pause(Duration.ofMillis(300)).click().perform();
        pausa();
    }

    /**
     * Espera que apareça pelo menos uma célula marcada no tabuleiro adversário
     * e devolve o resultado do primeiro tiro.
     *
     * @return "água" se o tiro falhou, "acerto" se acertou num navio, ou uma string vazia se nenhuma célula foi marcada
     */
    public String resultadoDoTiro() {
        try {
            WebElement marcada = wait.until(ExpectedConditions.presenceOfElementLocated(CELULAS_MARCADAS_ADVERSARIO));
            String classes = " " + marcada.getAttribute("class") + " ";
            return classes.contains(" no-hit ") ? "água" : "acerto";
        } catch (TimeoutException semMarca) {
            return "";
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
