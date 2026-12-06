package iscteiul.ista.blackbattleship.partidacontrarobot.tests;

import iscteiul.ista.blackbattleship.partidacontrarobot.pages.PaginaInicial;
import iscteiul.ista.blackbattleship.partidacontrarobot.pages.PaginaPartida;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.or;

/**
 * Testes de aceitação (Selenide) da user story US4:
 * <i>Como jogador, quero disparar sobre as células do tabuleiro adversário e ver o resultado
 * de cada tiro, para saber se acertei num navio ou na água.</i>
 * <p>
 * Os navios do robot mudam de posição em cada partida, por isso o resultado aceite é água
 * ({@code no-hit}) ou acerto ({@code hit}).
 */
@Feature("Partida contra o robot")
@Story("US4: disparar e ver o resultado")
public class UserStory4Test extends TesteBase {

    private PaginaPartida partida;

    /** Inicia a partida contra o robot e espera pela vez de atacar (o robot pode jogar primeiro). */
    @BeforeEach
    void iniciarPartida() {
        partida = PaginaInicial.abrir().jogarContraRobot(NICKNAME);
        partida.mensagemAtaque().shouldHave(exactText("Attack your opponent!"), Duration.ofSeconds(30));
    }

    @Test
    @DisplayName("US4: disparar sobre uma célula do adversário regista um tiro")
    void disparoRegistaTiro() {
        partida.celulasMarcadasAdversario().shouldHave(size(0));

        partida.dispararPrimeiraCelula();

        partida.celulasMarcadasAdversario().shouldHave(size(1));
    }

    @Test
    @DisplayName("US4: a célula atingida fica marcada como acerto ou água")
    void celulaFicaMarcadaComResultado() {
        partida.dispararPrimeiraCelula();

        partida.celulasMarcadasAdversario().first()
                .shouldHave(or("água ou acerto", cssClass("no-hit"), cssClass("hit")));
    }
}
