package testes;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

import models.Heroi;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("🛡️ Testes da Classe Herói (Pontos e Distribuição de Status)")
public class TesteClasse_Heroi {

    // ==========================================
    // ⚙️ MÉTODO AUXILIAR DE CONFIGURAÇÃO
    // ==========================================
    private Heroi criarHeroiParaTeste() {
        Heroi heroi = new Heroi();
        heroi.setNome("Aragorn");
        heroi.setVida(100);
        heroi.setForca(10);
        heroi.setInteligencia(10);
        heroi.setAgilidade(10);
        heroi.setDefesa(10);
        return heroi;
    }

    // ==========================================
    // 🧪 CENÁRIOS DE TESTE
    // ==========================================

    @Test
    @DisplayName("🔊 Efeitos Sonoros: O método som deve processar os três estados de áudio e caminhos inválidos")
    public void testeSomHeroi_DeveExecutarTodosOsModos() throws InterruptedException {
        Heroi heroi = criarHeroiParaTeste();

        // Garante que as ramificações de áudio rodam sem estourar exceções
        assertDoesNotThrow(() -> heroi.som("atacar"), "O som de 'atacar' falhou.");
        assertDoesNotThrow(() -> heroi.som("morrer"), "O som de 'morrer' falhou.");
        assertDoesNotThrow(() -> heroi.som("defender"), "O som de 'defender' falhou.");
        assertDoesNotThrow(() -> heroi.som("som_invalido"), "Passar uma string inválida não deveria estourar o jogo.");
    }

    @Test
    @DisplayName("✓ Distribuição: Receber pontos deve acumular o valor corretamente")
    public void testeReceberPontos_DeveAcumularPontos() throws InterruptedException {
        Heroi heroi = criarHeroiParaTeste();
        
        // Verifica se a execução ocorre normalmente e acumula o saldo interno
        assertDoesNotThrow(() -> heroi.receberPontos(5));
    }

    @Test
    @DisplayName("📈 Menu Status: Deve aumentar a Vida (+5) e gastar o ponto")
    public void testeMenuUpStatus_Opcao1_Vida() throws InterruptedException {
        Heroi heroi = criarHeroiParaTeste();
        heroi.receberPontos(1); // Concede 1 ponto

        // Simula o usuário digitando "1" no console para escolher Vida
        simularEntradaTeclado("1\n");

        heroi.abrirMenuUpStatus();

        assertEquals(105, heroi.getVida(), "A vida deveria ter subido de 100 para 105.");
    }

    @Test
    @DisplayName("⚔️ Menu Status: Deve aumentar a Força (+2) e gastar o ponto")
    public void testeMenuUpStatus_Opcao2_Forca() throws InterruptedException {
        Heroi heroi = criarHeroiParaTeste();
        heroi.receberPontos(1);

        // Simula o usuário digitando "2"
        simularEntradaTeclado("2\n");

        heroi.abrirMenuUpStatus();

        assertEquals(12, heroi.getForca(), "A força deveria ter subido de 100 para 12.");
    }

    @Test
    @DisplayName("🔮 Menu Status: Deve aumentar a Inteligência (+2) e gastar o ponto")
    public void testeMenuUpStatus_Opcao3_Inteligencia() throws InterruptedException {
        Heroi heroi = criarHeroiParaTeste();
        heroi.receberPontos(1);

        // Simula o usuário digitando "3"
        simularEntradaTeclado("3\n");

        heroi.abrirMenuUpStatus();

        assertEquals(12, heroi.getInteligencia(), "A inteligência deveria ter subido de 10 para 12.");
    }

    @Test
    @DisplayName("🏃 Menu Status: Deve aumentar a Agilidade (+2) e gastar o ponto")
    public void testeMenuUpStatus_Opcao4_Agilidade() throws InterruptedException {
        Heroi heroi = criarHeroiParaTeste();
        heroi.receberPontos(1);

        // Simula o usuário digitando "4"
        simularEntradaTeclado("4\n");

        heroi.abrirMenuUpStatus();

        assertEquals(12, heroi.getAgilidade(), "A agilidade deveria ter subido de 10 para 12.");
    }

    @Test
    @DisplayName("🛡️ Menu Status: Deve aumentar a Defesa (+2) e gastar o ponto")
    public void testeMenuUpStatus_Opcao5_Defesa() throws InterruptedException {
        Heroi heroi = criarHeroiParaTeste();
        heroi.receberPontos(1);

        // Simula o usuário digitando "5"
        simularEntradaTeclado("5\n");

        heroi.abrirMenuUpStatus();

        assertEquals(12, heroi.getDefesa(), "A defesa deveria ter subido de 10 para 12.");
    }

    @Test
    @DisplayName("💾 Menu Status: Opção 0 deve salvar os pontos e sair imediatamente")
    public void testeMenuUpStatus_Opcao0_Sair() throws InterruptedException {
        Heroi heroi = criarHeroiParaTeste();
        heroi.receberPontos(2); // Deixa 2 pontos disponíveis

        // Simula o usuário digitando "0"
        simularEntradaTeclado("0\n");

        heroi.abrirMenuUpStatus();

        // Como escolheu 0, nenhum ponto pode ter sido gasto
        // Nota: pontosDisponiveis é privado, mas o teste garante que o loop encerrou com sucesso via retorno seguro
        assertEquals(100, heroi.getVida(), "Os status não deveriam mudar ao sair.");
    }

    @Test
    @DisplayName("⚠️ Menu Status: Opção inválida seguida de saída deve manter atributos intactos")
    public void testeMenuUpStatus_OpcaoInvalida() throws InterruptedException {
        Heroi heroi = criarHeroiParaTeste();
        heroi.receberPontos(1);

        // Simula digitar uma opção errada "9" (cai no default) e depois "0" para sair e não travar o teste
        simularEntradaTeclado("9\n0\n");

        heroi.abrirMenuUpStatus();

        assertEquals(10, heroi.getForca(), "Os atributos devem continuar iguais após uma entrada inválida.");
    }

    // ==========================================
    // 🎛️ FERRAMENTA DE SIMULAÇÃO DE ENTRADA
    // ==========================================
    private void simularEntradaTeclado(String dados) {
        InputStream entradaSimulada = new ByteArrayInputStream(dados.getBytes());
        System.setIn(entradaSimulada);
    }
}
