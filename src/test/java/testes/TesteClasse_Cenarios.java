package testes;

import im.Cenarios;
import im.Rpg;
import models.Heroi;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("🧭 Testes da classe Cenarios")
public class TesteClasse_Cenarios {

    private static class CenariosTeste extends Cenarios {
        public CenariosTeste(Heroi jogador, Rpg rolagem) throws InterruptedException {
            super(jogador, rolagem);
        }

        @Override
        public void cenario2() {
            // Subclasse de teste evita a execução interativa do cenário real.
        }
    }

    @Test
    @DisplayName("✓ Construtor de Cenarios deve funcionar quando cenario2 é sobrescrito")
    public void testeConstrutor_ComOverrideCenario2() {
        Heroi jogador = new Heroi();
        jogador.setNome("Teste");
        Rpg rolagem = new Rpg();

        assertDoesNotThrow(() -> new CenariosTeste(jogador, rolagem));
    }

    @Test
    @DisplayName("🌲 Cenario 3: usar habilidade deve derrotar o inimigo quando escolha for 1")
    public void testeCenario3_UsarHabilidade() throws InterruptedException {
        Heroi jogador = new Heroi();
        jogador.setNome("Herói");
        jogador.setForca(20);
        jogador.setArma("Espada");
        jogador.setHabilidade("Golpe Forte");
        jogador.setRaca("Humano");

        Rpg rolagem = new Rpg();
        CenariosTeste cenario = new CenariosTeste(jogador, rolagem);

        boolean resultado = cenario.cenario3Escolha(jogador, rolagem, "1", 20);
        assertTrue(resultado, "A habilidade deveria derrotar o inimigo no cenário 3 com dado crítico.");
    }

    @Test
    @DisplayName("🌙 Cenario 4: escolher se esconder deve retornar verdadeiro quando a rolagem e agilidade são altas")
    public void testeCenario4_EsconderSe() throws InterruptedException {
        Heroi jogador = new Heroi();
        jogador.setNome("Herói");
        jogador.setAgilidade(16);
        jogador.setRaca("Elfo");

        Rpg rolagem = new Rpg();
        CenariosTeste cenario = new CenariosTeste(jogador, rolagem);

        boolean resultado = cenario.cenario4Escolha(jogador, rolagem, "2", 1);
        assertTrue(resultado, "A escolha de se esconder deveria passar quando agilidade e rolagem são altas.");
    }

    @Test
    @DisplayName("🔥 Cenario 5: usar habilidade no guardião deve derrotar o inimigo com dano extra")
    public void testeCenario5_UsarHabilidade() throws InterruptedException {
        Heroi jogador = new Heroi();
        jogador.setNome("Herói");
        jogador.setForca(18);
        jogador.setArma("Machado");
        jogador.setHabilidade("Fúria Orc");
        jogador.setRaca("Orc");

        Rpg rolagem = new Rpg();
        CenariosTeste cenario = new CenariosTeste(jogador, rolagem);

        boolean resultado = cenario.cenario5Escolha(jogador, rolagem, "1", 18);
        assertTrue(resultado, "A habilidade Fúria Orc deveria derrotar o guardião no cenário 5.");
    }
}
