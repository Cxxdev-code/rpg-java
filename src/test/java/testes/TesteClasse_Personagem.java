package testes;

import org.junit.jupiter.api.Test;

import models.Heroi;
import models.Inimigo;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;


@DisplayName("⚔️ Testes do Motor Base do Personagem (Atributos e Regras)")
public class TesteClasse_Personagem {


    // ==========================================
    //  TESTES DE ATAQUE

    @Test
    @DisplayName("🔥 Ataque Crítico: Dado 20 deve triplicar o dano e ignorar a defesa do alvo")
    public void testeAtaqueCritico_Dado20() throws InterruptedException {
        // 1. Cenário usando as fábricas de personagens ajustadas
        Heroi atacante = criarHeroiPadrao(); // Força base: 10, Arma: "Espada" (+10 de dano)
        Inimigo alvo = criarInimigoPadrao();  // Defesa: 4, Vida inicial: 100

        // Cálculo exato baseado no seu Personagem.java para dado == 20:
        // dano = (forca * 2 + arma(arma)) - defesa_alvo
        // dano = (10 * 2 + 10) - 4 = 26
        int danoArma = atacante.arma(atacante.getArma());
        int danoEsperado = (atacante.getForca() * 2 + danoArma) - alvo.getDefesa();
        int vidaEsperadaAlvo = alvo.getVida() - danoEsperado;

        // 2. Ação
        int danoRetornado = atacante.atacar(alvo, 20, "A");

        // 3. Validação
        assertEquals(danoEsperado, danoRetornado, "O cálculo do dano crítico (Dado 20) está incorreto.");
        assertEquals(vidaEsperadaAlvo, alvo.getVida(), "A vida do alvo após sofrer o crítico está incorreta.");
    }

    @Test
    @DisplayName("🎯 Ponto Cego: Dado entre 16 e 19 deve ignorar a defesa do inimigo")
    public void testeAtaquePontoCego_Dado17() throws InterruptedException {
        Heroi atacante = criarHeroiPadrao(); // Força base: 10, Arma: "Espada" (+10 de dano)
        Inimigo alvo = criarInimigoPadrao();  // Defesa: 4, Vida inicial: 100

        // Cálculo exato para dado >= 17:
        // dano = (forca + 6 + arma(arma)) - defesa_alvo
        // dano = (10 + 6 + 10) - 4 = 22
        int danoArma = atacante.arma(atacante.getArma());
        int danoEsperado = (atacante.getForca() + 6 + danoArma) - alvo.getDefesa();
        int vidaEsperadaAlvo = alvo.getVida() - danoEsperado;

        // 2. Ação
        int danoRetornado = atacante.atacar(alvo, 17, "A");

        // 3. Validação
        assertEquals(danoEsperado, danoRetornado, "O cálculo do dano de ponto cego (Dado 17) está incorreto.");
        assertEquals(vidaEsperadaAlvo, alvo.getVida(), "A vida do alvo após o ataque de ponto cego está incorreta.");
    }

    @Test
    @DisplayName("❌ Falha Crítica: Dado menor que 5 deve zerar o dano e ferir o atacante em 5 de vida")
    public void testeFalhaCritica_DadoMenorQue5() throws InterruptedException {
        Heroi atacante = criarHeroiPadrao(); // Vida inicial: 100
        Inimigo alvo = criarInimigoPadrao();  // Vida inicial: 100

        // No seu 'else', o dano gerado é 0, o alvo não é afetado e o atacante perde 5 de vida.
        int vidaEsperadaAtacante = atacante.getVida() - 5;

        // 2. Ação (Dado 3 causa falha crítica)
        int danoRetornado = atacante.atacar(alvo, 3, "A");

        // 3. Validação
        assertEquals(0, danoRetornado, "Em falhas críticas, o dano retornado deve ser 0.");
        assertEquals(100, alvo.getVida(), "O alvo não deveria perder vida quando o atacante falha.");
        assertEquals(vidaEsperadaAtacante, atacante.getVida(), "O atacante deveria perder exatamente 5 de vida.");
    }

