package iscteiul.ista.blackbattleship.partidacontrarobot.tests;

import iscteiul.ista.blackbattleship.partidacontrarobot.pages.PaginaInicial;
import iscteiul.ista.blackbattleship.partidacontrarobot.pages.PaginaPartida;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;

/**
 * Testes de aceitação (Selenide) da user story US1:
 * <i>Como jogador, quero escolher um nickname antes de jogar, para ser identificado
 * pelos adversários sem ter de criar conta.</i>
 */
@Feature("Partida contra o robot")
@Story("US1: escolher o nickname")
public class UserStory1Test extends TesteBase {

    @Test
    @DisplayName("US1: ao escolher jogar contra o robot, o jogo pede um nickname")
    void pedeNicknameAntesDeJogar() {
        PaginaInicial inicial = PaginaInicial.abrir().aceitarCookies().escolherJogarContraRobot();

        inicial.campoNickname().shouldBe(visible);
    }

    @Test
    @DisplayName("US1: o nickname escolhido aparece no ecrã da partida")
    void nicknameApareceNaPartida() {
        PaginaPartida partida = PaginaInicial.abrir().jogarContraRobot(NICKNAME);

        partida.nomeJogador().shouldHave(exactText(NICKNAME));
    }
}
