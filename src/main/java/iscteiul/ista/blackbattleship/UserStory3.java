package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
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
 * Page Object Class da user story US3: navios posicionados automaticamente no tabuleiro.
 * <p>
 * Cenário {@code UserStoryTest3} gravado no Selenium IDE ({@code TestSuite_111491.side}):
 * abrir a página da batalha naval, aceitar os cookies, escolher "Play vs robot", escrever e
 * confirmar o nickname e, no ecrã da partida, observar o tabuleiro "Your boats" com os navios
 * já colocados e a mensagem "Attack your opponent!".
 * <p>
 * Esta classe contém apenas as operações sobre os localizadores CSS/XPath da página;
 * as verificações (asserções) ficam na Page Test Class {@code UserStory3Test}.
 */
public class UserStory3 {

    /** Endereço da página da batalha naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Pausa entre ações, para a execução se parecer com a de uma pessoa. */
    private static final long PAUSA_MS = 1000;

    /** Botão "Consent" do aviso de cookies. */
    private static final By BOTAO_COOKIES = By.xpath("//button[contains(@class,'fc-cta-consent')]");

    /**
     * Células com navios no tabuleiro do jogador. Na gravação foi usada a célula
     * {@code .cell-6-2}; como os navios são colocados ao acaso em cada partida,
     * procura-se qualquer célula com navio dentro do tabuleiro do jogador.
     */
    private static final By NAVIOS_DO_JOGADOR = By.cssSelector(".current-player .magictime");

    /** Título do tabuleiro do jogador ("Your boats"). */
    private static final By TITULO_TABULEIRO_JOGADOR = By.cssSelector(".current-player .header");

    /** Mensagem que indica que é a vez de atacar ("Attack your opponent!"). */
    private static final By MENSAGEM_ATAQUE = By.cssSelector(".attack-text");

    /** Tempo máximo de espera pelo ecrã da partida (o robot pode jogar primeiro). */
    private static final Duration ESPERA_PARTIDA = Duration.ofSeconds(30);

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botão "Play vs robot" (segundo botão do menu de jogo). */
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
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Abre a página da batalha naval com a janela maximizada.
     * Com uma janela pequena o site esconde os títulos dos tabuleiros ("Your boats")
     * e a mensagem de ataque, por isso a janela tem de estar maximizada.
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
     * Inicia uma partida contra o robot: escolhe "Play vs robot", escreve o nickname e confirma-o.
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
     * Devolve o título do tabuleiro do jogador.
     *
     * @return o texto do título (esperado: "Your boats")
     */
    public String tituloTabuleiroJogador() {
        return textoQuandoAparecer(TITULO_TABULEIRO_JOGADOR, "Your boats");
    }

    /**
     * Conta as células com navios no tabuleiro do jogador.
     *
     * @return o número de células com navio (0 se não houver navios colocados)
     */
    public int celulasComNavio() {
        try {
            return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(NAVIOS_DO_JOGADOR)).size();
        } catch (TimeoutException semNavios) {
            return 0;
        }
    }

    /**
     * Devolve a mensagem que indica a vez de atacar.
     *
     * @return o texto da mensagem (esperado: "Attack your opponent!")
     */
    public String mensagemAtaque() {
        return textoQuandoAparecer(MENSAGEM_ATAQUE, "Attack your opponent!");
    }

    /**
     * Espera até o elemento indicado mostrar o texto esperado e devolve o texto que ele tem.
     * Se o texto não aparecer dentro do tempo de espera, devolve o texto atual do elemento
     * (ou uma string vazia, se o elemento não existir), para a asserção mostrar o que se obteve.
     *
     * @param localizador o localizador do elemento
     * @param esperado    o texto esperado
     * @return o texto do elemento
     */
    private String textoQuandoAparecer(By localizador, String esperado) {
        try {
            new WebDriverWait(driver, ESPERA_PARTIDA)
                    .until(ExpectedConditions.textToBePresentInElementLocated(localizador, esperado));
        } catch (TimeoutException textoNaoApareceu) {
            // segue para devolver o texto atual
        }
        List<WebElement> elementos = driver.findElements(localizador);
        return elementos.isEmpty() ? "" : elementos.get(0).getText().trim();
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
