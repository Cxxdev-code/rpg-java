package testes;

import im.Main;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("🧩 Testes da classe Main")
public class TesteClasse_Main {

    @Test
    @DisplayName("✓ Deve expor o método main público e estático")
    public void testeMainSignature_PublicoEstatico() {
        assertDoesNotThrow(() -> {
            Method mainMethod = Main.class.getMethod("main", String[].class);
            assertTrue(Modifier.isPublic(mainMethod.getModifiers()), "O método main deve ser público.");
            assertTrue(Modifier.isStatic(mainMethod.getModifiers()), "O método main deve ser estático.");
        });
    }
}
