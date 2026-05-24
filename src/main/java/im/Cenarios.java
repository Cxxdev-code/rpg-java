package im;
import java.util.Scanner;

import efects.Efeitos;
import models.Heroi;
import models.Inimigo;


public class Cenarios {

    private Heroi jogador;
    private Rpg rolagem;
    private Scanner scanner;
    

    public Cenarios(Heroi jogador , Rpg rolagem) throws InterruptedException {
        this(jogador, rolagem, new Scanner(System.in));
    }

    public Cenarios(Heroi jogador , Rpg rolagem, Scanner scanner) throws InterruptedException {
        this.jogador = jogador;
        this.rolagem = rolagem;
        this.scanner = scanner;
    }

    public void historia() throws InterruptedException {
        cenario1();
    }

    public void cenario1(Heroi jogador , Rpg rolagem) throws InterruptedException {
        this.jogador = jogador;
        this.rolagem = rolagem;
        cenario1();
    }

    public void cenario1() throws InterruptedException {
        Inimigo lobo = new Inimigo("Lobo Selvagem", "Bestial", "Garras", 15, 6, "Mordida", 25, 5, 3);
        lobo.setSom("GRRR..", "Ughh...", "URGGggr...");
        Combate combate = new Combate(jogador, lobo, rolagem, scanner);
        boolean precisaLutar = false;

         // Simula um ataque do jogador ao inimigo
        try {
            
            Thread.sleep(500);
            Efeitos.limparTela();
            Efeitos.printSlow(Efeitos.CINZA + "...\n\n" + Efeitos.RESET, 80);
            Thread.sleep(500);

            Efeitos.printSlow("Algo está... errado.\n", 50);
            Thread.sleep(500);

            Efeitos.printSlow("O ar entra pesado em seus pulmões.\n", 50);
            Efeitos.printSlow("Frio.\n", 80);
            Efeitos.printSlow("Denso.\n", 80);
            Thread.sleep(500);

            Efeitos.printSlow("\nUm cheiro forte invade seus sentidos.\n", 40);
            Efeitos.printSlow("Terra úmida...\n", 40);
            Efeitos.printSlow("Algo apodrecendo...\n", 40);
            Thread.sleep(500);

            Efeitos.printSlow("\nVocê abre os olhos.\n\n", 40);
            Thread.sleep(500);

            Efeitos.printSlow(Efeitos.CINZA +"*shhhrrr...*\n" + Efeitos.RESET, 70);
            Efeitos.printSlow("\nUma floresta.\n", 50);
            Efeitos.printSlow("Densa.\n", 60);
            Efeitos.printSlow("Silenciosa demais.\n", 60);
            Thread.sleep(500);

            Efeitos.printSlow(Efeitos.CINZA + "\n...isso não é normal.\n" + Efeitos.RESET, 60);
            Thread.sleep(500);

            Efeitos.limparTela();

            Efeitos.printSlow("Um som.\n", 60);
            Thread.sleep(500);

            Efeitos.printSlow("À sua esquerda.\n", 60);
            Efeitos.printSlow(Efeitos.CINZA + "*crrk...*\n" + Efeitos.RESET, 80);
            Thread.sleep(500);

            Efeitos.printSlow("Algo se arrasta entre as folhas.\n", 50);
            Thread.sleep(500);

            Efeitos.printSlow("Lento...\n", 60);
            Thread.sleep(500);

            Efeitos.printSlow("Pesado...\n", 60);
            Thread.sleep(500);

            Efeitos.printSlow(Efeitos.CINZA +"*slrk... slrk...*\n"+ Efeitos.RESET, 90);

            Efeitos.printSlow("\nVocê não consegue ver claramente.\n", 50);
            Efeitos.printSlow("Mas sente.\n", 60);
            Thread.sleep(500);

            Efeitos.printSlow("Está vivo.\n", 60);
            Thread.sleep(500);

            Efeitos.printSlow("E sabe que você também está.\n", 50);
            Thread.sleep(500);

            Efeitos.printSlow("Você precisa agir.\n\n", 60);
            Thread.sleep(500);

            Efeitos.printSlow("Ver Meus Atributos: [s/n]", 30);
            String resposta = scanner.nextLine();
            if (resposta.equalsIgnoreCase("s")) {
                jogador.fichaPersonagem();
            }

            Efeitos.printSlow(Efeitos.AMARELO + "[1] Se esconder entre as árvores --> Inteligência\n", 30);
            Efeitos.printSlow("[2] Fugir na direção oposta --> Agilidade\n", 30);
            Efeitos.printSlow("[3] Pegar um galho e lutar --> Combate Direto\n" + Efeitos.RESET, 30);

            Efeitos.printSlow("\nO que você faz?\n" + Efeitos.AMARELO + "> " + Efeitos.RESET, 40);
            String decisao = scanner.nextLine();
            Efeitos.limparTela();
            switch (decisao) {
                case "1": // TENTAR SE ESCONDER
                    Efeitos.printSlow("\nVocê mergulha na folhagem densa, tentando silenciar sua própria batida cardíaca...\n", 50);
                    int dado_Valor = rolagem.dado();
                    if (dado_Valor + jogador.getInteligencia() >= 20) {
                        Efeitos.printSlow(Efeitos.VERDE + "O lobo passa arrastando as garras perto de você, mas o vento sopra a seu favor. Ele se afasta.\n" + Efeitos.RESET, 50);
                    } else {
                        Efeitos.printSlow(Efeitos.VERMELHO + "Um estalo! O lobo para, fareja o ar e pula exatamente onde você está!\n" + Efeitos.RESET, 40);
                        precisaLutar = true;
                    }
                    break;

                case "2": // TENTAR CORRER
                    Efeitos.printSlow("\nVocê dispara como uma flecha pela mata escura!\n", 50);
                    if (rolagem.dado() + jogador.getAgilidade() >= 27) {
                        Efeitos.printSlow(Efeitos.VERDE + "Seus pés mal tocam o chão. Você deixa o rosnado da fera para trás e encontra segurança.\n" + Efeitos.RESET, 50);
                    } else {
                        Efeitos.printSlow(Efeitos.VERMELHO + "Você tropeça em uma raiz saliente! O lobo está sobre você antes que possa se levantar!\n" + Efeitos.RESET, 40);
                        precisaLutar = true;
                    }
                    break;

                case "3": // LUTAR (Integração do que estava no testarCenario1)
                    Efeitos.printSlow("\nVocê agarra um galho grosso e se prepara. O medo dá lugar à determinação.\n", 60);
                    Efeitos.printSlow(Efeitos.AMARELO + this.jogador.getNome() + " Pegou um galho!\n" + Efeitos.RESET, 0);Efeitos.printSlow("O galho é áspero... úmido...\n", 60);
                    this.jogador.setArma("Galho");
                    Thread.sleep(600);

                    Efeitos.printSlow("\nO som para.\n", 60);
                    Thread.sleep(900);

                    Efeitos.printSlow(Efeitos.CINZA + "*...\n" + Efeitos.RESET, 90);
                    Thread.sleep(700);

                    Efeitos.printSlow(Efeitos.VERMELHO + "*CRACK!*\n" + Efeitos.RESET, 40);
                    Thread.sleep(500);

                    Efeitos.printSlow("\nAlgo salta da escuridão.\n", 60);
                    Thread.sleep(500);

                    Efeitos.printSlow("Seu corpo é alongado... magro...\n", 60);
                    Thread.sleep(500);

                    Efeitos.printSlow("A pele que esta enrrugada... parece grudada aos ossos.\n", 60);
                    Thread.sleep(500);

                    Efeitos.printSlow("Partes do pelo estão em falta.\n", 60);
                    Thread.sleep(600);

                    Efeitos.printSlow(Efeitos.CINZA + "*grrrrkk...*\n" + Efeitos.RESET, 80);
                    Thread.sleep(700);

                    Efeitos.printSlow("\nSaliva escorre lentamente da mandíbula aberta.\n", 60);
                    Thread.sleep(500);

                    Efeitos.printSlow("Dentes irregulares... longos e afiados.\n", 60);
                    Thread.sleep(700);

                    Efeitos.printSlow("Um lobo.\n", 70);
                    Thread.sleep(500);

                    Efeitos.printSlow("ELE AVANÇA.\n\n", 50);
                    precisaLutar = true;
                    break;

                default:
                    Efeitos.printSlow("\nA hesitação é fatal. O lobo ataca enquanto você tenta decidir!\n", 50);
                    precisaLutar = true;
                    break;
            }

            // --- PARTE 2: O COMBATE (Se necessário) ---
            if (precisaLutar) {
                combate.combateIniciado(); 
            }
            if (jogador.getVida() > 0 && lobo.getVida() <= 0) {

                Efeitos.printSlow(Efeitos.VERDE + "O Lobo Selvagem solta um último ganido e desaba.\n" + Efeitos.RESET, 50);
                Thread.sleep(800);
                        
                Efeitos.printSlow("A adrenalina começa a baixar. Você observa a criatura imóvel.\n", 50);
                Efeitos.printSlow("O sangue dela parece estranhamente escuro sob a luz fraca da floresta.\n", 60);
                Thread.sleep(1000);

                Efeitos.printSlow(Efeitos.CIANO + "\nVocê vasculha os arredores e encontra uma trilha batida.\n", 50);
                Efeitos.printSlow("Com a arma em punho e o coração ainda acelerado, você segue adiante.\n" + Efeitos.RESET, 50); 
                
                
                    // Aqui você chamaria o próximo cenário: cenario2();
                } 

                    // 2. CASO: FUGA (Ambos estão vivos)
            else if (jogador.getVida() > 0 && lobo.getVida() > 0) {

                Efeitos.printSlow(Efeitos.AMARELO + "Seus pulmões ardem enquanto você corre desesperadamente.\n" + Efeitos.RESET, 40);
                Thread.sleep(800);
                        
                Efeitos.printSlow("Você ouve o rosnado do lobo ficando para trás, mas não ousa parar.\n", 50);
                Efeitos.printSlow("Após o que parecem horas, você encontra uma fenda entre rochas para se esconder.\n", 60);
                Thread.sleep(1000);

                Efeitos.printSlow(Efeitos.CINZA + "\nVocê está exausto e perdido, mas vivo. Por enquanto.\n" + Efeitos.RESET, 50);
                } 

                    // 3. CASO: DERROTA (Jogador morreu)
            else {

                Efeitos.printSlow(Efeitos.VERMELHO + "Sua visão fica turva... O frio da floresta agora parece vir de dentro.\n" + Efeitos.RESET, 60);
                    Thread.sleep(1000);
                        
                Efeitos.printSlow("O lobo se aproxima para o golpe final...\n", 70);
                Efeitos.printSlow(Efeitos.CINZA + "*...um estalo de galho... uma flecha zunindo...*\n" + Efeitos.RESET, 80);
                Thread.sleep(1500);

                Efeitos.printSlow("\nVocê apaga. Quando abre os olhos, está diante de uma pequena fogueira.\n", 50);
                Efeitos.printSlow(Efeitos.CIANO + "Um estranho encapuzado te observa: \"Cuidado onde dorme, viajante.\"\n" + Efeitos.RESET, 60);
                        
                        // Penalidade por derrota: Recupera um pouco de vida para continuar
                jogador.setVida(10);
                }

            Efeitos.printSlow(Efeitos.AMARELO + "\n--- Fim do Capítulo 1 ---\n" + Efeitos.RESET, 100);
            Efeitos.loadingBar(100, 24);
            if (jogador.getVida() > 0) {
                Efeitos.limparTela();
                cenario2();
            }
            

        }catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void testarCenario1() throws InterruptedException{
        Inimigo lobo = new Inimigo("Lobo Selvagem", "Bestial", "Garras", 15, 6, "Mordida", 25, 5, 3);
        lobo.setSom("GRRR..", "Ughh...", "URGGggr...");
        Combate combate = new Combate(this.jogador, lobo, this.rolagem, scanner);


                    
                    combate.combateIniciado();

                    // 1. CASO: VITÓRIA (Inimigo morreu, Jogador vivo)
                    if (jogador.getVida() > 0 && lobo.getVida() <= 0) {
                        Thread.sleep(500);
                        Efeitos.limparTela();

                        Efeitos.printSlow(Efeitos.VERDE + "O Lobo Selvagem solta um último ganido e desaba.\n" + Efeitos.RESET, 50);
                        Thread.sleep(800);
                        
                        Efeitos.printSlow("A adrenalina começa a baixar. Você observa a criatura imóvel.\n", 50);
                        Efeitos.printSlow("O sangue dela parece estranhamente escuro sob a luz fraca da floresta.\n", 50);
                        Thread.sleep(1000);

                        Efeitos.printSlow(Efeitos.CIANO + "\nVocê vasculha os arredores e encontra uma trilha batida.\n", 50);
                        Efeitos.printSlow("Com a arma em punho e o coração ainda acelerado, você segue adiante.\n" + Efeitos.RESET, 50);
                        System.out.println("\n");
                        jogador.receberPontos(1);
                        Thread.sleep(1000);

                        jogador.abrirMenuUpStatus(scanner);
                        Thread.sleep(1000);
                        
                        // Aqui você chamaria o próximo cenário: cenario2();
                    } 

                    // 2. CASO: FUGA (Ambos estão vivos)
                    else if (jogador.getVida() > 0 && lobo.getVida() > 0) {
                        Efeitos.printSlow(Efeitos.AMARELO + "Seus pulmões ardem enquanto você corre desesperadamente.\n" + Efeitos.RESET, 40);
                        Thread.sleep(800);
                        
                        Efeitos.printSlow("Você ouve o rosnado do lobo ficando para trás, mas não ousa parar.\n", 50);
                        Efeitos.printSlow("Após o que parecem horas, você encontra uma fenda entre rochas para se esconder.\n", 60);
                        Thread.sleep(1000);

                        Efeitos.printSlow(Efeitos.CINZA + "\nVocê está exausto e perdido, mas vivo. Por enquanto.\n" + Efeitos.RESET, 50);
                    } 

                    // 3. CASO: DERROTA (Jogador morreu)
                    else {
                        Efeitos.printSlow(Efeitos.VERMELHO + "Sua visão fica turva... O frio da floresta agora parece vir de dentro.\n" + Efeitos.RESET, 60);
                        Thread.sleep(1000);
                        
                        Efeitos.printSlow("O lobo se aproxima para o golpe final...\n", 70);
                        Efeitos.printSlow(Efeitos.CINZA + "*...um estalo de galho... uma flecha zunindo...*\n" + Efeitos.RESET, 80);
                        Thread.sleep(1500);

                        Efeitos.printSlow("\nVocê apaga. Quando abre os olhos, está diante de uma pequena fogueira.\n", 50);
                        Efeitos.printSlow(Efeitos.CIANO + "Um estranho encapuzado te observa: \"Cuidado onde dorme, viajante.\"\n" + Efeitos.RESET, 60);
                        
                        // Penalidade por derrota: Recupera um pouco de vida para continuar
                        jogador.setVida(10);
                    }

                    Efeitos.printSlow(Efeitos.AMARELO + "\n--- Fim do Capítulo 1 ---\n" + Efeitos.RESET, 100);
                    Efeitos.loadingBar(100, 24);
                }


    public void cenario2() throws InterruptedException {
        // Criando um novo inimigo temático para a continuação da trilha
        Inimigo goblin = new Inimigo("Goblin Saqueador", "Humanoide", "Adaga", 20, 8, "Ataque Surpresa", 30, 4, 4);
        goblin.setSom("Hehehe!", "Argh!", "Kekekeke...");
        Combate combate = new Combate(jogador, goblin, rolagem, scanner);
        boolean precisaLutar = false;

        try {
            Efeitos.limparTela();
            Efeitos.printSlow(Efeitos.CIANO + "Cenário 2: A Trilha dos Sussurros\n\n" + Efeitos.RESET, 40);
            Thread.sleep(1000);

            Efeitos.printSlow("Você caminha pela trilha batida que encontrou após derrotar o lobo.\n", 40);
            Efeitos.printSlow("A escuridão da floresta parece se fechar ao seu redor, mas a lua cheia ilumina fracamente o caminho.\n", 50);
            Thread.sleep(600);

            Efeitos.printSlow("\nMais adiante, você avista os restos de uma carroça mercantil destruída.\n", 40);
            Efeitos.printSlow("Caixas quebradas e tecidos rasgados estão espalhados pelo chão.\n", 40);
            Thread.sleep(800);

            Efeitos.printSlow(Efeitos.CINZA + "*Algo brilha sob os destroços.*\n\n" + Efeitos.RESET, 40);
            Thread.sleep(500);

            // Opções de interação do cenário
            Efeitos.printSlow(Efeitos.AMARELO + "[1] Vasculhar os destroços minuciosamente --> Inteligência\n", 30);
            Efeitos.printSlow("[2] Ignorar e passar silenciosamente pelos lados --> Agilidade\n", 30);
            Efeitos.printSlow("[3] Chutar os destroços e seguir em frente de peito aberto\n" + Efeitos.RESET, 30);

            Efeitos.printSlow("\nO que você faz?\n" + Efeitos.AMARELO + "> " + Efeitos.RESET, 30);
            String decisao = scanner.nextLine();
            Efeitos.limparTela();

            switch (decisao) {
                case "1": // VASCULHAR (Chance de achar item)
                    Efeitos.printSlow("\nVocê se aproxima cautelosamente e começa a afastar as tábuas quebradas...\n", 40);
                    Thread.sleep(600);
                    
                    int testeIntel = rolagem.dado() + jogador.getInteligencia();
                    
                    if (testeIntel >= 18) {
                        Efeitos.printSlow(Efeitos.VERDE + "\nSua percepção afiada valeu a pena!\n" + Efeitos.RESET, 40);
                        Efeitos.printSlow("Sob uma manta de couro velha, você encontra uma " + Efeitos.CIANO + "Espada Curta Enferrujada" + Efeitos.RESET + ".\n", 40);
                        
                        // Sistema de recompensa / Troca de item
                        this.jogador.setArma("Espada Curta Enferrujada");
                        // Aumentando temporariamente a força do jogador por equipar uma arma melhor que o galho
                        this.jogador.setForca(this.jogador.getForca() + 3); 
                        
                        Efeitos.printSlow(Efeitos.AMARELO + "Você equipou a Espada Curta! (Sua Força aumentou em +3)\n\n" + Efeitos.RESET, 40);
                        Thread.sleep(1000);
                        
                        Efeitos.printSlow("De repente, um som estridente corta o silêncio! Um Goblin salta de cima da carroça!\n", 40);
                        precisaLutar = true;
                    } else {
                        Efeitos.printSlow(Efeitos.VERMELHO + "Você se distrai mexendo nas caixas e faz muito barulho!\n" + Efeitos.RESET, 40);
                        Efeitos.printSlow("Uma adaga passa de raspão pelo seu braço! Um Goblin Saqueador surge das sombras rindo!\n", 40);
                        precisaLutar = true;
                    }
                    break;

                case "2": // PASSAR SILENCIOSAMENTE
                    Efeitos.printSlow("\nVocê se agacha e tenta contornar a carroça pelas sombras das árvores...\n", 40);
                    Thread.sleep(600);
                    
                    if (rolagem.dado() + jogador.getAgilidade() >= 24) {
                        Efeitos.printSlow(Efeitos.VERDE + "Você se move como uma sombra. Um pequeno ser verde estava distraído roendo um osso na carroça e não te vê passar.\n" + Efeitos.RESET, 40);
                        Efeitos.printSlow("Você consegue deixar a zona de perigo e continuar seu caminho.\n", 40);
                    } else {
                        Efeitos.printSlow(Efeitos.VERMELHO + "Uma folha seca estala sob seu pé! O Goblin Saqueador se vira instantaneamente!\n" + Efeitos.RESET, 40);
                        Efeitos.printSlow("\"Kekeke! Mais carne fresca!\", grita a criatura avançando!\n", 40);
                        precisaLutar = true;
                    }
                    break;

                case "3": // AÇÃO IMPRUDENTE
                    Efeitos.printSlow("\nVocê chuta uma das caixas caídas para abrir caminho, sem se importar com o barulho.\n", 40);
                    Thread.sleep(600);
                    Efeitos.printSlow(Efeitos.VERMELHO + "O barulho ecoa e atrai o perigo imediatamente!\n" + Efeitos.RESET, 40);
                    Efeitos.printSlow("Um Goblin Saqueador surge de trás dos destroços com os dentes arreganhados e sangue nos olhos!\n", 40);
                    precisaLutar = true;
                    break;

                default:
                    Efeitos.printSlow("\nA indecisão te deixa exposto. O perigo não espera!\n", 40);
                    precisaLutar = true;
                    break;
            }

            // --- RESOLUÇÃO DO COMBATE DO CENÁRIO 2 ---
            if (precisaLutar) {
                combate.combateIniciado();
            }

            // 1. CASO: VITÓRIA
            if (jogador.getVida() > 0 && goblin.getVida() <= 0) {
                Thread.sleep(500);
                Efeitos.limparTela();

                Efeitos.printSlow(Efeitos.VERDE + "O Goblin Saqueador cai sem vida no chão da floresta.\n" + Efeitos.RESET, 50);
                Thread.sleep(800);
                
                Efeitos.printSlow("Limpando o suor da testa, você percebe que a floresta está finalmente silenciando.\n", 50);
                Efeitos.printSlow("À frente, as árvores começam a se abrir, revelando as primeiras luzes de uma pequena vila distantes.\n", 50);
                Thread.sleep(1000);

                Efeitos.printSlow(Efeitos.VERDE + "\nVocê sobreviveu à sua primeira noite na floresta sombria!\n" + Efeitos.RESET, 50);
                jogador.receberPontos(2); // Recompensa maior por este combate
                Thread.sleep(1000);

                jogador.abrirMenuUpStatus(scanner);
                Thread.sleep(1000);
            } 
            
            // 2. CASO: FUGA DO COMBATE
            else if (jogador.getVida() > 0 && goblin.getVida() > 0) {
                Efeitos.printSlow(Efeitos.AMARELO + "Você corre deixando o Goblin furioso para trás jogando pedras em sua direção.\n" + Efeitos.RESET, 40);
                Thread.sleep(800);
                Efeitos.printSlow("Depois de muito correr, você consegue ver a saída da floresta adiante.\n", 50);
            } 
            
            // 3. CASO: DERROTA
            else {
                Efeitos.printSlow(Efeitos.VERMELHO + "Tudo fica escuro novamente... As gargalhadas do goblin são a última coisa que ouve.\n" + Efeitos.RESET, 60);
                Thread.sleep(1500);
                Efeitos.printSlow("\nFelizmente, o estranho encapuzado de antes aparece a tempo e afugenta a criatura.\n", 50);
                Efeitos.printSlow(Efeitos.CIANO + "\"Você é persistente, mas precisa se equipar melhor.\"\n" + Efeitos.RESET, 60);
                
                jogador.setVida(15); // Recupera o jogador para o próximo capítulo
            }

            Efeitos.printSlow(Efeitos.AMARELO + "\n--- Fim do Capítulo 2 ---\n" + Efeitos.RESET, 100);
            Efeitos.loadingBar(100, 24);

                if (jogador.getVida() > 0) {
                    Efeitos.limparTela();
                    cenario3();
                }

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public boolean cenario3Escolha(Heroi jogador, Rpg rolagem, String escolha, int dado) throws InterruptedException {
        Inimigo batedor = new Inimigo("Batedor Sombrio", "Assassino", "Adaga", 22, 7, "Corte Rápido", 30, 14, 8);
        batedor.setSom("Sss...", "Ugh!", "Aaah...");

        switch (escolha) {
            case "1":
                jogador.usarHabilidade(batedor, dado);
                break;
            case "2":
                jogador.atacar(batedor, dado, "A");
                break;
            case "3":
                return jogador.fugir(dado);
            default:
                jogador.atacar(batedor, dado, "A");
                break;
        }

        return batedor.getVida() <= 0;
    }

    public void cenario3() throws InterruptedException {
        Efeitos.printSlow(Efeitos.CIANO + "Cenário 3: O Batedor Sombrio\n\n" + Efeitos.RESET, 40);
        Thread.sleep(600);
        Efeitos.printSlow("Um inimigo silencioso surge entre as sombras da trilha.\n", 40);
        Efeitos.printSlow("Você reconhece a presença de uma emboscada.\n", 40);
        Thread.sleep(600);
        Efeitos.printSlow(Efeitos.AMARELO + "[1] Usar sua habilidade especial\n" + Efeitos.RESET, 30);
        Efeitos.printSlow(Efeitos.AMARELO + "[2] Atacar normalmente\n" + Efeitos.RESET, 30);
        Efeitos.printSlow(Efeitos.AMARELO + "[3] Tentar fugir\n" + Efeitos.RESET, 30);
        Efeitos.printSlow("\nO que você faz?\n" + Efeitos.AMARELO + "> " + Efeitos.RESET, 30);

        String escolha = scanner.nextLine();
        int dado = rolagem.dado();
        boolean venceu = cenario3Escolha(jogador, rolagem, escolha, dado);

        if (venceu) {
            Efeitos.printSlow(Efeitos.VERDE + "Você venceu o Batedor Sombrio e segue adiante.\n" + Efeitos.RESET, 40);
            jogador.receberPontos(1);
        } else if (jogador.getVida() > 0) {
            Efeitos.printSlow(Efeitos.AMARELO + "Você escapou, mas a caçada continua.\n" + Efeitos.RESET, 40);
        } else {
            Efeitos.printSlow(Efeitos.VERMELHO + "Você foi derrotado pelo Batedor Sombrio...\n" + Efeitos.RESET, 40);
            jogador.setVida(10);
        }

        if (jogador.getVida() > 0) {
            Efeitos.limparTela();
            cenario4();
        }
    }

    public boolean cenario4Escolha(Heroi jogador, Rpg rolagem, String escolha, int dado) throws InterruptedException {
        Inimigo patrulha = new Inimigo("Patrulha Noturna", "Humanoide", "Espada Curta", 18, 10, "Golpe Forte", 40, 9, 6);
        patrulha.setSom("Heh...", "Argh!", "Aaah!");

        switch (escolha) {
            case "1":
                jogador.usarHabilidade(patrulha, dado);
                break;
            case "2":
                return rolagem.dado() + jogador.getAgilidade() >= 20;
            case "3":
                jogador.atacar(patrulha, dado, "A");
                break;
            default:
                jogador.atacar(patrulha, dado, "A");
                break;
        }

        return patrulha.getVida() <= 0;
    }

    public void cenario4() throws InterruptedException {
        Efeitos.printSlow(Efeitos.CIANO + "Cenário 4: A Patrulha Noturna\n\n" + Efeitos.RESET, 40);
        Thread.sleep(600);
        Efeitos.printSlow("Você encontra uma patrulha à meia-luz, com suas lâminas prontas.\n", 40);
        Efeitos.printSlow(Efeitos.AMARELO + "[1] Usar habilidade para eliminar o grupo rápido\n" + Efeitos.RESET, 30);
        Efeitos.printSlow(Efeitos.AMARELO + "[2] Tentar se esconder e passar despercebido\n" + Efeitos.RESET, 30);
        Efeitos.printSlow(Efeitos.AMARELO + "[3] Enfrentar de frente\n" + Efeitos.RESET, 30);
        Efeitos.printSlow("\nO que você faz?\n" + Efeitos.AMARELO + "> " + Efeitos.RESET, 30);

        String escolha = scanner.nextLine();
        int dado = rolagem.dado();
        boolean venceu = cenario4Escolha(jogador, rolagem, escolha, dado);

        if (venceu) {
            Efeitos.printSlow(Efeitos.VERDE + "A patrulha foi derrotada!\n" + Efeitos.RESET, 40);
            jogador.receberPontos(1);
        } else if (jogador.getVida() > 0) {
            Efeitos.printSlow(Efeitos.AMARELO + "Você passou pela patrulha, mas com ferimentos.\n" + Efeitos.RESET, 40);
        } else {
            Efeitos.printSlow(Efeitos.VERMELHO + "A patrulha te derrubou.\n" + Efeitos.RESET, 40);
            jogador.setVida(12);
        }

        if (jogador.getVida() > 0) {
            Efeitos.limparTela();
            cenario5();
        }
    }

    public boolean cenario5Escolha(Heroi jogador, Rpg rolagem, String escolha, int dado) throws InterruptedException {
        Inimigo guardiao = new Inimigo("Guardião da Chama", "Espírito", "Chama", 20, 11, "Fúria Orc", 40, 8, 10);
        guardiao.setSom("Kek!", "Uhhh!", "Aaaah!");

        switch (escolha) {
            case "1":
                jogador.usarHabilidade(guardiao, dado);
                break;
            case "2":
                return rolagem.dado() + jogador.getInteligencia() >= 18;
            default:
                jogador.atacar(guardiao, dado, "A");
                break;
        }

        return guardiao.getVida() <= 0;
    }

    public void cenario5() throws InterruptedException {
        Efeitos.printSlow(Efeitos.CIANO + "Cenário 5: O Guardião da Chama\n\n" + Efeitos.RESET, 40);
        Thread.sleep(600);
        Efeitos.printSlow("Você chega a um altar antigo banhado em fogo. Um guardião desperta.\n", 40);
        Efeitos.printSlow(Efeitos.AMARELO + "[1] Usar habilidade para quebrar o feitiço\n" + Efeitos.RESET, 30);
        Efeitos.printSlow(Efeitos.AMARELO + "[2] Tentar convencer com inteligência\n" + Efeitos.RESET, 30);
        Efeitos.printSlow(Efeitos.AMARELO + "[3] Lutar com ataques normais\n" + Efeitos.RESET, 30);
        Efeitos.printSlow("\nO que você faz?\n" + Efeitos.AMARELO + "> " + Efeitos.RESET, 30);

        String escolha = scanner.nextLine();
        int dado = rolagem.dado();
        boolean venceu = cenario5Escolha(jogador, rolagem, escolha, dado);

        if (venceu) {
            Efeitos.printSlow(Efeitos.VERDE + "O Guardião da Chama foi derrotado e a luz se intensifica.\n" + Efeitos.RESET, 40);
            jogador.receberPontos(2);
        } else if (jogador.getVida() > 0) {
            Efeitos.printSlow(Efeitos.AMARELO + "Você se retira, ferido, mas a trilha permanece aberta.\n" + Efeitos.RESET, 40);
        } else {
            Efeitos.printSlow(Efeitos.VERMELHO + "O último fogo consome suas forças.\n" + Efeitos.RESET, 40);
            jogador.setVida(15);
        }
    }
}

