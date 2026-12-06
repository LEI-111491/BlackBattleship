package iscteiul.ista.blackbattleship.partidacontrarobot.tests;

import iscteiul.ista.blackbattleship.partidacontrarobot.pages.PaginaInicial;
import iscteiul.ista.blackbattleship.partidacontrarobot.pages.PaginaPartida;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.exactText;

/**
 * Testes de aceitação (Selenide) da user story US3:
 * <i>Como jogador, quero que os meus navios sejam posicionados automaticamente no tabuleiro,
 * para poder começar a atacar de imediato.</i>
 */
@Feature("Partida contra o robot")
@Story("US3: navios posicionados automaticamente")
public class UserStory3Test extends TesteBase {

    @Test
    @DisplayName("US3: o tabuleiro \"Your boats\" aparece com os navios já colocados")
    void naviosJaColocados() {
        PaginaPartida partida = PaginaInicial.abrir().jogarContraRobot(NICKNAME);

        partida.tituloTabuleiroJogador().shouldHave(exactText("Your boats"));
        partida.naviosJogador().shouldHave(sizeGreaterThan(0));
    }

    @Test
    @DisplayName("US3: a mensagem \"Attack your opponent!\" indica que a partida começou")
    void partidaComecou() {
        PaginaPartida partida = PaginaInicial.abrir().jogarContraRobot(NICKNAME);

        partida.mensagemAtaque().shouldHave(exactText("Attack your opponent!"), Duration.ofSeconds(30));
    }
}
