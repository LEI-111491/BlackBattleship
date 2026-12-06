package iscteiul.ista.blackbattleship.partidacontrarobot.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Step;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;

/**
 * Página-objeto (Page Object Model) da página inicial da batalha naval do papergames.io,
 * com o aviso de cookies, o menu de jogo e a janela de escolha do nickname.
 * <p>
 * Os elementos são inicializados pelo Page Factory do Selenide ({@link Selenide#open(String, Class)}
 * e {@link Selenide#page(Class)}), a partir das anotações {@link FindBy}.
 */
public class PaginaInicial {

    /** Endereço da página da batalha naval. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Botão "Consent" do aviso de cookies. */
    @FindBy(xpath = "//button[contains(@class,'fc-cta-consent')]")
    private SelenideElement botaoCookies;

    /** Opção "Play vs robot" (segundo botão do menu de jogo). */
    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement botaoJogarContraRobot;

    /** Campo de texto do nickname, na janela de registo como convidado. */
    @FindBy(css = ".input-xl")
    private SelenideElement campoNickname;

    /** Botão "Continue" que confirma o nickname. */
    @FindBy(xpath = "//button[@type='submit' and contains(.,'Continue')]")
    private SelenideElement botaoContinue;

    /**
     * Abre a página da batalha naval.
     *
     * @return a página inicial, com os elementos inicializados
     */
    @Step("Abrir a página da batalha naval")
    public static PaginaInicial abrir() {
        return Selenide.open(URL, PaginaInicial.class);
    }

    /**
     * Aceita os cookies do site, se o aviso aparecer.
     * O aviso pode não aparecer (por exemplo, fora da União Europeia), por isso a sua ausência não é um erro.
     *
     * @return esta página, para encadear ações
     */
    @Step("Aceitar os cookies do site")
    public PaginaInicial aceitarCookies() {
        try {
            botaoCookies.shouldBe(visible, Duration.ofSeconds(5)).click();
        } catch (UIAssertionError semAviso) {
            // não apareceu o aviso de cookies: nada a fazer
        }
        return this;
    }

    /**
     * Escolhe a opção de jogar contra o robot.
     *
     * @return esta página, para encadear ações
     */
    @Step("Escolher jogar contra o robot")
    public PaginaInicial escolherJogarContraRobot() {
        botaoJogarContraRobot.shouldBe(visible).click();
        return this;
    }

    /**
     * Devolve o campo do nickname, para os testes verificarem se está visível.
     *
     * @return o campo do nickname
     */
    public SelenideElement campoNickname() {
        return campoNickname;
    }

    /**
     * Escreve o nickname e confirma-o com "Continue", o que inicia a partida.
     *
     * @param nickname o nickname do jogador
     * @return a página da partida, com os elementos inicializados
     */
    @Step("Escrever e confirmar o nickname {nickname}")
    public PaginaPartida confirmarNickname(String nickname) {
        campoNickname.shouldBe(visible).setValue(nickname);
        botaoContinue.click();
        return Selenide.page(PaginaPartida.class);
    }

    /**
     * Atalho para o caminho completo até à partida contra o robot.
     *
     * @param nickname o nickname do jogador
     * @return a página da partida
     */
    @Step("Iniciar uma partida contra o robot com o nickname {nickname}")
    public PaginaPartida jogarContraRobot(String nickname) {
        return aceitarCookies().escolherJogarContraRobot().confirmarNickname(nickname);
    }
}