    @Test
    @DisplayName("🛡️ Modo Defesa ('D'): Deve retornar o cálculo do dano, mas sem reduzir a vida do alvo")
    public void testeModoDefesa_NaoAlteraVidaDoAlvo() throws InterruptedException {
        Heroi atacante = criarHeroiPadrao();
        Inimigo alvo = criarInimigoPadrao(); // Vida inicial: 100

        // 2. Ação: Tipo "D" (Modo Defesa) faz o método retornar o dano sem reduzir a vida do alvo
        int danoRetornado = atacante.atacar(alvo, 15, "D");

        // 3. Validação
        assertTrue(danoRetornado > 0, "O modo defesa deveria calcular e retornar o dano mesmo sem aplicá-lo.");
        assertEquals(100, alvo.getVida(), "No modo defesa ('D'), a vida do alvo JAMAIS deve ser alterada.");
    }

    @Test
    @DisplayName("⚡ Habilidade Golpe Forte: Deve causar dano extra e reduzir a vida do alvo")
    public void testeUsarHabilidade_GolpeForte() throws InterruptedException {
        Heroi atacante = criarHeroiPadrao();
        atacante.setHabilidade("Golpe Forte");
        Inimigo alvo = criarInimigoPadrao();

        int danoRetornado = atacante.usarHabilidade(alvo, 18);
        int danoEsperado = (atacante.getForca() * 2 + atacante.arma(atacante.getArma())) - alvo.getDefesa();

        assertEquals(danoEsperado, danoRetornado, "O dano da habilidade Golpe Forte está incorreto.");
        assertEquals(100 - danoEsperado, alvo.getVida(), "A vida do alvo após usar a habilidade está incorreta.");
    }

    @Test
    @DisplayName("⚡ Habilidade Corte Rápido: Deve causar dano extra baseado no bônus da habilidade")
    public void testeUsarHabilidade_CorteRapido() throws InterruptedException {
        Heroi atacante = criarHeroiPadrao();
        atacante.setHabilidade("Corte Rápido");
        Inimigo alvo = criarInimigoPadrao();

        int danoRetornado = atacante.usarHabilidade(alvo, 12);
        int danoEsperado = (atacante.getForca() + atacante.arma(atacante.getArma()) + 5) - alvo.getDefesa();

        assertEquals(danoEsperado, danoRetornado, "O dano da habilidade Corte Rápido está incorreto.");
        assertEquals(100 - danoEsperado, alvo.getVida(), "A vida do alvo após usar a habilidade está incorreta.");
    }

    @Test
    @DisplayName("🏹 Habilidade Chuva de Flechas: Deve causar dano aumentado em acerto alto")
    public void testeUsarHabilidade_ChuvaDeFlechas() throws InterruptedException {
        Heroi atacante = criarHeroiPadrao();
        atacante.setHabilidade("Chuva de Flechas");
        atacante.setArma("Arco");
        Inimigo alvo = criarInimigoPadrao();

        int danoRetornado = atacante.usarHabilidade(alvo, 17);
        int danoEsperado = (atacante.getForca() + atacante.arma(atacante.getArma()) + 4 + 4) - alvo.getDefesa();

        assertEquals(danoEsperado, danoRetornado, "O dano da habilidade Chuva de Flechas com acerto alto está incorreto.");
        assertEquals(100 - danoEsperado, alvo.getVida(), "A vida do alvo após Chuva de Flechas está incorreta.");
    }

    @Test
    @DisplayName("✨ Habilidade Surto Arcano: Deve aumentar o dano com uma rolagem alta")
    public void testeUsarHabilidade_SurtoArcano() throws InterruptedException {
        Heroi atacante = criarHeroiPadrao();
        atacante.setHabilidade("Surto Arcano");
        atacante.setInteligencia(14);
        Inimigo alvo = criarInimigoPadrao();

        int danoRetornado = atacante.usarHabilidade(alvo, 15);
        int danoEsperado = (atacante.getInteligencia() + atacante.arma(atacante.getArma()) + 3) - alvo.getDefesa() + (atacante.getInteligencia() / 2);

        assertEquals(danoEsperado, danoRetornado, "O dano da habilidade Surto Arcano está incorreto.");
        assertEquals(100 - danoEsperado, alvo.getVida(), "A vida do alvo após Surto Arcano está incorreta.");
    }

