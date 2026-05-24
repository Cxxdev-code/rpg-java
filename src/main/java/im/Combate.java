package im;
import java.util.Scanner;

import efects.Efeitos;
import models.*;

public class Combate {
    private Heroi jogador;
    private Inimigo inimigo;
    private Rpg rolagem;
    private Scanner scanner;


    public Combate(Heroi jogador, Inimigo inimigo, Rpg rolagem) {
        this(jogador, inimigo, rolagem, new Scanner(System.in));
    }

    public Combate(Heroi jogador, Inimigo inimigo, Rpg rolagem, Scanner scanner) {
        this.jogador = jogador;
        this.inimigo = inimigo;
        this.rolagem = rolagem;
        this.scanner = scanner;
    }

    private int lerInteiro() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }


    public void fichaCombate(int vidaInicialJogador, int vidaInicialInimigo ) throws InterruptedException {
        System.out.println("======================================");
        System.out.println("            ⚔️  COMBATE ⚔️");
        System.out.println("======================================\n");



        // 👤 Jogador
        System.out.println(Efeitos.CIANO + " * " + jogador.getNome() + Efeitos.RESET);
        System.out.println("HP: [" + jogador.barraDeVida(jogador.getVida(), vidaInicialJogador) + "] "+ jogador.getVida() + "/" + vidaInicialJogador);
        System.out.println("Raca: " + jogador.getRaca());
        System.out.println("Arma: " + jogador.getArma());
        System.out.println("ATK: " + jogador.getForca() + " | DEF: " + jogador.getDefesa());
        System.out.println("Estado: " + jogador.estadoVida(jogador.getVida(), vidaInicialJogador));

        System.out.println("--------------------------------------");

        // 👹 Inimigo
        System.out.println(Efeitos.VERMELHO + " * " + inimigo.getNome() + Efeitos.RESET);
        System.out.println("HP: [" + inimigo.barraDeVida(inimigo.getVida(), vidaInicialInimigo) + "] "
                + inimigo.getVida() + "/" + vidaInicialInimigo);
        System.out.println("Raca: " + inimigo.getRaca());
        System.out.println("Arma: " + inimigo.getArma());
        System.out.println("ATK: " + inimigo.getForca() + " | DEF: " + inimigo.getDefesa());
        System.out.println("Estado: " + inimigo.estadoVida(inimigo.getVida(), vidaInicialInimigo));

        System.out.println("======================================\n");
    }


    public void combateIniciado() throws InterruptedException {
        Efeitos.printSlow("O combate começa!\n", 50);
        Thread.sleep(500);
        int vidaInicialInimigo = this.inimigo.getVida();
        int vidaInicialJogador = this.jogador.getVida();



        while (this.jogador.getVida() > 0 && this.inimigo.getVida() > 0) {
            Efeitos.limparTela();
            fichaCombate(vidaInicialJogador, vidaInicialInimigo);

            Efeitos.printSlow("\n--- Nova Rodada ---\n", 50);
            Thread.sleep(500);

            Efeitos.printSlow(Efeitos.AMARELO + "[1] Atacar com " + this.jogador.getArma() + " --> Força\n" + Efeitos.RESET, 15);
            Efeitos.printSlow(Efeitos.AMARELO + "[2] Defender-se com " + this.jogador.getArma() + " --> Defesa\n" + Efeitos.RESET, 15);
            Efeitos.printSlow(Efeitos.AMARELO + "[3] Fugir --> Agilidade\n" + Efeitos.RESET, 15);

            Efeitos.printSlow("\nO que você faz?\n" + Efeitos.AMARELO + "> " + Efeitos.RESET, 40);
            int escolha = lerInteiro();

            Efeitos.limparTela();

            boolean turnoDefesa = false;

            switch (escolha) {
                case 1:
                    //🎲 NOVO: Inimigo rola o dado para tentar defender antes de receber o golpe
                    int dadoDefesaInimigo = this.rolagem.dadoInterno();
                    
                    int dano;
                    // Se o dado for 16 ou maior, o inimigo ativa a defesa
                    if (dadoDefesaInimigo >= 14) {
                        this.rolagem.dado();
                        Efeitos.printSlow(Efeitos.VERMELHO + "O " + this.inimigo.getNome() + " se preparou a tempo e entrou em guarda!\n" + Efeitos.RESET, 50);
                        Thread.sleep(600);
                        
                        // Chama o método defender do próprio inimigo usando a rolagem dele
                        dano = this.inimigo.defender(this.inimigo, this.jogador, dadoDefesaInimigo);
                        this.inimigo.som("defender"); 
                    } else {
                        // Se tirou menos de 16, toma o ataque normal (com a rolagem de ataque do jogador)
                        dano = this.jogador.atacar(this.inimigo, this.rolagem.dado() , "A");
                        this.jogador.som("atacar");
                    }

                    Efeitos.printSlow("Causando " + dano + " de dano em " + this.inimigo.getNome() + "!\n", 50);
                    Thread.sleep(800);

                    if (this.inimigo.getVida() <= 0) {
                        Efeitos.printSlow("O " + this.inimigo.getNome() + " foi derrotado!\n", 50);
                        Thread.sleep(800);
                        return;
                    }

                    // 💀 Estado do inimigo (AGORA CORRETO)
                    if (this.inimigo.getVida() <= vidaInicialInimigo / 2 &&
                        this.inimigo.getVida() > vidaInicialInimigo / 4) {

                        Efeitos.printSlow("O " + this.inimigo.getNome() + " sente as feridas!\n", 50);
                        Thread.sleep(800);
                    }

                    if (this.inimigo.getVida() <= vidaInicialInimigo / 4) {
                        Efeitos.printSlow("O " + this.inimigo.getNome() + " está gravemente ferido!\n", 50);
                        Thread.sleep(800);
                    }
                    break;

                case 2:
                    int danoReduzido = this.jogador.defender(this.jogador, this.inimigo, this.rolagem.dado());
                    jogador.som("defender");
                    Efeitos.printSlow(this.jogador.getNome() + " defende o ataque!\n", 50);
                    Thread.sleep(500);
                    Efeitos.printSlow("Dano recebido: " + danoReduzido + "\n", 50);
                    Thread.sleep(800);
                    turnoDefesa = true;
                    break;
                    

                case 3:
                    // Jogador tenta fugir
                    boolean fugiu = this.jogador.fugir(this.rolagem.dado());
                    
                    if (fugiu) {
                        Thread.sleep(800);
                        return; // Retorna false para indicar que o combate terminou sem vitória (fuga)
                    } else {
                        // Se falhar na fuga, o inimigo ganha um turno livre ou o combate segue
                        Thread.sleep(800);
                        break; // Sai do switch e deixa o inimigo atacar
                    }
            
                default:
                    break;
            }


            if(turnoDefesa == true) {
                Efeitos.printSlow("\nPressione Enter para continuar...\n"+Efeitos.AMARELO + "> " + Efeitos.RESET, 50);
                scanner.nextLine();
                Efeitos.limparTela();
                continue;

                
            }

            
            // 👹 Inimigo ataca

            

            if (this.inimigo.getVida() > 0) {
                int dano = this.inimigo.atacar(this.jogador, this.rolagem.dado(), "A");
                inimigo.som("atacar");
                Efeitos.printSlow("Causando " + dano + " de dano em " + this.jogador.getNome() + "!\n", 50);
                Thread.sleep(800);
            }

            if (this.jogador.getVida() <= 0) {
                Efeitos.printSlow(this.jogador.getNome() + " foi derrotado!\n", 50);
                jogador.som("morrer");
                Thread.sleep(800);
                return;
            }

            // 🧠 Estado do jogador
            if (this.jogador.getVida() <= vidaInicialJogador / 2 &&
                this.jogador.getVida() > vidaInicialJogador / 4) {

                Efeitos.printSlow(this.jogador.getNome() + " sente as feridas!\n", 50);
                Thread.sleep(800);
            }

            if (this.jogador.getVida() <= vidaInicialJogador / 4) {
                Efeitos.printSlow(this.jogador.getNome() + " está gravemente ferido!\n", 50);
                Thread.sleep(800);
            }

            Efeitos.printSlow("\nPressione qualquer numero para continuar...\n"+Efeitos.AMARELO + "> " + Efeitos.RESET, 50);
            int continuar = lerInteiro();
            if (continuar > 0) {
                Efeitos.limparTela();
            }

        }
    }

}
