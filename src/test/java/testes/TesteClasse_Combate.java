package testes;

import im.Combate;
import im.Rpg;
import models.Heroi;
import models.Inimigo;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@DisplayName("⚔️ Testes da classe Combate")
public class TesteClasse_Combate {

    @Test
    @DisplayName("✓ fichaCombate não deve lançar exceção com herói e inimigo válidos")
    public void testeFichaCombate_SemExcessao() {
        Heroi jogador = new Heroi();
        jogador.setNome("Herói");
        jogador.setVida(100);
        jogador.setForca(10);
        jogador.setDefesa(5);
        jogador.setArma("Espada");
        jogador.setRaca("Humano");

        Inimigo inimigo = new Inimigo("Goblin", "Humanoide", "Adaga", 8, 4, "Ataque Surpresa", 80, 6, 4);
        inimigo.setSom("Grr...", "Agh!", "Ugh...");

        Combate combate = new Combate(jogador, inimigo, new Rpg());

        assertDoesNotThrow(() -> combate.fichaCombate(jogador.getVida(), inimigo.getVida()));
    }
}