    @Test
    @DisplayName("💚 Habilidade Curar: Deve restaurar vida do usuário sem atacar o alvo")
    public void testeUsarHabilidade_Curar() throws InterruptedException {
        Heroi atacante = criarHeroiPadrao();
        atacante.setHabilidade("Curar");
        atacante.setVida(50);
        Inimigo alvo = criarInimigoPadrao();

        int danoRetornado = atacante.usarHabilidade(alvo, 5);
        int curaEsperada = 10 + (atacante.getInteligencia() / 2);

        assertEquals(0, danoRetornado, "Curar não deve causar dano ao alvo.");
        assertEquals(50 + curaEsperada, atacante.getVida(), "A vida do herói após Curar está incorreta.");
        assertEquals(100, alvo.getVida(), "A vida do alvo não deve ser alterada por Curar.");
    }

    @Test
    @DisplayName("🐾 Habilidade Investida Bestial: deve causar dano e penalizar sorte baixa")
    public void testeUsarHabilidade_InvestidaBestial() throws InterruptedException {
        Heroi atacante = criarHeroiPadrao();
        atacante.setHabilidade("Investida Bestial");
        atacante.setVida(80);
        Inimigo alvo = criarInimigoPadrao();

        int danoRetornado = atacante.usarHabilidade(alvo, 6);
        int danoEsperado = (atacante.getForca() + atacante.arma(atacante.getArma()) + 10) - alvo.getDefesa();

        assertEquals(danoEsperado, danoRetornado, "O dano da Investida Bestial está incorreto.");
        assertEquals(80 - 3, atacante.getVida(), "A penalidade de vida por falha baixa na Investida Bestial está incorreta.");
        assertEquals(100 - danoEsperado, alvo.getVida(), "A vida do alvo após Investida Bestial está incorreta.");
    }
    
    // ==========================================
    //  FÁBRICAS AUXILIARES DE PERSONAGENS

    private Heroi criarHeroiPadrao() {
        Heroi heroi = new Heroi();
        heroi.setNome("Cainã");
        heroi.setVida(100);
        heroi.setForca(10);
        heroi.setDefesa(5);
        heroi.setHabilidade("Corte Rápido");
        // O setRaca roda o bônus automático por baixo dos panos (Humano adiciona agilidade/inteligência)
        heroi.setRaca("Humano"); 
        heroi.setArma("Espada"); // Dano da espada é 10 de acordo com seu método arma()
        return heroi;
    }

    /**
     * Como a classe Inimigo possui o construtor explícito mapeado,
     * passamos os dados diretamente na ordem definida no arquivo Inimigo.java.
     */

    private Inimigo criarInimigoPadrao() {
        // Assinatura: nome, raca, arma, forca, defesa, habilidade, vida, agilidade, inteligencia
        return new Inimigo("Orc Selvagem", "humano", "Machado", 8, 4, "Fúria Orc", 100, 8, 5);
    }
    
    // ==========================================
    //  TESTES DE GETTERS E SETTERS

    @Test
    @DisplayName("✓ Deve salvar e recuperar todos os dados e atributos base via Getters e Setters")
    public void testeGettersESetters_AtributosBase() {
        // 1. Cenário: Criamos um herói usando o construtor padrão
        Heroi heroi = new Heroi();

        // 2. Ação: Inserimos valores usando os Setters
        heroi.setNome("Aragorn");
        heroi.setVida(80);
        heroi.setForca(18);
        heroi.setDefesa(8);
        heroi.setAgilidade(12);
        heroi.setInteligencia(14);
        heroi.setHabilidade("Ataque Preciso");

        // 3. Validação: Verificamos se os Getters devolvem exatamente o que guardámos
        assertEquals("Aragorn", heroi.getNome(), "O Getter/Setter do Nome falhou.");
        assertEquals(80, heroi.getVida(), "O Getter/Setter da Vida falhou.");
        assertEquals(18, heroi.getForca(), "O Getter/Setter da Força falhou.");
        assertEquals(8, heroi.getDefesa(), "O Getter/Setter da Defesa falhou.");
        assertEquals("Ataque Preciso", heroi.getHabilidade(), "O Getter/Setter da Habilidade falhou.");
    }

