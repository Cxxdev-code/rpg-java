package testes;

import im.Rpg;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("🎲 Testes da classe Rpg")
public class TesteClasse_Rpg {

    @Test
    @DisplayName("✓ dadoInterno deve retornar valores entre 1 e 20")
    public void testeDadoInterno_RetornaValorEntre1e20() throws InterruptedException {
        Rpg rpg = new Rpg();

        for (int i = 0; i < 100; i++) {
            int resultado = rpg.dadoInterno();
            assertTrue(resultado >= 1 && resultado <= 20,
                    "O valor retornado por dadoInterno deve estar entre 1 e 20.");
        }
    }

    @Test
    @DisplayName("✓ dado deve executar sem lançar exceção e retornar valor entre 1 e 20")
    public void testeDado_SemExcecaoERetornoValido() {
        Rpg rpg = new Rpg();

        assertDoesNotThrow(() -> {
            int resultado = rpg.dado();
            assertTrue(resultado >= 1 && resultado <= 20,
                    "O valor retornado por dado deve estar entre 1 e 20.");
        });
    }
}
