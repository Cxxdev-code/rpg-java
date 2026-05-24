package im;
import java.util.Scanner;

import efects.Efeitos;
import models.*;

public class Rpg{
    // Instacias 
    private Heroi jogador;
    private Cenarios cenario;
    private Rpg rolagem;
    private Scanner scanner = new Scanner(System.in);

    // Método: Inicialização de personagem e cenário
    public void adm_user(String nome , String raca , int forca) throws InterruptedException {
        try {
            Heroi jogadorAdm = new Heroi();
            this.rolagem = new Rpg();
            jogadorAdm.setNome(nome);
            jogadorAdm.setRaca(raca);
            jogadorAdm.setForca(forca);
            Inimigo lobo = new Inimigo("Lobo Selvagem", "Bestial", "Garras", 15, 5, "Mordida", 25, 5, 3);
            lobo.setSom("GRRR..", "Ughh...", "URGGggr...");
            cenario = new Cenarios(jogadorAdm, this.rolagem);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Método: Introdução do jogo, coleta de dados e apresentação
    public void introduction() throws InterruptedException {
    jogador = new Heroi();
    this.rolagem = new Rpg();

    System.out.println();
    System.out.println();
    Efeitos.printSlow( "_ Ascendendo Ao Mundo _\n" , 50);
    Efeitos.loadingBar(100,22);
    Thread.sleep(800);
    Efeitos.limparTela();

    Efeitos.printSlow("...\n", 80);
    Efeitos.printSlow("A escuridão toma conta de tudo ao seu redor...\n", 35);
    Efeitos.printSlow("Você não se lembra de como chegou aqui.\n", 35);
    Efeitos.printSlow("Apenas o som distante de algo...\n", 35); 
    Thread.sleep(700);
    
    Efeitos.printSlow(Efeitos.CINZA +  "Diga-me...\n" + Efeitos.RESET, 60);
    Thread.sleep(500);
    Efeitos.printSlow(Efeitos.CINZA +  "Qual é o seu nome, viajante?\n" + Efeitos.AMARELO + "> " + Efeitos.RESET, 30);
    
    String nome = scanner.nextLine();
    this.jogador.setNome(nome);
    
    Thread.sleep(500);
    Efeitos.limparTela();

    
    Efeitos.printSlow(Efeitos.CINZA + "\n...\n" + Efeitos.RESET, 80);
    Efeitos.printSlow(Efeitos.CINZA + "Hmm...\n" + Efeitos.RESET, 100);
    Thread.sleep(500);
    // Destaque para o nome escolhido
    Efeitos.printSlow(Efeitos.CINZA + "Então você se chama " + Efeitos.NOME_BRANCO + nome + Efeitos.RESET + ".", 35);
    Efeitos.printSlow(Efeitos.CINZA + "...\n" + Efeitos.RESET, 35);
    Thread.sleep(800);

    Efeitos.printSlow(Efeitos.CINZA + "\nMas diga-me...\n" + Efeitos.RESET, 35);
    Efeitos.printSlow(Efeitos.CINZA + "Qual é a sua essência?\n" + Efeitos.RESET, 35);
    Efeitos.printSlow(Efeitos.CINZA + "Qual é a sua raça?\n\n" + Efeitos.RESET, 35);

    // Opções estilizadas em Amarelo
    Efeitos.printSlow(Efeitos.AMARELO + "[1] Humano\n" + Efeitos.RESET, 20);
    Efeitos.printSlow(Efeitos.AMARELO + "[2] Elfo\n" + Efeitos.RESET, 20);
    Efeitos.printSlow(Efeitos.AMARELO + "[3] Anão\n" + Efeitos.RESET, 20);
    Efeitos.printSlow(Efeitos.AMARELO + "[4] Orc\n" + Efeitos.RESET, 20);
    Efeitos.printSlow("\nEscolha sua raça:\n" + Efeitos.AMARELO + "> " + Efeitos.RESET, 30);

    String escolha = scanner.nextLine();
    
    // Switch com descrições coloridas
    switch (escolha) {
        case "1":
            this.jogador.setRaca("Humano");
            Efeitos.printSlow(Efeitos.CIANO + "\nAdaptáveis e resilientes." + Efeitos.RESET + Efeitos.CINZA + " Humanos possuem bônus equilibrados.\n", 30);
            break;
        case "2":
            this.jogador.setRaca("Elfo");
            Efeitos.printSlow(Efeitos.VERDE + "\nGraciosos e antigos." + Efeitos.RESET + Efeitos.CINZA + " Elfos possuem conexão com energias místicas.\n", 30);
            break;
        case "3":
            this.jogador.setRaca("Anão");
            Efeitos.printSlow(Efeitos.MARROM + "\nFortes como a rocha." + Efeitos.RESET + Efeitos.CINZA + " Anões possuem resistência física aumentada.\n", 30);
            break;
        case "4":
            this.jogador.setRaca("Orc");
            Efeitos.printSlow(Efeitos.VERMELHO + "\nBrutos e destemidos." + Efeitos.RESET + Efeitos.CINZA + " Orcs possuem uma força avassaladora.\n", 30);
            break;
        default:
            this.jogador.setRaca("Desconhecido");
            Efeitos.printSlow(Efeitos.ROXO + "\nUma essência rara e misteriosa flui através de você...\n" + Efeitos.RESET, 30);
            break;
        
    }

    cenario = new Cenarios(this.jogador , this.rolagem, this.scanner);

    Thread.sleep(1500);
    Efeitos.limparTela();
    
    // Fechamento com os dados finais
    Efeitos.printSlow(Efeitos.CIANO + "\nPrepare-se, " + Efeitos.NOME_BRANCO + this.jogador.getRaca() + Efeitos.RESET + 
                      Efeitos.CIANO + " chamado " + Efeitos.NOME_BRANCO + this.jogador.getNome() + Efeitos.RESET + ".", 40);
    
    Efeitos.printSlow(Efeitos.CIANO + ".\n", 100);
    Thread.sleep(1000);

    Efeitos.printSlow(Efeitos.CINZA + "\nSua jornada está prestes a começar...\n" + Efeitos.RESET, 50);
}

// Método: Início da história e interação com o cenário
    public void historia() throws InterruptedException {
        cenario = new Cenarios(this.jogador ,this.rolagem, this.scanner);
        cenario.historia();
    }

    public int dado()throws InterruptedException {
        Efeitos.printSlow("\nRolando o dado... ", 50);
        Efeitos.loadingBar(40, 12);
        int resultado = (int) (Math.random() * 20) + 1;
        Efeitos.printSlow("\nDado rolado: " + resultado + "\n", 50);
        return resultado;
    }

    public int dadoInterno()throws InterruptedException {
        int resultado = (int) (Math.random() * 20) + 1;
        return resultado;
    }
}