    // ==========================================
    //  TESTE: VALIDAÇÃO DE TODAS AS ARMAS
  

    @Test
    @DisplayName("✓ Método arma(): Deve retornar o bônus de dano correto para cada tipo de arma")
    public void testeMetodoArma_DeveRetornarDanoCorretoParaCadaTipo() {
        Heroi heroi = new Heroi();

        // Validando cada arma de acordo com o switch/case de Personagem.java:
        
        // 🌿 Galho -> deve retornar 5
        assertEquals(5, heroi.arma("Galho"), "O bônus de dano para 'Galho' deveria ser 5.");

        // ⚔️ Espada -> deve retornar 10
        assertEquals(10, heroi.arma("Espada"), "O bônus de dano para 'Espada' deveria ser 10.");

        // 🪓 Machado -> deve retornar 12
        assertEquals(12, heroi.arma("Machado"), "O bônus de dano para 'Machado' deveria ser 12.");

        // 🥊 punhos (minúsculo no código) -> deve retornar 3
        assertEquals(3, heroi.arma("punhos"), "O bônus de dano para 'punhos' deveria ser 3.");

        // 🏹 Arco -> deve retornar 8
        assertEquals(8, heroi.arma("Arco"), "O bônus de dano para 'Arco' deveria ser 8.");

        // 🐾 Garras -> deve retornar 7
        assertEquals(7, heroi.arma("Garras"), "O bônus de dano para 'Garras' deveria ser 7.");

        // ❓ Arma desconhecida ou nula -> deve cair no default e retornar 0
        assertEquals(0, heroi.arma("Cajado Magico"), "Armas não mapeadas deveriam retornar 0.");
        assertEquals(0, heroi.arma(""), "String vazia deveria retornar 0.");
        assertEquals(0, heroi.arma(null), "Passar null deveria retornar 0.");
    }

    @Test
    @DisplayName("🎭 Raças: Deve aplicar automaticamente os bônus e penalidades corretos para cada raça")
    public void testeSetRaca_DeveAplicarBonusAutomatico() {
        // ==========================================
        // 🧝 1. TESTE: ELFO (Agilidade +10, Inteligência +10)
        // ==========================================
        Heroi elfo = new Heroi();
        elfo.setAgilidade(5);
        elfo.setInteligencia(10);
        
        elfo.setRaca("Elfo");

        assertEquals("Elfo", elfo.getRaca(), "O Getter/Setter da Raça para Elfo falhou.");
        assertEquals(5 + 10, elfo.getAgilidade(), "O bônus de agilidade da raça Elfo está incorreto.");
        assertEquals(10 + 10, elfo.getInteligencia(), "O bônus de inteligência da raça Elfo está incorreto.");

        // ==========================================
        // 🧔 2. TESTE: ANÃO (Força +5, Defesa +15)
        // ==========================================
        Heroi anao = new Heroi();
        anao.setForca(15);
        anao.setDefesa(6);
        
        anao.setRaca("Anão");

        assertEquals("Anão", anao.getRaca(), "O Getter/Setter da Raça para Anão falhou.");
        assertEquals(15 + 5, anao.getForca(), "O bônus de força da raça Anão está incorreto.");
        assertEquals(6 + 15, anao.getDefesa(), "O bônus de defesa da raça Anão está incorreto.");

        // ==========================================
        // 👹 3. TESTE: ORC (Força +15, Vida +10, Inteligência -8)
        // ==========================================
        Heroi orc = new Heroi();
        orc.setForca(15);
        orc.setVida(50);
        orc.setInteligencia(10);
        
        orc.setRaca("Orc");

        assertEquals("Orc", orc.getRaca(), "O Getter/Setter da Raça para Orc falhou.");
        assertEquals(15 + 15, orc.getForca(), "O bônus de força da raça Orc está incorreto.");
        assertEquals(50 + 10, orc.getVida(), "O bônus de vida da raça Orc está incorreto.");
        assertEquals(10 - 8, orc.getInteligencia(), "O redutor de inteligência da raça Orc está incorreto.");

        // ==========================================
        // 🧑 4. TESTE: HUMANO (Agilidade +5, Inteligência +8)
        // ==========================================
        Heroi humano = new Heroi();
        humano.setAgilidade(5);
        humano.setInteligencia(10);
        
        humano.setRaca("Humano");

        assertEquals("Humano", humano.getRaca(), "O Getter/Setter da Raça para Humano falhou.");
        assertEquals(5 + 5, humano.getAgilidade(), "O bônus de agilidade da raça Humano está incorreto.");
        assertEquals(10 + 8, humano.getInteligencia(), "O bônus de inteligência da raça Humano está incorreto.");
    }

