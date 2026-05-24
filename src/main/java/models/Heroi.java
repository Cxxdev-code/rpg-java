package models;
import java.util.Scanner;

import efects.Efeitos;

public class Heroi extends Personagem {
    
    private int pontosDisponiveis;

    public void som(String opc)throws InterruptedException {

        //atacar
        if (opc.equals("atacar")) {
                Efeitos.printSlow("\n"+this.getNome() + ": " + Efeitos.CINZA + "SWOOSH!\n" + Efeitos.RESET, 45);
                Thread.sleep(500);
            }

        //morrer
        if (opc.equals("morrer")) {
                Efeitos.printSlow("\n"+this.getNome() + ": " + Efeitos.CINZA + "AHHHRRGG\n" + Efeitos.RESET, 45);
                Thread.sleep(500);
        }

        //defender
        if (opc.equals("defender")) {
                Efeitos.printSlow("\n"+this.getNome() + ": " + Efeitos.CINZA + "CLANG!\n" + Efeitos.RESET, 45);
                Thread.sleep(500);
        }

    }

    public void receberPontos(int pontos) throws InterruptedException{
        this.pontosDisponiveis += pontos;
        Efeitos.printSlow(Efeitos.AZUL + this.getNome() + " Recebeu " + pontos + " pontos!\n" + Efeitos.RESET, 30);
    }

    private void mostrarAtributos() throws InterruptedException {

    Efeitos.printSlow(Efeitos.CINZA + "------ STATUS ATUAL ------\n" + Efeitos.RESET, 10);

    Efeitos.printSlow("Vida: " + Efeitos.AMARELO + this.getVida() + Efeitos.RESET + "\n", 10);
    Efeitos.printSlow("Força: " + Efeitos.AMARELO + this.getForca() + Efeitos.RESET + "\n", 10);
    Efeitos.printSlow("Inteligência: " + Efeitos.AMARELO + this.getInteligencia() + Efeitos.RESET + "\n", 10);
    Efeitos.printSlow("Agilidade: " + Efeitos.AMARELO + this.getAgilidade() + Efeitos.RESET + "\n", 10);
    Efeitos.printSlow("Defesa: " + Efeitos.AMARELO + this.getDefesa() + Efeitos.RESET + "\n", 10);

    Efeitos.printSlow(Efeitos.CINZA + "--------------------------\n" + Efeitos.RESET, 10);
}

    public void abrirMenuUpStatus() throws InterruptedException {
        abrirMenuUpStatus(new Scanner(System.in));
    }

    public void abrirMenuUpStatus(Scanner scanner) throws InterruptedException {

        while (pontosDisponiveis > 0) {
            Efeitos.limparTela();

            Efeitos.printSlow(Efeitos.CIANO + "========= DISTRIBUIR STATUS =========\n" + Efeitos.RESET, 20);
            Thread.sleep(300);

            Efeitos.printSlow("Jogador: " + Efeitos.AMARELO + this.getNome() + Efeitos.RESET + "\n", 20);
            Efeitos.printSlow("Pontos disponíveis: " + Efeitos.VERDE + pontosDisponiveis + Efeitos.RESET + "\n\n", 20);

            mostrarAtributos();

            Efeitos.printSlow(Efeitos.AMARELO + "\nEscolha um atributo para aumentar:\n" + Efeitos.RESET, 20);
            Efeitos.printSlow("[1] Vida (+5)\n", 20);
            Efeitos.printSlow("[2] Força (+2)\n", 20);
            Efeitos.printSlow("[3] Inteligência (+2)\n", 20);
            Efeitos.printSlow("[4] Agilidade (+2)\n", 20);
            Efeitos.printSlow("[5] Defesa (+2)\n", 20);
            Efeitos.printSlow("[0] Guardar pontos\n", 20);

            Efeitos.printSlow("\n> ", 20);
            int escolha;
            try {
                escolha = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                escolha = -1;
            }
    

            switch (escolha) {
                case 1:
                    this.setVida(this.getVida() + 5);
                    pontosDisponiveis--;
                    Efeitos.printSlow(Efeitos.VERDE + "\nVida aumentada em +5!\n" + Efeitos.RESET, 30);
                    Thread.sleep(800);
                    break;

                case 2:
                    this.setForca(this.getForca() + 2);
                    pontosDisponiveis--;
                    Efeitos.printSlow(Efeitos.VERDE + "\nForça aumentada em +2!\n" + Efeitos.RESET, 30);
                    Thread.sleep(800);
                    break;

                case 3:
                    this.setInteligencia(this.getInteligencia() + 2);
                    pontosDisponiveis--;
                    Efeitos.printSlow(Efeitos.VERDE + "\nInteligência aumentada em +2!\n" + Efeitos.RESET, 30);
                    Thread.sleep(800);
                    break;

                case 4:
                    this.setAgilidade(this.getAgilidade() + 2);
                    pontosDisponiveis--;
                    Efeitos.printSlow(Efeitos.VERDE + "\nAgilidade aumentada em +2!\n" + Efeitos.RESET, 30);
                    Thread.sleep(800);
                    break;

                case 5:
                    this.setDefesa(this.getDefesa() + 2);
                    pontosDisponiveis--;
                    Efeitos.printSlow(Efeitos.VERDE + "\nDefesa aumentada em +2!\n" + Efeitos.RESET, 30);
                    Thread.sleep(800);
                    break;

                case 0:
                    Efeitos.printSlow(Efeitos.CINZA + "\nSaindo do menu... Pontos guardados!\n" + Efeitos.RESET, 30);
                    Thread.sleep(800);
                    return; // Encerra o método imediatamente e sai do loop

                default:
                    Efeitos.printSlow(Efeitos.VERMELHO + "\nEscolha inválida!\n" + Efeitos.RESET, 40);
                    Thread.sleep(800);
                    break;
            }

            // Verificação movida para dentro do loop logo após o switch
            if (this.pontosDisponiveis == 0) {
                Efeitos.printSlow(Efeitos.VERDE + "\nVocê gastou todos os pontos!\n" + Efeitos.RESET, 40);
                Thread.sleep(1000);
            
            
            if(escolha == 0){
                break;
            }
            
            }
        }
    }

}   
