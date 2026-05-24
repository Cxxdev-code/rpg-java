package testes;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import models.Inimigo;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("👹 Testes da Classe Inimigo (Construtor e Sons)")
public class TesteClasse_Inimigo {

    // ==========================================
    // ⚙️ MÉTODO AUXILIAR DE CONFIGURAÇÃO
    // ==========================================
    private Inimigo criarOrcInimigo() {
        // Criando um Orc usando o construtor completo fornecido
        return new Inimigo(
            "Garrosh",      // nome
            "Orc",          // raca
            "Machado",      // arma
            15,             // forca
            10,             // defesa
            "Fúria",        // habilidade
            120,            // vida
            8,              // agilidade
            5               // inteligencia
        );
    }

    // ==========================================
    // 🧪 CENÁRIOS DE TESTE
    // ==========================================

    @Test
    @DisplayName("✓ Construtor: Deve inicializar todos os atributos herdados corretamente")
    public void testeConstrutor_DeveSetarAtributosIniciais() {
        // Ação: Instancia o inimigo via construtor
        Inimigo orc = criarOrcInimigo();

        // Validação: Garante que os métodos herdados de Personagem guardaram os valores corretos
        assertEquals("Garrosh", orc.getNome(), "O nome inicial do inimigo está incorreto.");
        assertEquals("Orc", orc.getRaca(), "A raça inicial do inimigo está incorreta.");
        assertEquals("Machado", orc.getArma(), "A arma inicial do inimigo está incorreta.");
        assertEquals(130, orc.getVida(), "A vida inicial do inimigo está incorreta.");
        assertEquals(30, orc.getForca(), "A força inicial do inimigo está incorreta.");
        assertEquals(10, orc.getDefesa(), "A defesa inicial do inimigo está incorreta.");
        assertEquals("Fúria", orc.getHabilidade(), "A habilidade inicial do inimigo está incorreta.");
        assertEquals(8, orc.getAgilidade(), "A agilidade inicial do inimigo está incorreta.");
        assertEquals(5, orc.getInteligencia(), "A inteligência inicial do inimigo está incorreta.");
    }

    @Test
    @DisplayName("✓ Configuração de Sons: O método setSom deve rodar de forma segura")
    public void testeSetSom_ExecucaoSemExcecao() {
        Inimigo orc = criarOrcInimigo();

        // Como as variáveis de som são privadas e não possuem Getters diretos na classe Inimigo, 
        // a boa prática é testar se o preenchimento delas ocorre perfeitamente sem estourar erros.
        assertDoesNotThrow(() -> {
            orc.setSom("WRAAAAGH!", "CLANG!", "Argh...");
        }, "O método setSom não deveria lançar nenhuma exceção.");
    }

    @Test
    @DisplayName("🔊 Efeitos Sonoros: O método som deve processar os três estados de áudio e caminhos inválidos")
    public void testeSom_DeveExecutarTodosOsModos() throws InterruptedException {
        Inimigo orc = criarOrcInimigo();
        orc.setSom("WRAAAAGH!", "CLANG!", "Argh...");

        // 1. Testa o fluxo sonoro de ataque (Entra no primeiro IF)
        assertDoesNotThrow(() -> {
            orc.som("atacar");
        }, "O som de 'atacar' quebrou ou gerou exceção.");

        // 2. Testa o fluxo sonoro de morte (Entra no segundo IF)
        assertDoesNotThrow(() -> {
            orc.som("morrer");
        }, "O som de 'morrer' quebrou ou gerou exceção.");

        // 3. Testa o fluxo sonoro de defesa (Entra no terceiro IF)
        assertDoesNotThrow(() -> {
            orc.som("defender");
        }, "O som de 'defender' quebrou ou gerou exceção.");

        // 4. Caçador de Cobertura: Testa uma String que não ativa nenhum IF
        // Garante que o método lida com entradas inválidas silenciosamente sem quebrar o jogo
        assertDoesNotThrow(() -> {
            orc.som("rugir_aleatorio");
        }, "Passar uma ação de som inválida não deveria estourar erros.");
    }
} 
    