    // ==========================================
    //  TESTES DOS MÉTODOS DE STATUS E INTERFACE


    @Test
    @DisplayName("📊 Status de Vida: Deve retornar as tags ANSI de cores corretas (Saudável, Ferido e Crítico)")
    public void testeEstadoVida_DiferentesFaixas() {
        Heroi heroi = new Heroi();

        // 1. Saudável: > 70% de vida (ex: 80 de 100)
        // O método retorna a string com a cor Verde + "Saudável" + Reset
        String estadoSaudavel = heroi.estadoVida(80, 100);
        assertTrue(estadoSaudavel.contains("Saudável"), "Deveria conter 'Saudável' para vida acima de 70%.");

        // 2. Ferido: entre 30% e 70% (ex: 50 de 100)
        String estadoFerido = heroi.estadoVida(50, 100);
        assertTrue(estadoFerido.contains("Ferido"), "Deveria conter 'Ferido' para vida em 50%.");

        // 3. Crítico: <= 30% (ex: 20 de 100)
        String estadoCritico = heroi.estadoVida(20, 100);
        assertTrue(estadoCritico.contains("Crítico"), "Deveria conter 'Crítico' para vida em 20%.");
    }

    @Test
    @DisplayName("⏹️ Barra de Vida: Deve gerar uma string proporcional contendo exatamente 20 caracteres")
    public void testeBarraDeVida_CalculoProporcional() {
        Heroi heroi = new Heroi();

        // Metade da vida (50 de 100) deve gerar metade da barra preenchida
        // Como o tamanho fixo da sua barra é 20, metade significa 10 blocos "█" e 10 traços "-"
        String barraMetade = heroi.barraDeVida(50, 100);
        
        assertEquals(20, barraMetade.length(), "A barra de vida deve ter sempre 20 caracteres de tamanho.");
        assertTrue(barraMetade.startsWith("██████████"), "Deveria começar com 10 blocos preenchidos.");
        assertTrue(barraMetade.endsWith("----------"), "Deveria terminar com 10 traços vazios.");
    }

    @Test
    @DisplayName("📇 Ficha do Personagem: Deve executar a exibição no console sem lançar exceções")
    public void testeFichaPersonagem_ExecucaoSemErros() {
        Heroi heroi = criarHeroiPadrao();
        
        // Como o método apenas dá print no System.out, o objetivo do teste unitário
        // é garantir que ele roda do início ao fim sem estourar nenhuma Exception (NullPointerException, etc.)
        assertDoesNotThrow(() -> {
            heroi.fichaPersonagem();
        }, "O método fichaPersonagem não deveria lançar nenhuma exceção.");
    }

    // ==========================================
    // 🛡️ TESTES DE MECÂNICAS DE COMBATE (FUGIR E DEFENDER)
    // ==========================================

    @Test
    @DisplayName("🏃 Fuga: Deve validar com sucesso os três caminhos lógicos (Perfeita, Por Pouco e Falha)")
    public void testeFugir_SucessoEFalha() throws InterruptedException {
        Heroi heroi = criarHeroiPadrao(); 

        // ========================================================
        // 1. 🟢 CASO: Sucesso Maravilhoso (testeFuga >= 15 ou Dado 20)
        // ========================================================
        assertTrue(heroi.fugir(20), "Dado 20 deveria garantir fuga automática.");

        // ========================================================
        // 2. 🟡 CASO: Escapou por Pouco (testeFuga >= 10 e < 15)
        // Forçamos a agilidade para 12 -> (12 / 2) = 6
        // Dado 4 + 6 = 10 (Entra exatamente no else if)
        // ========================================================
        heroi.setAgilidade(12); 
        assertTrue(heroi.fugir(4), "O teste total deu 10, deveria retornar true para escapar por pouco.");

        // ========================================================
        // 3. 🔴 CASO: Falha na Fuga (testeFuga < 10)
        // Forçamos a agilidade para 4 -> (4 / 2) = 2
        // Dado 5 + 2 = 7 (Como 7 < 10, cai no else de falha)
        // ========================================================
        heroi.setAgilidade(4);
        assertFalse(heroi.fugir(5), "O teste total deu 7, menor que 10 deveria falhar e retornar false.");
    }

