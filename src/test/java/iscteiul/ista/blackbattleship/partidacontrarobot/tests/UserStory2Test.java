package iscteiul.ista.blackbattleship.partidacontrarobot.tests;

import iscteiul.ista.blackbattleship.partidacontrarobot.pages.PaginaInicial;
import iscteiul.ista.blackbattleship.partidacontrarobot.pages.PaginaPartida;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Condition.visible;

/**
 * Testes de aceitação (Selenide) da user story US2:
 * <i>Como jogador, quero jogar contra um robot, para poder jogar a qualquer momento
 * sem depender de outra pessoa.</i>
 * <p>
 * O nome do robot pode mudar entre partidas (na gravação era "Paper Man"), por isso verifica-se
 * que existe um adversário com nome e que é diferente do jogador.
 */
@Feature("Partida contra o robot")
@Story("US2: jogar contra o robot")
public class UserStory2Test extends TesteBase {

    @Test
    @DisplayName("US2: a partida contra o robot tem um adversário diferente do jogador")
    void adversarioERobot() {
        PaginaPartida partida = PaginaInicial.abrir().jogarContraRobot(NICKNAME);

        partida.nomeAdversario().shouldBe(visible).shouldNotBe(exactText("")).shouldHave(not(exactText(NICKNAME)));
    }

    @Test
    @DisplayName("US2: a partida começa logo, sem esperar por outro jogador (o tabuleiro aparece)")
    void tabuleiroAparece() {
        PaginaPartida partida = PaginaInicial.abrir().jogarContraRobot(NICKNAME);

        partida.pontosTabuleiros().shouldHave(sizeGreaterThan(0));
    }
}