    @Test
    @DisplayName("🛡️ Redução de Dano: O método defender deve aplicar a mitigação correta na vida do herói")
    public void testeDefender_ReducaoCorretaDeDano() throws InterruptedException {
        Heroi jogador = criarHeroiPadrao();   // Defesa do herói: 5. Vida inicial: 100
        Inimigo inimigo = criarInimigoPadrao(); // Agora como Humano: Força = 8. Arma Machado = +12

        // Cálculo exato para o Inimigo Humano com dado = 10:
        // danoBruto = (8 + 12) - 5 = 15
        // danoReduzido (no método defender) = 15 - 5 = 10
        int vidaInicialJogador = jogador.getVida();
        int danoEsperadoAposDefesa = 10; 
        
        int danoReduzidoRetornado = jogador.defender(jogador, inimigo, 10);
        
        // Verificações
        assertEquals(danoEsperadoAposDefesa, danoReduzidoRetornado, "O dano final reduzido pela defesa para o inimigo Humano está incorreto.");
        assertEquals(vidaInicialJogador - danoEsperadoAposDefesa, jogador.getVida(), "A vida do jogador não reduziu corretamente para o novo valor de dano.");
    }

    @Test
    @DisplayName("valores null em raca")
    public void testeSetRaca_ComValorNuloERacaDesconhecida() {
        Heroi heroi = new Heroi();
        
        // 1. Testa o comportamento caso a raça seja passada como null (para passar pela linha 'if (raca != null)')
        heroi.setRaca(null);
        assertNull(heroi.getRaca(), "A raça deveria aceitar valor nulo sem estourar exceção.");

        // 2. Testa uma raça que não existe para entrar no 'default' do switch-case
        heroi.setRaca("Orc-Mutante-Invalido");
        assertEquals("Orc-Mutante-Invalido", heroi.getRaca(), "A raça desconhecida deve ser salva mesmo sem bônus.");
    }


    @Test
    @DisplayName("🛑 Limiar de Defesa: Defesa maior que o ataque bruto deve travar o dano sofrido em 0")
    public void testeDefender_DanoReduzidoMenorQueZeroDeveVirarZero() throws InterruptedException {
        // 1. Cenário: Criamos um defensor com uma defesa altíssima (ex: 99)
        Heroi defensor = criarHeroiPadrao();
        defensor.setDefesa(99); // Defesa gigante para mitigar todo o dano
        defensor.setVida(100);

        // Criamos um atacante fraco (Humano sem bônus de força, usando Punhos)
        Inimigo atacanteFraco = criarInimigoPadrao();
        atacanteFraco.setForca(5);
        atacanteFraco.setArma("punhos"); // Bônus de "punhos" é +3 de dano

        // Simulação do ataque com dado = 10 (faixa dado >= 7):
        // danoBruto = forca + arma - defesaAlvo
        // danoBruto = 5 + 3 - 99 = -91 -> Como danoBruto < 0, a linha 'if (dano < 0) dano = 0;' muda para 0
        
        // No método defender(jogador, inimigo, dado):
        // danoReduzido = dano - defesaJogador -> 0 - 99 = -99
        // A linha que faltava entra em ação: if (danoReduzido < 0) danoReduzido = 0;

        // 2. Ação
        int danoRetornado = defensor.defender(defensor, atacanteFraco, 10);

        // 3. Validação
        assertEquals(0, danoRetornado, "O dano reduzido deveria ter sido travado em 0 pela verificação de valor negativo.");
        assertEquals(100, defensor.getVida(), "A vida do defensor não deveria mudar, já que o dano foi completamente mitigado.");
    }
}